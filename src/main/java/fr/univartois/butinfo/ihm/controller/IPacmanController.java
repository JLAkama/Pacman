package fr.univartois.butinfo.ihm.controller;

import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.GameMap;
import javafx.fxml.FXML;
import javafx.scene.image.Image;

import java.net.URL;
import java.util.NoSuchElementException;

public interface IPacmanController {
    void setControls(PacmanGame controls);

    default Image loadImage(String imagePath) {
        try {
            URL url = getClass().getResource("/images/" + imagePath + ".png");
            return new Image(url.toExternalForm(), 16, 16, true, true);

        } catch (NullPointerException | IllegalArgumentException e) {
            throw new NoSuchElementException("Could not load image", e);
        }
    }

    @FXML
    void loadMap(GameMap gameMap);

    void setGame(PacmanGame game);

    void bindCharacter(AbstractCharacter character);
}
