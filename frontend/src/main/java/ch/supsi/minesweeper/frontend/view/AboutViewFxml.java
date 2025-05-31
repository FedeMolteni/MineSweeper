package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.frontend.application.TranslationsController;
import javafx.scene.control.Label;

public class AboutViewFxml {
    public Label titleLabel;
    public Label informationLabel;
    public Label authorsLabel;

    private TranslationsController translationsController;

    public void initialize() {

        this.translationsController = TranslationsController.getInstance();

        titleLabel.setText(translationsController.translate("about.title"));
        informationLabel.setText(translationsController.translate("about.content"));
        authorsLabel.setText(translationsController.translate("about.authors"));
    }
}
