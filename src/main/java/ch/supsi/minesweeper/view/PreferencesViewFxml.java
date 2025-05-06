package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.PreferencesController;
import javafx.fxml.FXML;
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

    private PreferencesController preferencesController;

    @FXML
    public void initialize() {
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
        minesValueLabel.setText("Number: " + minesValue);

        // Aggiorna il Label in tempo reale quando lo slider cambia
        minesSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            int intValue = newValue.intValue();
            minesValueLabel.setText("Number: " + intValue);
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
