package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.scene.control.Cell;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private Cell[][] grid;
    private int rows;
    private int cols;
    private int totalMines;


    private GameModel() {
        super();
    }

    public static GameModel getInstance() {
        if (myself == null) {
            myself = new GameModel();
        }

        return myself;
    }

    @Override
    public void newGame() {

    }

    @Override
    public void save() {

    }

    @Override
    public void move() {
        return;
    }

    // add all the relevant missing behaviours
    // ...

}
