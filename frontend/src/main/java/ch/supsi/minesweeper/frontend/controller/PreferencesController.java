package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.backend.presentation.PreferencesService;
import ch.supsi.minesweeper.backend.presentation.PreferencesServiceImpl;

public class PreferencesController {

    private static PreferencesController myself;
    private final PreferencesService preferencesService;

    protected PreferencesController() {
        this.preferencesService = PreferencesServiceImpl.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }
        return myself;
    }

    public Object getPreference(String key) {
        return preferencesService.getPreference(key);
    }

    public String getCurrentLanguage() {
        return preferencesService.getCurrentLanguage();
    }

    public String getCurrentNumberOfMines() {
        return preferencesService.getCurrentNumberOfMines();
    }

    public void setPreference(String key, String value) {
        preferencesService.setPreference(key, value);
    }

    public void savePreferences() {
        preferencesService.savePreferences();
    }
}