package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.PreferencesController;
import ch.supsi.minesweeper.l10n.application.TranslationsController;
import ch.supsi.minesweeper.model.AbstractModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class HelpViewFxml {

    public Label titleLabel;
    public TextArea informationTextarea;

    private TranslationsController translationsController;

    public void initialize() {

        this.translationsController = TranslationsController.getInstance();

        titleLabel.setText(translationsController.translate("help.title"));
        informationTextarea.setText(translationsController.translate("help.content"));
    }
}
