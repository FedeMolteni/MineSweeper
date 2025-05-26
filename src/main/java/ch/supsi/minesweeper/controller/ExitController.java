package ch.supsi.minesweeper.controller;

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

    @Override
    public void setStage(Stage stage) {
        this.primaryStage = stage;
    }

}
