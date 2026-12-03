package fr.univartois.butinfo.ihm.controller;

import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.GameMap;
import fr.univartois.butinfo.ihm.model.Tile;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.NoSuchElementException;

public class PacmanController implements IPacmanController {

    @FXML
    private GridPane map;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label livesLabel;

    @FXML
    private Button startButton;

    private PacmanGame game;
    private PacmanGame controls;
    private Scene scene;

    @Override
    public void setControls(PacmanGame controls) {
        this.controls = controls;
    }

    @Override
    public void setGame(PacmanGame game) {
        this.game = game;
    }

    /**
     *
     * @param scene
     */
    public void setScene(Scene scene) {
        this.scene = scene;
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case UP    -> game.movePlayerUp();
                case DOWN  -> game.movePlayerDown();
                case LEFT  -> game.movePlayerLeft();
                case RIGHT -> game.movePlayerRight();
                default    -> { /* ignore */ }
            }
            event.consume();
        });
    }

    /**
     * Affiche la map
     * @param gameMap
     */
    @FXML
    @Override
    public void loadMap(GameMap gameMap) {
        map.getChildren().clear();
        map.setMaxSize(16.0 * gameMap.getWidth(),  16.0 * gameMap.getHeight());
        map.setPrefSize(16.0 * gameMap.getWidth(), 16.0 * gameMap.getHeight());
        map.setMinSize(16.0 * gameMap.getWidth(),  16.0 * gameMap.getHeight());

        for (int i = 0; i < gameMap.getHeight(); i++) {
            for (int j = 0; j < gameMap.getWidth(); j++) {
                Tile tile = gameMap.get(i, j);
                ImageView imageView = new ImageView();

                // Liaison de données : l'image change quand le contenu de la tuile change
                imageView.imageProperty().bind(
                    Bindings.createObjectBinding(
                        () -> loadImage(tile.getContent().getName()),
                        tile.getContentProperty()
                    )
                );

                map.add(imageView, j, i);
            }
        }
    }

    @Override
    public void bindCharacter(AbstractCharacter character) {
        ImageView view = new ImageView(loadImage(character.getName()));
        map.add(view, character.getColumn(), character.getRow());

        // Mise à jour de la position dans la grille quand la ligne ou la colonne change
        character.rowProperty().addListener((obs, oldRow, newRow) ->
            GridPane.setConstraints(view, character.getColumn(), newRow.intValue())
        );
        character.columnProperty().addListener((obs, oldCol, newCol) ->
            GridPane.setConstraints(view, newCol.intValue(), character.getRow())
        );
    }

    /**
     * Met à jour le score
     * @param score
     */
    public void updateScore(int score) {
        if (scoreLabel != null) {
            scoreLabel.setText("Score : " + score);
        }
    }

    /**
     * Met à jour l'affichage des vies
     * @param lives
     */
    public void updateLives(int lives) {
        if (livesLabel != null) {
            livesLabel.setText("Vies : " + lives);
        }
    }

    /**
     * Affiche le message de fin de partie
     */
    public void showGameOver() {
        if (scoreLabel != null) {
            scoreLabel.setText("GAME OVER !");
        }
    }

    @FXML
    private void onStartClicked() {
        game.newGame();
        updateScore(0);
        updateLives(3);
    }


    @Override
    public Image loadImage(String imagePath) {
        try {
            URL url = getClass().getResource("/images/" + imagePath + ".png");
            return new Image(url.toExternalForm(), 16, 16, true, true);
        } catch (NullPointerException | IllegalArgumentException e) {
            throw new NoSuchElementException("Could not load image: " + imagePath, e);
        }
    }
}
