package ch.supsi.minesweeper.backend.business;

import java.util.Properties;

public interface PreferencesDataAccessInterface {

    Properties getPreferences();

    void savePreferences(Properties properties);

}
