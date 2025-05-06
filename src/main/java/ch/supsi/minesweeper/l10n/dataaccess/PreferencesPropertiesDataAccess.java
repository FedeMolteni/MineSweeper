package ch.supsi.minesweeper.l10n.dataaccess;

import ch.supsi.minesweeper.l10n.business.PreferencesDataAccessInterface;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.Locale;

public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {

    private static final String defaultPreferencesPath = "/i18n/default-user-preferences.properties";
    private static final String APP_NAME = "minesweeper"; // Nome dell'applicazione usato per creare la sottocartella
    // abbiamo messo il "." davanti al nome del file per far si che sia nascosto nella directory (come primo livello di sicurezza)
    private static final String preferencesFile = ".preferences.properties";

    private static final String userHomeDirectory = System.getProperty("user.home");
    private static final String osName = System.getProperty("os.name").toLowerCase(Locale.ROOT); // Nome dell'OS in minuscolo

    public static PreferencesPropertiesDataAccess dao;
    private static Properties userPreferences;

    // Percorso calcolato dinamicamente in base all'OS
    private final Path userPreferencesDirectoryPath;
    private final Path userPreferencesFilePath;

    // protected default constructor to avoid a new instance being requested from clients
    protected PreferencesPropertiesDataAccess() {
        this.userPreferencesDirectoryPath = calculateUserPreferencesDirectoryPath();
        this.userPreferencesFilePath = this.userPreferencesDirectoryPath.resolve(preferencesFile);
    }

    // singleton instantiation of this data access object
    // guarantees only a single instance exists in the life of the application
    public static PreferencesPropertiesDataAccess getInstance() {
        if (dao == null) {
            dao = new PreferencesPropertiesDataAccess();
        }

        return dao;
    }

    /**
     * Determina la directory base appropriata per le preferenze utente
     * in base al sistema operativo.
     *
     * @return Il Path della directory base delle preferenze.
     */
    private Path calculateBaseDataDirectoryPath() {
        Path basePath;
        if (osName.contains("win")) {
            // Windows: %APPDATA%
            String appData = System.getenv("APPDATA");
            if (appData != null && !appData.isEmpty()) {
                basePath = Paths.get(appData);
            } else {
                basePath = Paths.get(userHomeDirectory, "AppData", "Roaming");  // Fallback
            }
        } else if (osName.contains("mac")) {
            // macOS: ~/Library/Application Support
            basePath = Paths.get(userHomeDirectory, "Library", "Application Support");
        } else if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            // Linux/Unix: ~/.config (standard XDG)
            // Potremmo anche controllare la variabile d'ambiente XDG_CONFIG_HOME,
            basePath = Paths.get(userHomeDirectory, ".config");
        } else {
            // Altri sistemi operativi (o se i controlli falliscono): usa una cartella nascosta nella home
            basePath = Paths.get(userHomeDirectory);
        }
        return basePath;
    }

    /**
     * Calcola il percorso completo della directory delle preferenze dell'applicazione.
     *
     * @return Il Path della directory specifica per l'applicazione.
     */
    private Path calculateUserPreferencesDirectoryPath() {
        Path baseDir = calculateBaseDataDirectoryPath();
        // Aggiunge il nome dell'applicazione come sottocartella
        // Per sistemi non Linux/Mac/Win che usano la home, crea una cartella nascosta
        if (osName.contains("win") || osName.contains("mac") || (osName.contains("nix") || osName.contains("nux") || osName.contains("aix"))) {
            return baseDir.resolve(APP_NAME);
        } else {
            return baseDir.resolve("." + APP_NAME); // Fallback
        }
    }

    private Path getUserPreferencesDirectoryPath() {
        return this.userPreferencesDirectoryPath;
    }

    private boolean userPreferencesDirectoryExists() {
        return Files.exists(this.getUserPreferencesDirectoryPath());
    }

    private Path createUserPreferencesDirectory() {
        try {
            return Files.createDirectories(this.getUserPreferencesDirectoryPath());

        } catch (IOException ignoredForDemoPurposes) {
            ;
        }

        return null;
    }

    private Path getUserPreferencesFilePath() {
        return this.userPreferencesFilePath;
    }

    private boolean userPreferencesFileExists() {
        return Files.exists(this.getUserPreferencesFilePath());
    }

    private boolean createUserPreferencesFile(Properties defaultPreferences) {
        if (defaultPreferences == null) {
            return false;
        }

        if (!userPreferencesDirectoryExists()) {
            // user preferences directory does not exist
            // create it
            this.createUserPreferencesDirectory();
        }

        if (!userPreferencesFileExists()) {
            // user preferences file does not exist
            // create it
            try {
                // create user preferences file (with default preferences)
                FileOutputStream outputStream = new FileOutputStream(String.valueOf(this.getUserPreferencesFilePath()));
                defaultPreferences.store(outputStream, null);
                return true;

            } catch (IOException ignoredForDemoPurposes) {
                return false;
            }
        }

        return true;
    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        try {
            InputStream defaultPreferencesStream = this.getClass().getResourceAsStream(defaultPreferencesPath);
            defaultPreferences.load(defaultPreferencesStream);

        } catch (IOException ignored) {
            ;
        }

        // return the properties object with the loaded preferences
        return defaultPreferences;
    }

    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try {
            preferences.load(new FileInputStream(String.valueOf(path)));

        } catch (IOException ignoredForDemoPurposes) {
            return null;
        }

        return preferences;
    }

    @Override
    public Properties getPreferences() {
        if (userPreferences != null) {
            return userPreferences;
        }

        if (userPreferencesFileExists()) {
            userPreferences = this.loadPreferences(this.getUserPreferencesFilePath());
            return userPreferences;
        }

        userPreferences = this.loadDefaultPreferences();
        boolean rv = this.createUserPreferencesFile(userPreferences);

        // return the properties object with the loaded preferences
        return userPreferences;
    }

    /**
     * Saves the provided Properties object to the user preferences file.
     * @param preferences The Properties object to save.
     */
    @Override
    public void savePreferences(Properties preferences) {
        if (preferences == null) {
            throw new IllegalArgumentException("Cannot save null preferences.");
        }

        Path filePath = getUserPreferencesFilePath();
        if (!userPreferencesDirectoryExists()) {
            createUserPreferencesDirectory();
        }

        try (FileOutputStream fos = new FileOutputStream(String.valueOf(filePath))) {
            preferences.store(fos, "User preferences");
            userPreferences = preferences;
        } catch (IOException e) {
            System.err.println("Error saving preferences to: " + filePath);
        }
    }

}
