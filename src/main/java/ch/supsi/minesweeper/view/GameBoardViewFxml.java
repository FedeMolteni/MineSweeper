package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.CellModel;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

import java.util.Objects;

public class GameBoardViewFxml implements ControlledFxView {

    /*
    Image image = new Image(getClass().getResourceAsStream("/path/to/image.png"));
ImageView imageView = new ImageView(image);
imageView.setFitWidth(40); // Imposta la larghezza desiderata
imageView.setFitHeight(40); // Imposta l'altezza desiderata
imageView.setPreserveRatio(true); // Mantiene le proporzioni dell'immagine

Button button = new Button();
button.setGraphic(imageView);
     */
    private static GameBoardViewFxml myself;

    private PlayerEventHandler playerEventHandler;

    private GameModel gameModel;

    private final Button[][] cellModels = new Button[9][9];

    @FXML
    private GridPane containerPane = new GridPane();

    private GameBoardViewFxml() {
    }

    public static GameBoardViewFxml getInstance() {
        if (myself == null) {
            myself = new GameBoardViewFxml();

//            try {
//                URL fxmlUrl = GameBoardViewFxml.class.getResource("/gameboard.fxml");
//                if (fxmlUrl != null) {
//                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
//                    fxmlLoader.setController(myself);
//                    fxmlLoader.load();
//                }
//
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
        }

        return myself;
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.createBehaviour();
        this.playerEventHandler = (PlayerEventHandler) eventHandler;
        this.gameModel = (GameModel) model;
    }

    private void createBehaviour() {
        System.out.println("createBehaviour() chiamato --> generazione dei pulsanti!!!");
        // TODO ricordarsi di cambiare i valori FISSI!!!
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                Button cell = new Button();

                // Estetica di ogni bottone
                cell.setFont(new Font("Verdana", 17));
                cell.setAlignment(Pos.BASELINE_CENTER);
                cell.setMinSize(40, 40); // optional, per dargli una dimensione
                cell.setFocusTraversable(false); // 🔹 evita il bordo blu

                int finalRow = row;
                int finalCol = col;
                cell.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        this.playerEventHandler.move(finalRow, finalCol);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        this.playerEventHandler.flag(finalRow, finalCol);
                    }
                });

                cellModels[row][col] = cell;
                containerPane.add(cell, col, row);
            }
        }
        containerPane.setDisable(true);
    }


    @Override
    public Node getNode() {
        return this.containerPane;
    }

    private Node getIconImage(String path) {
        Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(20); // Imposta la larghezza desiderata
        imageView.setFitHeight(20); // Imposta l'altezza desiderata
        imageView.setPreserveRatio(true); // Mantiene le proporzioni dell'immagine
        return imageView;
    }

    @Override
    public void update() {
        System.out.println("update() chiamato in GameBoardViewFxml");
        updateGridEnabledState();
        try {
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    CellModel cell = gameModel.getCell(row, col);
                    Button button = getButton(row, col);

                    // Resetto tutto ogni volta per risolvere problema del "new game"
                    button.setDisable(false);
                    button.setText("");
                    button.setGraphic(null);

                    if (cell.isRevealed()) {
                        if (cell.isMine()) {
                            button.setGraphic(getIconImage("/images/bomb_image.png"));
                            button.setDisable(true);
                        } else {
                            int count = cell.getAdjacentMines();
                            button.setText(count > 0 ? String.valueOf(count) : "");
                            button.setDisable(true);
                        }
                    } else if (cell.isFlagged()) {
                        button.setGraphic(getIconImage("/images/flag_image.png"));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private void updateGridEnabledState() {
        containerPane.setDisable(!gameModel.isGameStarted());
    }


    private Button getButton(int row, int col) {
        return cellModels[row][col];
    }

}
