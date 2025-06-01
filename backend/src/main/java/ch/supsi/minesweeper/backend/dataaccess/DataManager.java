package ch.supsi.minesweeper.backend.dataaccess;

import ch.supsi.minesweeper.backend.business.GameModel;
import javafx.stage.Window;

public interface DataManager {

    void save(GameModel model);

    GameModel open(Window parentWindow);

    void saveAs(GameModel model, Window parentWindow);

}
