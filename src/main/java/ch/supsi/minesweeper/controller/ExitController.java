package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.exception.NoStageException;
import javafx.stage.Stage;

public class ExitController implements ExitHandler {
    private static ExitController instance;
    private Stage primaryStage;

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
        if (primaryStage == null) {
            throw new NoStageException("Error: ExitController has no Stage to close");
        }

        primaryStage.setOnCloseRequest(windowEvent -> {
            // Consume the window event (the main window would be closed otherwise no matter what)
            windowEvent.consume();

            // Quit the app
            primaryStage.close();
        });
    }

    @Override
    public void setStage(Stage stage) {
        this.primaryStage = stage;
    }

}
