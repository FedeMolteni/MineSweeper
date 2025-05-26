package ch.supsi.minesweeper.controller;

import javafx.stage.Stage;

public class ExitController implements ExitHandler {
    private final Stage primaryStage;

    public ExitController(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /**
     * Closes the application.
     */
    @Override
    public void quit() {
        primaryStage.setOnCloseRequest(windowEvent -> {
            // Consume the window event (the main window would be closed otherwise no matter what)
            windowEvent.consume();

            // Quit the app
            primaryStage.close();
        });
    }
}
