package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.scene.control.Cell;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private CellModel[][] grid;
    private int rows = 9;
    private int cols = 9;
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
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = new CellModel();
            }
        }
        // setMines()
        // check number of mines and change Cell status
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
