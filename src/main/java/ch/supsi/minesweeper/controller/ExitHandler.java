package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.exception.NoStageException;
import javafx.stage.Stage;

public interface ExitHandler {
    void quit() throws NoStageException;

    void setStage(Stage stage);
}
