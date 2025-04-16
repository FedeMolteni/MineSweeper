package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.scene.control.Cell;

import java.util.Random;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private int rows = 9;
    private int cols = 9;
    private int totalMines = 10;
    private final CellModel[][] grid = new CellModel[rows][cols];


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
        placeMines();
        // check number of mines and change Cell status
    }

    @Override
    public void save() {

    }

    @Override
    public void move(int row, int col) {
        return;
    }

    private void placeMines() {
        Random rand = new Random();
        int minesPlaced = 0;

        while (minesPlaced < totalMines) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            if (!grid[r][c].isMine()) {
                grid[r][c].setMine(true);
                minesPlaced++;
            }
        }
    }


    public CellModel[][] getGeneratedBoard() {
        return this.grid;
    }
}
