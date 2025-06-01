package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.backend.business.AbstractModel;
import ch.supsi.minesweeper.backend.presentation.GameObserver;
import ch.supsi.minesweeper.backend.presentation.GameService;
import ch.supsi.minesweeper.backend.business.GameModel;
import ch.supsi.minesweeper.backend.presentation.GameServiceImpl;
import ch.supsi.minesweeper.frontend.controller.EventHandler;
import ch.supsi.minesweeper.frontend.controller.ExitController;
import ch.supsi.minesweeper.frontend.controller.ExitHandler;
import ch.supsi.minesweeper.frontend.exception.NoStageException;
import ch.supsi.minesweeper.frontend.controller.PreferencesController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Optional;
import java.util.ResourceBundle;

public class MenuBarViewFxml implements ControlledFxView, GameObserver {

    private static MenuBarViewFxml myself;
    private GameService gameService;
    private GameModel gameModel;
    private ExitHandler exitHandler;
    private static final PreferencesController prefController = PreferencesController.getInstance();

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem newMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    private MenuBarViewFxml() {
    }

    private static ResourceBundle getResourceBundle() {
        // PreferencesController prefController = PreferencesController.getInstance();
        String langTag = prefController.getCurrentLanguage();

        if (langTag == null || langTag.trim().isEmpty()) {
            System.err.println("Warning: Preference 'language-tag' not found or empty. Using fallback to 'en'.");
            langTag = "en"; // Default to english
        }

        Locale currentLocale = Locale.forLanguageTag(langTag);

        try {
            return ResourceBundle.getBundle("i18n.labels", currentLocale);
        } catch (MissingResourceException e) {
            System.err.println("Error: ResourceBundle not found for language tag: '" + langTag + "'. Attempting fallback to default/English Locale.");
            try {
                return ResourceBundle.getBundle("i18n.labels", Locale.ENGLISH);
            } catch (MissingResourceException e2) {
                throw new RuntimeException("Critical Error: Unable to load even the default ResourceBundle 'i18n.labels'.", e2);
            }
        }
    }

    public static MenuBarViewFxml getInstance() {
        if (myself == null) {
            myself = new MenuBarViewFxml();

            try {
                URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    // Load correct language
                    fxmlLoader.setResources(getResourceBundle());
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.gameService = GameServiceImpl.getInstance();
        this.gameModel = (GameModel) model;
        this.gameModel.setTotalMines(
                Integer.parseInt(
                        prefController.getCurrentNumberOfMines()
                )
        );
        this.gameService = GameServiceImpl.getInstance();
        this.gameService.registerObserver(this);
        this.exitHandler = ExitController.getInstance();
        this.createBehaviour();
    }

    /**
     * Initializes all menu items behaviour, adding event listeners for each of them
     */
    private void createBehaviour() {
        this.newMenuItem.setOnAction(event -> gameService.newGame());
        this.saveMenuItem.setOnAction(event -> gameService.saveGame(gameModel));
        this.saveAsMenuItem.setOnAction(event -> gameService.saveGameAs(gameModel, this.getNode().getScene().getWindow()));
        this.openMenuItem.setOnAction(event -> gameService.openGame(this.getNode().getScene().getWindow()));

        // Preferences
        this.preferencesMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/preferences.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                ResourceBundle bundle = getResourceBundle();
                String title = bundle.getString("preferences.title");
                stage.setTitle(title);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // Help
        this.helpMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/help.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                ResourceBundle bundle = getResourceBundle();
                String title = bundle.getString("help.title");
                stage.setTitle(title);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // About
        this.aboutMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/about.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                ResourceBundle bundle = getResourceBundle();
                String title = bundle.getString("about.title");
                stage.setTitle(title);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // Quit
        this.quitMenuItem.setOnAction(event -> {
            Alert a = new Alert(AlertType.CONFIRMATION);
            ResourceBundle bundle = getResourceBundle();

            String title = bundle.getString("quit.title");
            a.setTitle(title);

            // Remove header text
            a.setHeaderText(null);

            String message = bundle.getString("quit.message");
            a.setContentText(message);

            Optional<ButtonType> result = a.showAndWait();
            if (result.isPresent() && result.get().equals(ButtonType.OK)) {
                try {
                    exitHandler.quit();
                } catch (NoStageException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

    @Override
    public Node getNode() {
        return this.menuBar;
    }

    @Override
    public void update() {
        // Get your data from the model, if needed
        // Then update this view here

        // Disables "New" and "Quit" options when game is not started yet
        boolean gameStarted = gameModel.isGameStarted();
        //openMenuItem.setDisable(!gameStarted);
        saveMenuItem.setDisable(!gameStarted);
        saveAsMenuItem.setDisable(!gameStarted);

        System.out.println(this.getClass().getSimpleName() + " updated");
    }

    @Override
    public void onGameUpdated() {
        update(); // metodo già esistente nella tua classe
    }

    // May be used to reload the language without closing the app
    public void reloadViewForLanguageChange() {
        try {
            URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
            if (fxmlUrl != null) {
                FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                fxmlLoader.setController(this);
                fxmlLoader.setResources(getResourceBundle());

                MenuBar loadedMenuBar = fxmlLoader.load();
                this.menuBar.getMenus().setAll(loadedMenuBar.getMenus());

                this.createBehaviour();
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to reload menubar.fxml for language change", e);
        }
    }

}
