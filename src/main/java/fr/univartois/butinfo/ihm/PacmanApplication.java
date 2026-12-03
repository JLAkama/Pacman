/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.ihm;

import java.io.IOException;

import fr.univartois.butinfo.ihm.controller.PacmanController;
import fr.univartois.butinfo.ihm.controller.PacmanGame;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * La classe HelloApplication illustre le fonctionnement d'une {@link Application} JavaFX.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class PacmanApplication extends Application {
    /**
     * Cette méthode permet d'initialiser l'affichage de la fenêtre de l'application.
     *
     * @param stage La fenêtre (initialement vide) de l'application.
     */
    @Override
    public void start(Stage stage) throws IOException {
        // 1. Chargement de la vue FXML et récupération du contrôleur.
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/pacman-view.fxml"));
        Parent viewContent = fxmlLoader.load();
        PacmanController controller = fxmlLoader.getController();

        // 2. Création de la partie et câblage bidirectionnel avec le contrôleur.
        PacmanGame game = new PacmanGame();
        game.setController(controller);   // le modèle connaît la vue
        controller.setGame(game);         // la vue connaît le modèle

        // 3. Mise en place de la scène (avant newGame pour que l'écouteur clavier soit actif).
        Scene scene = new Scene(viewContent);
        controller.setScene(scene);       // enregistre l'écouteur de touches fléchées

        // 4. Lancement de la partie (crée la carte, place les personnages, lance les fantômes).
        game.newGame();
        controller.updateScore(0);
        controller.updateLives(3);

        // 5. Affichage de la fenêtre.
        stage.setScene(scene);
        stage.setTitle("Pacman");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
