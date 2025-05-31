package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.frontend.application.TranslationsController;
import ch.supsi.minesweeper.model.AbstractModel;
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
