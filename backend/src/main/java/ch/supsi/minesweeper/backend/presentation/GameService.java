package ch.supsi.minesweeper.backend.presentation;

import ch.supsi.minesweeper.backend.business.GameModel;
import javafx.stage.Window;

public interface GameService {
    void newGame();

    void saveGame(GameModel model);

    void saveGameAs(GameModel model, Window parentWindow);

    GameModel openGame(Window parentWindow);

    void move(int row, int col);

    void flag(int row, int col);

    GameModel getGameModel();

    void registerObserver(GameObserver observer);
}