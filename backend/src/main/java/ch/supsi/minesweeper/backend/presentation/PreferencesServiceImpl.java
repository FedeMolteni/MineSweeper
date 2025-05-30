package ch.supsi.minesweeper.backend.presentation;

import ch.supsi.minesweeper.backend.l10n.business.PreferencesModel;

public class PreferencesServiceImpl implements PreferencesService {
    private static PreferencesServiceImpl instance;
    private final PreferencesModel preferencesModel;

    private PreferencesServiceImpl() {
        this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesServiceImpl getInstance() {
        if (instance == null) {
            instance = new PreferencesServiceImpl();
        }
        return instance;
    }

    @Override
    public String getCurrentLanguage() {
        return preferencesModel.getCurrentLanguage();
    }

    @Override
    public String getCurrentNumberOfMines() {
        return preferencesModel.getCurrentNumberOfMines();
    }

    @Override
    public Object getPreference(String key) {
        return preferencesModel.getPreference(key);
    }

    @Override
    public void setPreference(String key, Object value) {
        preferencesModel.setPreference(key, value);
    }

    @Override
    public void savePreferences() {
        preferencesModel.savePreferences();
    }
}