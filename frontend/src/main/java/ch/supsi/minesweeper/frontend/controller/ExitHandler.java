package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.frontend.exception.NoStageException;
import javafx.stage.Stage;

public interface ExitHandler {
    void quit() throws NoStageException;

    void setStage(Stage stage);
}
