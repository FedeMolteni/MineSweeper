package ch.supsi.minesweeper.l10n.application;

public interface PreferencesBusinessInterface {

    String getCurrentLanguage();

    Object getPreference(String key);

    void savePreferences();

    void setPreference(String key, String value);
}
