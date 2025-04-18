package ch.supsi.minesweeper.controller;

public interface PlayerEventHandler extends EventHandler {

    void move(int row, int col);

    void flag(int row, int col);

}
