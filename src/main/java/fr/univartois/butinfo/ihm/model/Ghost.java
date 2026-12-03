package fr.univartois.butinfo.ihm.model;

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

import fr.univartois.butinfo.ihm.controller.PacmanGame;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.Random;

/**
 * la classe Ghost représente les fantômes, adversaire du joueur dans le jeu Pacman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class Ghost extends AbstractCharacter {

    /**
     * La couleur de ce fantôme
     */
    private final String color;

    /**
     * Générateur aléatoire pour les déplacements
     */
    private static final Random RANDOM = new Random();

    /**
     * La timeline gérant l'animation autonome de ce fantôme
     */
    private Timeline timeline;

    /**
     * Crée une nouvelle instance de Ghost.
     * @param color La couleur du fantôme.
     */
    public Ghost(PacmanGame game, String color) {
        super(game, Integer.MAX_VALUE);
        this.color = color;
    }

    /**
     * Retourne la couleur
     * @return
     */
    @Override
    public String getName() {
        return color;
    }

    /**
     * Deplacement aleatoire des fantomes
     */
    public void moveRandom() {
        PacmanGame game = getGame();
        int direction = RANDOM.nextInt(4);
        switch (direction) {
            case 0 -> game.moveUp(this);
            case 1 -> game.moveDown(this);
            case 2 -> game.moveLeft(this);
            case 3 -> game.moveRight(this);
        }
    }

    /**
     * Lance l'animation du fantôme : déplacement aléatoire toutes les secondes.
     */
    public void animate() {
        this.timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> moveRandom()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
    }

    /**
     * Arrête l'animation du fantôme.
     */
    public void stopAnimation() {
        if (timeline != null) {
            timeline.stop();
        }
    }
}
