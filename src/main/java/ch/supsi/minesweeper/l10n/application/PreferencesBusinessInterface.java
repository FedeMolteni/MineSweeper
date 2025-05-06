package ch.supsi.minesweeper.l10n.application;

public interface PreferencesBusinessInterface {

    String getCurrentLanguage();

    String getCurrentNumberOfMines();

    Object getPreference(String key);

    void setPreference(String key, Object value);

    void savePreferences();
}
