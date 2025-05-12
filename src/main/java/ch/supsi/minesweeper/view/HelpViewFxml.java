package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.PreferencesController;
import ch.supsi.minesweeper.model.AbstractModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;

public class HelpViewFxml {

    @FXML
    private ComboBox<String> languageComboBox;


    private PreferencesController preferencesController;

    public void initialize() {
        languageComboBox.getItems().addAll("en-US", "it-CH");

        languageComboBox.setValue(preferencesController.getCurrentLanguage());
    }
}
