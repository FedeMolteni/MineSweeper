package ch.supsi.minesweeper.l10n.business;

import ch.supsi.minesweeper.l10n.application.PreferencesBusinessInterface;
import ch.supsi.minesweeper.l10n.dataaccess.PreferencesPropertiesDataAccess;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {

    private static PreferencesModel instance;

    private final PreferencesDataAccessInterface preferencesDao;
    private final Properties userPreferences;

    private static final String RELATIVE_PATH = ".l10ndemo/preferences.properties";
    private static final String FILE_PATH = System.getProperty("user.home") + File.separator + RELATIVE_PATH;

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

    public void setPreference(String key, String value) {
        if (userPreferences != null) {
            userPreferences.setProperty(key, value);
        } else {
            System.err.println("userPreferences è null. Impossibile salvare la preferenza.");
        }
    }

    public void savePreferences() {
        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                System.err.println("File di preferenze non trovato: " + FILE_PATH);
                return;
            }

            try (FileOutputStream fos = new FileOutputStream(file)) {
                userPreferences.store(fos, "User Preferences");
            }
        } catch (IOException e) {
            System.err.println("Errore durante il salvataggio delle preferenze: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Preferences salvato!");
    }

    @Override
    public String getCurrentLanguage() {
        return userPreferences.getProperty("language-tag");
    }

    @Override
    public Object getPreference(String key) {
        if (key == null || key.isEmpty()) {
            return null;
        }
        return userPreferences.get(key);
    }
}
