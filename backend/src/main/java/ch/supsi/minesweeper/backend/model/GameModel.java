package ch.supsi.minesweeper.backend.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import ch.supsi.minesweeper.backend.event.GameAction;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import javafx.scene.control.Cell;

import java.util.Random;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GameModel extends AbstractModel implements PlayerEventHandler {

    public static final int MIN_MINES = 1;
    public static final int MAX_MINES = 80;

    private static GameModel myself;

    public static void setMyself(GameModel model) {
        myself = model;
    }

    private int rows = 9;

    private int cols = 9;

    private int totalMines = 10;

    private int nFlagged = 0;

    private CellModel[][] grid = new CellModel[rows][cols];

    private GameAction lastAction;

    private boolean gameStarted = false;

    private boolean gameOver = false;

    public void setTotalMines(int totalMines) {
        this.totalMines = totalMines;
    }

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

    public void newGame() {
        this.gameStarted = false;
        this.gameOver = false;
        // totalMines is passed as a messageParam, so do not remove or change it
        this.lastAction = new GameAction(GameAction.ActionType.NEW, totalMines, totalMines);
        this.nFlagged = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = new CellModel();
            }
        }
        placeMines();
        calculateAdjacency();
        startGame();
    }

    public void newGame(GameModel m) {
        myself = m;
        newGame();
    }

    /**
     * Gestisce la mossa del giocatore rivelando una cella.
     * - Se la cella selezionata è una mina, il gioco termina.
     * - Se la cella selezionata è vuota (0 mine adiacenti), rivela ricorsivamente le celle adiacenti.
     * - Se la cella selezionata ha mine adiacenti, rivela solo quella cella.
     * - Non fa nulla se la cella è già rivelata, contrassegnata da una bandiera, o se il gioco è finito/non iniziato.
     *
     * @param row La riga della cella selezionata (0-based).
     * @param col La colonna della cella selezionata (0-based).
     */
    @Override
    public void move(int row, int col) {
        // Ignora la mossa se la partita non è ancora iniziata o se è finita
        if (gameOver || !gameStarted) {
            return;
        }

        // Coordinate non valide
        if (!isInBounds(row, col)) {
            return;
        }

        CellModel cell = grid[row][col];

        // Non fare nulla se la cella è già stata rivelata o ha una bandiera
        if (cell.isRevealed() || cell.isFlagged()) {
            return;
        }

        cell.setRevealed(true);

        // Fine della mossa, il gioco è terminato
        if (cell.isMine()) {
            revealAllMines();
            endGame();
            return;
        }

        // 5. Controllare se la cella è vuota (0 mine adiacenti) per liberare tutte le celle libere adiacenti, ricorsivamente
        if (cell.getAdjacentMines() == 0) {
            for (int r = -1; r <= 1; r++) {
                for (int c = -1; c <= 1; c++) {
                    if (r == 0 && c == 0) {
                        continue;
                    }

                    int adjacentRow = row + r;
                    int adjacentCol = col + c;

                    if (isInBounds(adjacentRow, adjacentCol)) {
                        move(adjacentRow, adjacentCol);
                    }
                }
            }
        }

        // Dopo aver rivelato la cella e l'eventuale ricorsione:
        if (checkWinCondition()) {
            endGame();
            this.lastAction = new GameAction(GameAction.ActionType.WIN, row, col);
        }
    }

    private boolean checkWinCondition() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                CellModel cell = grid[r][c];
                if (!cell.isMine() && !cell.isRevealed()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkMaxFlags() {
        return nFlagged < totalMines;
    }


    @Override
    public void flag(int row, int col) {
        CellModel cell = grid[row][col];
        if (!cell.isFlagged() && checkMaxFlags()) {
            cell.setFlagged(true);
            this.nFlagged++;

        } else if (cell.isFlagged()) {
            cell.setFlagged(false);
            this.nFlagged--;
        }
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

    public CellModel[][] getGrid() {
        return grid;
    }

    public void setGrid(CellModel[][] grid) {
        this.grid = grid;
    }

    public static GameModel getMyself() {
        return myself;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCols() {
        return cols;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public int getTotalMines() {
        return totalMines;
    }

    public int getnFlagged() {
        return nFlagged;
    }

    public void setnFlagged(int nFlagged) {
        this.nFlagged = nFlagged;
    }

    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public void setLastAction(GameAction action) {
        this.lastAction = action;
    }

    public GameAction getLastAction() {
        return this.lastAction;
    }

    public void copyFrom(GameModel loaded) {
        this.rows = loaded.rows;
        this.cols = loaded.cols;
        this.totalMines = loaded.totalMines;
        this.nFlagged = loaded.nFlagged;
        this.lastAction = loaded.lastAction;
        this.gameStarted = loaded.gameStarted;
        this.gameOver = loaded.gameOver;

        if (loaded.grid != null) {
            this.grid = new CellModel[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    this.grid[r][c] = loaded.grid[r][c];
                }
            }
        } else {
            System.err.println("Attenzione: grid caricata è null!");
        }
    }
}
