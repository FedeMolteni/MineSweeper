package ch.supsi.minesweeper.backend.presentation;

import ch.supsi.minesweeper.backend.business.PreferencesModel;
import ch.supsi.minesweeper.backend.dataaccess.PreferencesPropertiesDataAccess;
import ch.supsi.minesweeper.backend.business.GameModel;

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
        // Tries to parse the property in the user's config file
        // If it's not valid it falls back to the default value
        int mines;
        try {
            mines = Integer.parseInt(preferencesModel.getCurrentNumberOfMines());
            if (mines < GameModel.MIN_MINES || mines > GameModel.MAX_MINES) {
                throw new Exception("Invalid number of mines");
            }
        } catch (Exception e) {
            mines = Integer.parseInt(PreferencesPropertiesDataAccess.getInstance().loadDefaultPreferences().getProperty("mines"));
        }
        System.out.println("Current number of mines: " + mines);
        return "" + mines;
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