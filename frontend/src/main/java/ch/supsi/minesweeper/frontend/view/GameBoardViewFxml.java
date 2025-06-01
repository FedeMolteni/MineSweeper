package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.backend.presentation.GameObserver;
import ch.supsi.minesweeper.frontend.controller.EventHandler;
import ch.supsi.minesweeper.backend.business.AbstractModel;
import ch.supsi.minesweeper.backend.business.CellModel;
import ch.supsi.minesweeper.backend.business.GameModel;
import ch.supsi.minesweeper.backend.presentation.GameService;
import ch.supsi.minesweeper.backend.presentation.GameServiceImpl;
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

public class GameBoardViewFxml implements ControlledFxView, GameObserver {

    private static GameBoardViewFxml myself;
    private GameService gameService;
    private GameModel gameModel;
    private final Button[][] cellModels = new Button[9][9];

    @FXML
    private GridPane containerPane = new GridPane();

    private GameBoardViewFxml() {
    }

    public static GameBoardViewFxml getInstance() {
        if (myself == null) {
            myself = new GameBoardViewFxml();
        }
        return myself;
    }

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.gameService = GameServiceImpl.getInstance();
        this.gameModel = (GameModel) model;
        this.gameService = GameServiceImpl.getInstance();
        this.gameService.registerObserver(this);
        this.createBehaviour();
    }

    private void createBehaviour() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                Button cell = new Button();
                cell.setFont(new Font("Verdana", 17));
                cell.setAlignment(Pos.BASELINE_CENTER);
                cell.setMinSize(40, 40);
                cell.setFocusTraversable(false);

                int finalRow = row;
                int finalCol = col;
                cell.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        gameService.move(finalRow, finalCol);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        gameService.flag(finalRow, finalCol);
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

    @Override
    public void onGameUpdated() {
        update(); // metodo già esistente nella tua classe
    }

    private void updateGridEnabledState() {
        containerPane.setDisable(!gameModel.isGameStarted());
    }


    private Button getButton(int row, int col) {
        return cellModels[row][col];
    }

}
