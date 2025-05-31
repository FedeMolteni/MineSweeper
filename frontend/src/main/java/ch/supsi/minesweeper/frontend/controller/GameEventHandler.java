package ch.supsi.minesweeper.frontend.controller;

import ch.supsi.minesweeper.model.GameModel;
import javafx.stage.Window;

public interface GameEventHandler extends EventHandler {

    void newGame(GameModel g);

    void save(GameModel model);

    void saveAs(GameModel model, Window parentWindow);

    void open(Window window);
    // add all the relevant missing behaviours
    // ...

}
