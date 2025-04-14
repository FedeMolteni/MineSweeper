package ch.supsi.minesweeper.model;

public class CellModel {
    private boolean isMine;
    private boolean isRevealed;
    private int adjacentMines;
    private boolean isFlagged;

    public CellModel(boolean isMine, boolean isRevealed, int adjacentMines, boolean isFlagged) {
        this.isMine = isMine;
        this.isRevealed = isRevealed;
        this.adjacentMines = adjacentMines;
        this.isFlagged = isFlagged;
    }

    public boolean isMine() {
        return isMine;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    public boolean isFlagged() {
        return isFlagged;
    }
}
