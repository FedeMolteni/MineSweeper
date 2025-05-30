package ch.supsi.minesweeper.backend.dataPersistence;

import ch.supsi.minesweeper.backend.model.GameModel;
import javafx.stage.Window;

public interface DataManager {

    void save(GameModel model);

    GameModel open(Window parentWindow);

    void saveAs(GameModel model, Window parentWindow);

}
