package ch.supsi.minesweeper.l10n.application;

import ch.supsi.minesweeper.l10n.business.PreferencesModel;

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

    public String getCurrentNumberOfMines() {
        // Delega la chiamata al modello
        return this.preferencesModel.getCurrentNumberOfMines();
    }

    public void setPreference(String key, String value) {
        this.preferencesModel.setPreference(key, value);
    }

    public void savePreferences() {
        this.preferencesModel.savePreferences();
    }

}
