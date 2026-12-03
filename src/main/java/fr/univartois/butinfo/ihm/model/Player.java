package fr.univartois.butinfo.ihm.model;

import fr.univartois.butinfo.ihm.controller.PacmanGame;

/**
 * La classe Player représente le personnage du joueur (Pacman).
 */
public class Player extends AbstractCharacter {

    public Player(PacmanGame game) {
        super(game, 3);
    }

    @Override
    public String getName() {
        return "pacman";
    }
}
