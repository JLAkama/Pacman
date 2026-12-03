package fr.univartois.butinfo.ihm.model;

/**
 * L'énumération TileContent énumère les différents éléments qui constituent
 * la carte du jeu Pacman.
 */
public enum TileContent {

    /** Une tuile de chemin (vide, sans gomme). */
    PATH,

    /** Une tuile de mur. */
    WALL,

    /** Une tuile contenant une pac-gomme. */
    PACGUM,

    /** Une tuile contenant une méga-gomme. */
    MEGAGUM;

    /**
     * Donne le nom de cet élément (utilisé pour charger l'image correspondante).
     */
    public String getName() {
        return name().toLowerCase();
    }

    /**
     * Vérifie si cet élément est considéré comme vide (un personnage peut s'y déplacer).
     * Les chemins et les gommes sont considérés comme vides.
     */
    public boolean isEmpty() {
        return this == PATH || this == PACGUM || this == MEGAGUM;
    }

    /**
     * Indique si cette tuile contient une gomme (pacgum ou mégagum).
     */
    public boolean hasGum() {
        return this == PACGUM || this == MEGAGUM;
    }
}
