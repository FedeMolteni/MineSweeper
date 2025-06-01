package ch.supsi.minesweeper.backend.presentation;

public interface PreferencesBusinessInterface {

    String getCurrentLanguage();

    String getCurrentNumberOfMines();

    Object getPreference(String key);

    void setPreference(String key, Object value);

    void savePreferences();
}
