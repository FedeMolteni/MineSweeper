package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import ch.supsi.minesweeper.event.GameAction;
import javafx.scene.control.Cell;

import java.util.Random;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private int rows = 9;
    private int cols = 9;
    private int totalMines = 10;
    private final CellModel[][] grid = new CellModel[rows][cols];
    private GameAction lastAction;
    private boolean gameStarted = false;
    private boolean gameOver = false;

    public boolean isGameStarted() {
        return gameStarted;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void startGame() {
        this.gameStarted = true;
        this.gameOver = false;
    }

    public void endGame() {
        this.gameStarted = false;
        this.gameOver = true;
    }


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
        this.gameStarted = false;
        this.gameOver = false;
        this.lastAction = null; // reset eventuali azioni salvate

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = new CellModel();
            }
        }
        placeMines();
        calculateAdjacency();
        startGame();
    }

    @Override
    public void save() {

    }

    @Override
    public void move(int row, int col) {
        revealCell(row, col);
    }

    @Override
    public void flag(int row, int col) {
        CellModel cell = grid[row][col];
        if (!cell.isFlagged())
            cell.setFlagged(true);
        else
            cell.setFlagged(false);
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

    private void calculateAdjacency() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!grid[r][c].isMine()) {
                    int count = 0;
                    for (int dr = -1; dr <= 1; dr++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            int nr = r + dr;
                            int nc = c + dc;
                            if (isInBounds(nr, nc) && grid[nr][nc].isMine()) {
                                count++;
                            }
                        }
                    }
                    grid[r][c].setAdjacentMines(count);
                }
            }
        }
    }

    public void revealCell(int row, int col) {
        if (!grid[row][col].isRevealed() && !grid[row][col].isFlagged()) {
            grid[row][col].setRevealed(true);

            // Check per vedere se ho trovato una mina (Sconfitta)
            if (grid[row][col].isMine()) {
                revealAllMines();
                endGame();
                return;
            }

            if (!grid[row][col].isMine() && grid[row][col].getAdjacentMines() == 0) {
                // per svelare le celle adiacenti
                for (int r = -1; r <= 1; r++) {
                    for (int c = -1; c <= 1; c++) {
                        int newRow = row + r;
                        int newCol = col + c;
                        if (isInBounds(newRow, newCol) && !(r == 0 && c == 0)) {
                            revealCell(newRow, newCol);
                        }
                    }
                }
            }
        }
    }

    private void revealAllMines() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].isMine()) {
                    grid[r][c].setRevealed(true);
                }
            }
        }
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    public CellModel getCell(int row, int col) throws Exception {
        if (isInBounds(row, col)) {
            return grid[row][col];
        } else {
            throw new Exception("Could not find cell at row " + row + " and col " + col);
        }
    }

    public CellModel[][] getGeneratedBoard() {
        return this.grid;
    }

    public void setLastAction(GameAction action) {
        this.lastAction = action;
    }

    public GameAction getLastAction() {
        return this.lastAction;
    }
}
