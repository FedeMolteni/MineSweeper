package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PreferencesViewFxml {

    @FXML
    private ComboBox<String> languageComboBox;

    @FXML
    private TextField minesTextField;

    private PreferencesController preferencesController;

    @FXML
    public void initialize() {
        this.preferencesController = PreferencesController.getInstance();

        // Inizializza ComboBox
        languageComboBox.getItems().addAll("en-US", "it-CH");

        // Precompila i valori salvati
        languageComboBox.setValue(preferencesController.getCurrentLanguage());
        Object mines = preferencesController.getPreference("mines");
        minesTextField.setText(mines != null ? mines.toString() : "10");
    }

    @FXML
    private void handleSave() {
        String selectedLanguage = languageComboBox.getValue();
        String minesInput = minesTextField.getText();

        // Salva le preferenze
        preferencesController.setPreference("language-tag", selectedLanguage);
        preferencesController.setPreference("mines", minesInput);
        preferencesController.savePreferences(); // SALVA SUBITO SUL FILE

        // Chiudi la finestra
        Stage stage = (Stage) languageComboBox.getScene().getWindow();
        stage.close();
    }
}
