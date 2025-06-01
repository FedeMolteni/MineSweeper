package ch.supsi.minesweeper.backend.business;

import ch.supsi.minesweeper.backend.presentation.PreferencesBusinessInterface;
import ch.supsi.minesweeper.backend.dataaccess.PreferencesPropertiesDataAccess;

import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {

    private static PreferencesModel instance;

    private final PreferencesDataAccessInterface preferencesDao;
    private final Properties userPreferences;

    protected PreferencesModel() {
        this.preferencesDao = PreferencesPropertiesDataAccess.getInstance();
        this.userPreferences = preferencesDao.getPreferences();
    }

    public static PreferencesModel getInstance() {
        if (instance == null) {
            instance = new PreferencesModel();
        }
        return instance;
    }

    public void setPreference(String key, Object value) {
        if (key != null && !key.isEmpty() && value != null) {
            userPreferences.setProperty(key, String.valueOf(value));
        } else {
            System.err.println("PreferencesModel: Invalid key or value for setPreference. Key: " + key);
        }
    }

    public void savePreferences() {
        try {
            preferencesDao.savePreferences(this.userPreferences);   // Delega il salvataggio al DAO
            System.out.println("Preferences saved successfully.");
        } catch (IllegalArgumentException e) {
            System.err.println("PreferencesModel: Error saving preferences: " + e.getMessage());
        }
    }

    @Override
    public String getCurrentLanguage() {
        return userPreferences.getProperty("language-tag");
    }

    public String getCurrentNumberOfMines() {
        System.out.println("Numero di mine lette da file: " + userPreferences.getProperty("mines"));
        return userPreferences.getProperty("mines");
    }

    @Override
    public Object getPreference(String key) {
        if (key == null || key.isEmpty()) {
            return null;
        }
        return userPreferences.get(key);
    }
}
