package ch.supsi.minesweeper.backend.dataPersistence;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.backend.model.GameModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.IOException;

public class GamePersistence implements DataManager {


    private static GamePersistence instance;

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new GamePersistence();
        }
        return instance;
    }

    public void save(GameModel model) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writeValue(new File("game_save.json"), model);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public GameModel open(Window parentWindow) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Game");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json")
        );

        File selectedFile = fileChooser.showOpenDialog(parentWindow);
        if (selectedFile != null) {
            ObjectMapper mapper = new ObjectMapper();
            try {
                GameModel loaded = mapper.readValue(selectedFile, GameModel.class);
                GameModel current = GameModel.getInstance();
                current.copyFrom(loaded); // questo va implementato
                return current;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public void saveAs(GameModel model, Window parentWindow) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Game As");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json")
        );
        fileChooser.setInitialFileName("game_save.json");

        File selectedFile = fileChooser.showSaveDialog(parentWindow);
        if (selectedFile != null) {
            ObjectMapper mapper = new ObjectMapper();
            try {
                mapper.writeValue(selectedFile, model);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
