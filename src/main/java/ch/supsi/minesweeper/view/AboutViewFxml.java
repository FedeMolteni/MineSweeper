package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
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
