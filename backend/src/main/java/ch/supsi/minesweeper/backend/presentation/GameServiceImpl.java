package ch.supsi.minesweeper.backend.presentation;

import ch.supsi.minesweeper.backend.dataPersistence.DataManager;
import ch.supsi.minesweeper.backend.dataPersistence.GamePersistence;
import ch.supsi.minesweeper.backend.event.GameAction;
import ch.supsi.minesweeper.backend.model.CellModel;
import ch.supsi.minesweeper.backend.model.GameModel;
import javafx.stage.Window;

public class GameServiceImpl implements GameService {
    private static GameServiceImpl instance;
    private final GameModel gameModel;
    private final DataManager dataManager;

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
    }

    @Override
    public void saveGame(GameModel model) {
        dataManager.save(model);
    }

    @Override
    public void saveGameAs(GameModel model, Window parentWindow) {
        dataManager.saveAs(model, parentWindow);
    }

    @Override
    public GameModel openGame(Window parentWindow) {
        return dataManager.open(parentWindow);
    }

    @Override
    public void move(int row, int col) {
        if (!gameModel.isGameStarted()) {
            System.out.println("La partita non è ancora iniziata o è già terminata.");
            return;
        }
        gameModel.setLastAction(new GameAction(GameAction.ActionType.MOVE, row, col));
        gameModel.move(row, col);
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
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public GameModel getGameModel() {
        return gameModel;
    }
}