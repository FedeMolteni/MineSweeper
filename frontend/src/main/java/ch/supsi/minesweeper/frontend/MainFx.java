package ch.supsi.minesweeper.frontend;

import ch.supsi.minesweeper.backend.model.AbstractModel;
import ch.supsi.minesweeper.backend.model.GameModel;
import ch.supsi.minesweeper.backend.presentation.GameService;
import ch.supsi.minesweeper.backend.presentation.GameServiceImpl;
import ch.supsi.minesweeper.frontend.controller.ExitController;
import ch.supsi.minesweeper.frontend.controller.ExitHandler;
import ch.supsi.minesweeper.frontend.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainFx extends Application {

    public static final String APP_TITLE = "mine sweeper";

    private final AbstractModel gameModel;
    private final ControlledFxView menuBarView;
    private final ControlledFxView gameBoardView;
    private final UncontrolledFxView userFeedbackView;
    private final GameService gameService;
    private ExitHandler exitController;

    public MainFx() {
        this.gameService = GameServiceImpl.getInstance();
        this.gameModel = gameService.getGameModel();
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();

        this.menuBarView.initialize(null, gameModel); // EventHandler non più necessario
        this.gameBoardView.initialize(null, gameModel);
        this.userFeedbackView.initialize(gameModel);
        GameServiceImpl.getInstance().newGame(); // Inizializza il gioco
    }

    @Override
    public void start(Stage primaryStage) {
        exitController = ExitController.getInstance();
        exitController.setStage(primaryStage);

        BorderPane mainBorderPane = new BorderPane();
        mainBorderPane.setTop(this.menuBarView.getNode());
        mainBorderPane.setCenter(this.gameBoardView.getNode());
        mainBorderPane.setBottom(this.userFeedbackView.getNode());

        Scene scene = new Scene(mainBorderPane);
        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.toFront();
        primaryStage.show();

        menuBarView.update();
    }

    public static void main(String[] args) {
        launch(args);
    }
}