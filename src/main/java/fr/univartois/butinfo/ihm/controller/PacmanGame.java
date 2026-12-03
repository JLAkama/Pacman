package fr.univartois.butinfo.ihm.controller;

import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.GameMap;
import fr.univartois.butinfo.ihm.model.GameMapFactory;
import fr.univartois.butinfo.ihm.model.Ghost;
import fr.univartois.butinfo.ihm.model.Player;
import fr.univartois.butinfo.ihm.model.Tile;
import fr.univartois.butinfo.ihm.model.TileContent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * La classe PacmanGame gère le déroulement d'une partie du jeu Pacman.
 * Elle fait le lien entre le modèle (carte, personnages) et le contrôleur
 * de l'interface graphique.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class PacmanGame {

    private static final int HEIGHT = 20;
    private static final int WIDTH = 20;
    private static final int NB_GHOSTS = 4;

    /**
     * Liste des differents fantomes
     */
    private static final String[] COULEURGHOST = {"blue", "orange", "pink", "red"};

    private GameMap map;
    private PacmanController controller;
    private Player player;
    private final List<Ghost> ghosts = new ArrayList<>();
    private final Random random = new Random();

    private int score = 0;

    public void setController(PacmanController controller) {
        this.controller = controller;
    }

    public GameMap getMap() {
        return map;
    }

    public int getScore() {
        return score;
    }

    /**
     * Démarre une nouvelle partie.
     */
    public void newGame() {
        score = 0;
        ghosts.forEach(Ghost::stopAnimation);
        ghosts.clear();

        // Création et affichage de la carte
        this.map = GameMapFactory.creeMapAvecMurRandom(HEIGHT, WIDTH);
        controller.loadMap(map);

        // Placement du joueur
        this.player = new Player(this);
        placeCharacter(player);
        controller.bindCharacter(player);

        // Placement des fantômes
        for (int i = 0; i < NB_GHOSTS; i++) {
            Ghost ghost = new Ghost(this, COULEURGHOST[i % COULEURGHOST.length]);
            ghosts.add(ghost);
            placeCharacter(ghost);
            controller.bindCharacter(ghost);
            ghost.animate();
        }
    }

    /**
     * Place un personnage sur une tuile vide aléatoire de la carte
     * @param character
     */
    public void placeCharacter(AbstractCharacter character) {
        List<Tile> emptyTiles = map.getEmptyTiles();
        if (emptyTiles.isEmpty()) {
            return;
        }
        Tile tile = emptyTiles.get(random.nextInt(emptyTiles.size()));
        character.setPosition(tile.getRow(), tile.getColumn());
    }

    /**
     * Déplace un personnage vers le haut si la case est vide
     * @param character
     */
    public void moveUp(AbstractCharacter character) {
        move(character, character.getRow() - 1, character.getColumn());
    }

    /**
     * Déplace un personnage vers le bas si la case est vide
     * @param character
     */
    public void moveDown(AbstractCharacter character) {
        move(character, character.getRow() + 1, character.getColumn());
    }

    /**
     * Déplace un personnage vers la gauche si la case est vide
     * @param character
     */
    public void moveLeft(AbstractCharacter character) {
        move(character, character.getRow(), character.getColumn() - 1);
    }

    /**
     * Déplace un personnage vers la droite si la case est vide
     * @param character
     */
    public void moveRight(AbstractCharacter character) {
        move(character, character.getRow(), character.getColumn() + 1);
    }

    /**
     * Effectue le déplacement de pacman si il est sur la case est sur la carte
     * et vide. Gère aussi la collecte de gommes et la collision avec les fantômes.
     * @param character
     * @param row
     * @param col
     */
    private void move(AbstractCharacter character, int row, int col) {
        if (!map.isOnMap(row, col)) {
            return;
        }
        Tile target = map.get(row, col);
        if (!target.isEmpty()) {
            return;
        }

        character.setPosition(row, col);

        // Quand le joueur se deplace la gum et collecter et verifie si il y a un fantome
        if (character == player) {
            collectGum(target);
            checkCollisionGhost();
        }
    }

    /**
     * Collect la gum placer sur la map en mettant le score a jour
     * @param tile
     */
    private void collectGum(Tile tile) {
        if (tile.getContent().hasGum()) {
            score++;
            controller.updateScore(score);
            tile.setContent(TileContent.PATH);
        }
    }


    /**
     *Vérifie si le joueur est sur la même case qu'un fantôme.
     */
    private void checkCollisionGhost() {
        for (Ghost ghost : ghosts) {
            if (ghost.getRow() == player.getRow() && ghost.getColumn() == player.getColumn()) {
                player.decHealth();
                controller.updateLives(player.getHealth());
                if (player.getHealth() <= 0) {
                    controller.showGameOver();
                    ghosts.forEach(Ghost::stopAnimation);
                } else {
                    // Le joueur est replacé aléatoirement
                    placeCharacter(player);
                }
                return;
            }
        }
    }

    public void movePlayerUp() {
        moveUp(player);
    }

    public void movePlayerDown() {
        moveDown(player);
    }

    public void movePlayerLeft() {
        moveLeft(player);
    }

    public void movePlayerRight() {
        moveRight(player);
    }
}
