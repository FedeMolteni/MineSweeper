package ch.supsi.minesweeper.backend.business;

public class CellModel extends AbstractModel {
    private boolean isMine;
    private boolean isRevealed;
    private int adjacentMines;
    private boolean isFlagged = false;

    public CellModel() {
    }

    public void setMine(boolean mine) {
        isMine = mine;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public void setAdjacentMines(int adjacentMines) {
        this.adjacentMines = adjacentMines;
    }

    public void setFlagged(boolean flagged) {
        isFlagged = flagged;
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
