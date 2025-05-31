package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.frontend.exception.NoStageException;
import javafx.stage.Stage;

public class ExitController implements ExitHandler {
    private static ExitController instance;
    private Stage stage;

    public static ExitController getInstance() {
        if (instance == null) {
            instance = new ExitController();
        }
        return instance;
    }

    // Singleton pattern
    private ExitController() {}

    /**
     * Closes the application
     * @throws NoStageException if no primary stage has been set
     */
    @Override
    public void quit() throws NoStageException {
        if (stage == null) {
            throw new NoStageException("Error: ExitHandler has no Stage to close");
        }

        stage.close();
    }

    @Override
    public void setStage(Stage stage) {
        this.stage = stage;
    }

}
