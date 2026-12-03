package fr.univartois.butinfo.ihm.model;

import fr.univartois.butinfo.ihm.controller.PacmanGame;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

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


/**
 * La classe AbstractCharacter est la classe parente des différents personnages pouvant se
 * déplacer dans le jeu Pacman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public abstract class AbstractCharacter {

    /**
     * La ligne du personnage (propriété observable).
     */
    private final IntegerProperty row = new SimpleIntegerProperty();

    /**
     * La colonne du personnage (propriété observable).
     */
    private final IntegerProperty col = new SimpleIntegerProperty();

    /**
     * La partie en cours.
     */
    private final PacmanGame game;

    /**
     * Les points de vie restants.
     */
    private int health;

    /**
     * Crée une nouvelle instace de AbstractCharacter.
     *
     * @param initialHealth Les points de vie initiaux du personnage.
     */
    protected AbstractCharacter(PacmanGame game, int initialHealth) {
        this.game = game;
        this.health = initialHealth;
    }


    public abstract String getName();

    public IntegerProperty rowProperty() {
        return row;
    }

    public IntegerProperty columnProperty() {
        return col;
    }

    public int getRow() {
        return row.get();
    }

    public int getColumn() {
        return col.get();
    }

    public void setPosition(int row, int column) {
        this.row.set(row);
        this.col.set(column);
    }

    public PacmanGame getGame() {
        return game;
    }

    public int getHealth() {
        return health;
    }

    public void decHealth() {
        health--;
    }
}
