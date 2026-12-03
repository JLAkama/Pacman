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

import java.util.Random;

/**
 * La classe GameMapFactory est une classe utilitaire qui permet de créer
 * différentes cartes pour le jeu Pacman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class GameMapFactory {

    private static final Random RANDOM = new Random();

    private GameMapFactory() {
        throw new AssertionError("No GameMapFactory instances for you!");
    }

    /**
     * Crée une carte vide, avec des murs uniquement sur les côtés.
     * Les cases intérieures sont remplies de pac-gommes.
     */
    public static GameMap creeMapVide(int height, int width) {
        GameMap map = new GameMap(height, width);

        // Murs en haut et en bas
        for (int i = 0; i < width; i++) {
            map.get(0, i).setContent(TileContent.WALL);
            map.get(height - 1, i).setContent(TileContent.WALL);
        }

        // Murs à gauche et à droite
        for (int i = 0; i < height; i++) {
            map.get(i, 0).setContent(TileContent.WALL);
            map.get(i, width - 1).setContent(TileContent.WALL);
        }

        // Cases intérieures : pac-gommes
        for (int i = 1; i < (height - 1); i++) {
            for (int j = 1; j < (width - 1); j++) {
                map.get(i, j).setContent(TileContent.PACGUM);
            }
        }

        return map;
    }

    /**
     * Crée une carte avec des murs intermédiaires à intervalle régulier.
     */
    public static GameMap creeMapWAvecDesMurRegulierAvecIntermediate(int height, int width) {
        GameMap map = creeMapVide(height, width);

        for (int i = 2; i < (height - 1); i += 2) {
            for (int j = 2; j < (width - 2); j++) {
                map.get(i, j).setContent(TileContent.WALL);
            }
        }

        return map;
    }

    /**
     * Crée une carte avec des murs intermédiaires et quelques murs aléatoires.
     */
    public static GameMap creeMapAvecMurRandom(int height, int width) {
        GameMap map = creeMapWAvecDesMurRegulierAvecIntermediate(height, width);

        for (int i = 3; i < height - 2; i += 2) {
            map.get(i, RANDOM.nextInt(1, width - 1)).setContent(TileContent.WALL);
        }

        return map;
    }
}
