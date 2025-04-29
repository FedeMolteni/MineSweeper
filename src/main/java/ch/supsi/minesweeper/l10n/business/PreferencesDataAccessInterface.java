package ch.supsi.minesweeper.l10n.business;

import java.util.Properties;

public interface PreferencesDataAccessInterface {

    Properties getPreferences();

    void savePreferences(Properties properties);

}
