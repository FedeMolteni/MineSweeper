package ch.supsi.minesweeper.backend.presentation;

import java.util.ArrayList;
import java.util.List;

import ch.supsi.minesweeper.backend.dataaccess.DataManager;
import ch.supsi.minesweeper.backend.dataaccess.GamePersistence;
import ch.supsi.minesweeper.backend.event.GameAction;
import ch.supsi.minesweeper.backend.business.CellModel;
import ch.supsi.minesweeper.backend.business.GameModel;
import javafx.stage.Window;

public class GameServiceImpl implements GameService {
    private static GameServiceImpl instance;
    private final GameModel gameModel;
    private final DataManager dataManager;

    private final List<GameObserver> observerList = new ArrayList<>();

    private GameServiceImpl() {
        this.gameModel = GameModel.getInstance();
        this.dataManager = GamePersistence.getInstance();
    }

    public static GameServiceImpl getInstance() {
        if (instance == null) {
            instance = new GameServiceImpl();
        }
        return instance;
    }

    @Override
    public void newGame() {
        gameModel.newGame();
        notifyObservers();
    }

    @Override
    public void saveGame(GameModel model) {
        dataManager.save(model);
        notifyObservers();
    }

    @Override
    public void saveGameAs(GameModel model, Window parentWindow) {
        dataManager.saveAs(model, parentWindow);
        notifyObservers();
    }

    @Override
    public void openGame(Window parentWindow) {
        this.gameModel.copyFrom(dataManager.open(parentWindow)); //copia i valori presenti nel file nel gameModel attuale
        notifyObservers();
    }

    @Override
    public void move(int row, int col) {
        if (!gameModel.isGameStarted()) {
            System.out.println("La partita non è ancora iniziata o è già terminata.");
            return;
        }
        gameModel.setLastAction(new GameAction(GameAction.ActionType.MOVE, row, col));
        gameModel.move(row, col);
        notifyObservers();
    }

    @Override
    public void flag(int row, int col) {
        if (!gameModel.isGameStarted()) {
            System.out.println("La partita non è ancora iniziata o è già terminata.");
            return;
        }
        try {
            CellModel cell = gameModel.getCell(row, col);
            if (!cell.isRevealed()) {
                if (!cell.isFlagged() && gameModel.checkMaxFlags()) {
                    gameModel.setLastAction(new GameAction(GameAction.ActionType.FLAG, row, col));
                } else {
                    gameModel.setLastAction(new GameAction(GameAction.ActionType.UNFLAG, row, col));
                }
                gameModel.flag(row, col);
                notifyObservers();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public GameModel getGameModel() {
        return gameModel;
    }

    public void registerObserver(GameObserver observer) {
        if (!observerList.contains(observer)) {
            observerList.add(observer);
        }
    }

    private void notifyObservers() {
        for (GameObserver observer : observerList) {
            observer.onGameUpdated();
        }
    }
}