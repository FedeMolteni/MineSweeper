package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.dataPersistence.DataManager;
import ch.supsi.minesweeper.dataPersistence.GamePersistence;
import ch.supsi.minesweeper.event.GameAction;
import ch.supsi.minesweeper.frontend.application.PreferencesController;
import ch.supsi.minesweeper.model.CellModel;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.frontend.view.DataView;
import javafx.stage.Window;

import java.util.List;

public class GameController implements GameEventHandler, PlayerEventHandler {

    private static GameController myself;

    private GameModel gameModel;

    private DataManager dataManager;

    private List<DataView> views;

    private GameController() {
        this.gameModel = GameModel.getInstance();
    }

    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }

        return myself;
    }

    public void initialize(List<DataView> views) {
        this.gameModel.setTotalMines(PreferencesController.getInstance().getCurrentNumberOfMines());
        this.views = views;
        dataManager = new GamePersistence();
    }

    @Override
    public void newGame(GameModel g) {
        gameModel.newGame();
        this.views.forEach(DataView::update);
    }

    @Override
    public void save(GameModel g) {
        // do whatever you must do to start a new game
        this.dataManager.save(g);
        // then update your views
        this.views.forEach(DataView::update);
    }

    @Override
    public void saveAs(GameModel model, Window parentWindow) {
        this.dataManager.saveAs(model, parentWindow);
        this.views.forEach(DataView::update);
    }

    @Override
    public void open(Window window) {
        this.gameModel = this.dataManager.open(window);
        this.views.forEach(DataView::update);
    }

    @Override
    public void move(int row, int col) {
        if (!gameModel.isGameStarted()) {
            System.out.println("La partita non è ancora iniziata o è già terminata.");
            return;
        }
        gameModel.setLastAction(new GameAction(GameAction.ActionType.MOVE, row, col));
        gameModel.move(row, col);
        views.forEach(DataView::update);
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
                views.forEach(DataView::update);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
