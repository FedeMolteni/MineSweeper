package ch.supsi.minesweeper.dataPersistence;

import ch.supsi.minesweeper.model.GameModel;
import javafx.stage.Window;

public interface DataManager {

    void save(GameModel model);

    GameModel open(Window parentWindow);

    void saveAs(GameModel model, Window parentWindow);

}
