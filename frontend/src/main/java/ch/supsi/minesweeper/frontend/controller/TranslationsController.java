package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.backend.business.TranslationsModel;
import ch.supsi.minesweeper.backend.presentation.PreferencesService;
import ch.supsi.minesweeper.backend.presentation.PreferencesServiceImpl;
import ch.supsi.minesweeper.backend.presentation.TranslationsBusinessInterface;

public class TranslationsController {

    private static TranslationsController myself;
    private final TranslationsBusinessInterface translationsModel;
    private final PreferencesService preferencesService;

    protected TranslationsController() {
        this.preferencesService = PreferencesServiceImpl.getInstance();
        this.translationsModel = TranslationsModel.getInstance();
        String currentLanguage = preferencesService.getCurrentLanguage();
        this.translationsModel.changeLanguage(currentLanguage);
    }

    public static TranslationsController getInstance() {
        if (myself == null) {
            myself = new TranslationsController();
        }
        return myself;
    }

    public String translate(String key) {
        return this.translationsModel.translate(key);
    }
}
