package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.frontend.application.PreferencesController;
import ch.supsi.minesweeper.frontend.application.TranslationsController;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.stage.Stage;

public class PreferencesViewFxml {

    @FXML
    private ComboBox<String> languageComboBox;

    @FXML
    private Slider minesSlider;

    @FXML
    private Label minesValueLabel;

    @FXML
    private Label titleLabel;

    @FXML
    private Label languageLabel;

    @FXML
    private Label numberOfMinesLabel;

    @FXML
    private Button saveButton;

    private PreferencesController preferencesController;

    private TranslationsController translationsController;

    @FXML
    public void initialize() {
        this.translationsController = TranslationsController.getInstance();
        this.preferencesController = PreferencesController.getInstance();

        // Inizializza ComboBox
        languageComboBox.getItems().addAll("en-US", "it-CH");

        // Precompila i valori salvati nel ComboBox per la lingua
        languageComboBox.setValue(preferencesController.getCurrentLanguage());

        // Precompila i valori salvati nello Slider
        Object mines = preferencesController.getPreference("mines");
        int minesValue = 10; // valore di default delle mine
        try {
            int parsedValue = Integer.parseInt(mines.toString());
            if (parsedValue >= 1 && parsedValue <= 80) {
                minesValue = parsedValue;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid mines value from preferencesFile: " + e.getMessage());
        }
        minesSlider.setValue(minesValue);

        // Traduzione dei testi in base alla lingua
        titleLabel.setText(translationsController.translate("preferences.title"));
        languageLabel.setText(translationsController.translate("preferences.language"));
        numberOfMinesLabel.setText(translationsController.translate("preferences.numberOfMines"));
        saveButton.setText(translationsController.translate("preferences.save"));

        String message = translationsController.translate("preferences.mine");
        minesValueLabel.setText(message + " " + minesValue);

        // Aggiorna il Label in tempo reale quando lo slider cambia
        minesSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            int intValue = newValue.intValue();
            minesValueLabel.setText(message + " " + intValue);
        });
    }

    @FXML
    private void handleSave() {
        String selectedLanguage = languageComboBox.getValue();
        int minesValue = (int) minesSlider.getValue();

        // Salva le preferenze
        preferencesController.setPreference("language-tag", selectedLanguage);
        preferencesController.setPreference("mines", String.valueOf(minesValue));
        preferencesController.savePreferences(); // SALVA SUBITO SUL FILE

        // Chiudi la finestra
        Stage stage = (Stage) languageComboBox.getScene().getWindow();
        stage.close();
    }
}
