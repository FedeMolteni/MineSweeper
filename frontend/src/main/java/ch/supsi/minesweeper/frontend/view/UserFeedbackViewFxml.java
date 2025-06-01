package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.backend.event.GameAction;
import ch.supsi.minesweeper.backend.business.AbstractModel;
import ch.supsi.minesweeper.backend.business.GameModel;
import ch.supsi.minesweeper.backend.presentation.GameObserver;
import ch.supsi.minesweeper.backend.presentation.GameService;
import ch.supsi.minesweeper.backend.presentation.GameServiceImpl;
import ch.supsi.minesweeper.frontend.controller.TranslationsController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Text;

import java.io.IOException;
import java.net.URL;

public class UserFeedbackViewFxml implements UncontrolledFxView, GameObserver {

    private static UserFeedbackViewFxml myself;
    private GameModel gameModel;
    private TranslationsController translationsController;

    private GameService gameService;

    @FXML
    private ScrollPane containerPane;

    @FXML
    private Text userFeedbackBar;

    private UserFeedbackViewFxml() {
        this.translationsController = TranslationsController.getInstance();
    }

    public static UserFeedbackViewFxml getInstance() {
        if (myself == null) {
            myself = new UserFeedbackViewFxml();

            try {
                URL fxmlUrl = UserFeedbackViewFxml.class.getResource("/userfeedbackbar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize(AbstractModel model) {
        this.gameModel = (GameModel) model;
        this.gameService = GameServiceImpl.getInstance();
        this.gameService.registerObserver(this);
        this.containerPane.setStyle(
                "-fx-background-insets: 0; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: none;"
        );
        updateWelcomeMessage();
    }

    private void updateWelcomeMessage() {
        String welcomeMessage = translationsController.translate("feedback.welcome");
        this.userFeedbackBar.setText(welcomeMessage != null ? welcomeMessage : "Welcome!"); // Fallback
        this.userFeedbackBar.setStyle("-fx-fill: black;");
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        System.out.println("update() chiamato in UserFeedbackViewFxml");
        GameAction action = gameModel.getLastAction();
        String messageKey = null;
        Object[] messageParams = null; // Per messaggi con parametri (come le coordinate)
        String style = "-fx-fill: black;";  // Stile di default

        if (action != null && action.getType().equals(GameAction.ActionType.WIN)) {
            messageKey = "feedback.gameWin";
            style = "-fx-fill: green;";
        } else if (gameModel.isGameOver()) {
            messageKey = "feedback.gameOver";
            style = "-fx-fill: red;";
        } else if (action != null) {    // Gestire le diverse azioni con enum e switch case
            int remainingFlags = gameModel.getRemainingFlags();

            System.out.println("ULTIMA AZIONE: " + action.getType().name());

            switch (action.getType()) {
                case NEW:
                    messageKey = "feedback.new";
                    messageParams = new Object[]{action.getRow(), action.getCol()};
                    break;
                case MOVE:
                    messageKey = "feedback.actionMove";
                    messageParams = new Object[]{action.getRow(), action.getCol()};
                    break;
                case FLAG:
                    messageKey = "feedback.actionFlag";
                    messageParams = new Object[]{action.getRow(), action.getCol(), remainingFlags};
                    break;
                case UNFLAG:
                    messageKey = "feedback.actionUnflag";
                    messageParams = new Object[]{action.getRow(), action.getCol(), remainingFlags};
                    break;
                default:    // Tipi non gestiti
                    messageKey = "feedback.actionUnknown"; // Fallback
                    messageParams = null;
            }
        } else if (!gameModel.isGameStarted() && !gameModel.isGameOver()) {
            updateWelcomeMessage(); // Rimostra il messaggio di benvenuto quando ricarico la partita
            return;
        } else {
            messageKey = "feedback.gameInProgress"; // Messaggio generico
        }

        String message;
        String translatedFormat = translationsController.translate(messageKey);
        if (translatedFormat != null) {
            if (messageParams != null) {    // La stringa con parametri viene formattata
                try {
                    message = java.text.MessageFormat.format(translatedFormat, messageParams);
                } catch (IllegalArgumentException e) {
                    System.err.println("Errore nella formattazione del messaggio (MessageFormat): " + messageKey + " - " + e.getMessage());
                    message = translatedFormat; // Fallback
                }
            } else {
                message = translatedFormat; // Nessun parametro, niente formattazione
            }
        } else {
            message = "Missing translation for: " + messageKey; // Fallback se la chiave non esiste
        }

        this.userFeedbackBar.setStyle(style);
        this.userFeedbackBar.setText(message);

    }

    @Override
    public void onGameUpdated() {
        update(); // metodo già esistente nella tua classe
    }

}
