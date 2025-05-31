package ch.supsi.minesweeper.frontend.application;

import ch.supsi.minesweeper.l10n.business.PreferencesModel;
import ch.supsi.minesweeper.l10n.dataaccess.PreferencesPropertiesDataAccess;
import ch.supsi.minesweeper.model.GameModel;

public class PreferencesController {

    private static PreferencesController myself;

    private final PreferencesBusinessInterface preferencesModel;

    protected PreferencesController() {
         this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    /**
     * Return the value for the given key
     *
     * @param key
     * @return String
     */
    public Object getPreference(String key) {
        return this.preferencesModel.getPreference(key);
    }

    /**
     * Restituisce il tag della lingua attualmente configurato.
     * @return String Il tag della lingua (es. "en", "it")
     */
    public String getCurrentLanguage() {
        // Delega la chiamata al modello
        return this.preferencesModel.getCurrentLanguage();
    }

    public int getCurrentNumberOfMines() {
        // Tries to parse the property in the user's config file
        // If it's not valid it falls back to the default value
        int mines;
        try {
            mines = Integer.parseInt(this.preferencesModel.getCurrentNumberOfMines());
            if (mines < GameModel.MIN_MINES || mines > GameModel.MAX_MINES) {
                throw new Exception("Invalid number of mines");
            }
        } catch (Exception e) {
            mines = Integer.parseInt(PreferencesPropertiesDataAccess.getInstance().loadDefaultPreferences().getProperty("mines"));
        }

        return mines;
    }

    public void setPreference(String key, String value) {
        this.preferencesModel.setPreference(key, value);
    }

    public void savePreferences() {
        this.preferencesModel.savePreferences();
    }

}
