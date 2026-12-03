# Pacman — JavaFX

Un jeu de type *Pac-Man* développé en **Java 21** et **JavaFX 21**, réalisé dans le cadre d'un TP d'IHM du BUT Informatique (Université d'Artois).

Le joueur se déplace dans un labyrinthe généré aléatoirement, mange les pac-gommes pour marquer des points et doit éviter les fantômes qui se déplacent tout seuls.

## Fonctionnalités

- Carte de 20 × 20 cases, avec des murs placés en partie au hasard à chaque partie
- Déplacement du joueur avec les **flèches du clavier**
- 4 fantômes (bleu, orange, rose, rouge) qui se déplacent au hasard toutes les secondes
- Score : +1 point par gomme mangée
- 3 vies : toucher un fantôme fait perdre une vie et replace le joueur au hasard
- Écran « GAME OVER » quand il n'y a plus de vies
- Bouton pour (re)lancer une partie
- Affichage mis à jour par liaison de données (*bindings* et propriétés JavaFX)

## Prérequis

- **JDK 21** ou plus récent
- Rien d'autre : Gradle (8.12) est fourni par le *wrapper*, et JavaFX est téléchargé automatiquement grâce au plugin `org.openjfx.javafxplugin`

## Lancer le jeu

Sous Windows :

```powershell
.\gradlew.bat run
```

Sous Linux / macOS :

```bash
./gradlew run
```

Pour seulement compiler le projet :

```powershell
.\gradlew.bat build
```

## Commandes

| Touche | Action |
|--------|--------|
| ↑ | Aller en haut |
| ↓ | Aller en bas |
| ← | Aller à gauche |
| → | Aller à droite |
| Bouton *Nouvelle partie* | Relancer une partie |

## Structure du projet

Le projet suit une architecture **MVC** :

```
src/main/
├── java/fr/univartois/butinfo/ihm/
│   ├── PacmanApplication.java      # Point d'entrée : charge la vue FXML et relie le jeu au contrôleur
│   ├── controller/
│   │   ├── IPacmanController.java  # Interface du contrôleur (chargement des images, de la carte…)
│   │   ├── PacmanController.java   # Contrôleur JavaFX : affichage, clavier, score, vies
│   │   └── PacmanGame.java         # Logique de la partie : déplacements, gommes, collisions
│   └── model/
│       ├── AbstractCharacter.java  # Personnage générique (position, points de vie)
│       ├── Player.java             # Le joueur (Pacman), 3 vies
│       ├── Ghost.java              # Fantôme avec déplacement aléatoire animé (Timeline)
│       ├── GameMap.java            # Grille de tuiles
│       ├── GameMapFactory.java     # Génération des cartes (vide, murs réguliers, murs aléatoires)
│       ├── Tile.java               # Une case de la carte (contenu observable)
│       ├── TileContent.java        # Contenu d'une case : chemin, mur, gommes…
│       └── Gum.java                # Types de gommes et bonus
└── resources/
    ├── fr/univartois/butinfo/ihm/view/pacman-view.fxml   # La vue (éditable avec SceneBuilder)
    └── images/                                           # Sprites 16 × 16 (joueur, fantômes, murs, gommes, bonus)
```

### Fonctionnement en bref

1. `PacmanApplication` charge `pacman-view.fxml`, récupère le `PacmanController` et crée un `PacmanGame`.
2. `PacmanGame.newGame()` génère la carte avec `GameMapFactory`, place le joueur et les fantômes sur des cases vides, puis lance l'animation des fantômes.
3. Le contrôleur affiche chaque case dans un `GridPane` avec des `ImageView` liées au contenu de la case : quand une gomme est mangée, l'image se met à jour toute seule.
4. Les personnages sont aussi liés à la vue : quand leur ligne ou leur colonne change, leur sprite se déplace dans la grille.

## Sujet du TP

L'énoncé d'origine se trouve dans [index.md](index.md).

## Auteurs

- Squelette du projet : Romain Wallon — Université d'Artois
- Développement : Pispisa Matheo
