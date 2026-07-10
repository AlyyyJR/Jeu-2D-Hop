# Jeu-2D-Hop

Jeu de plateforme vertical 2D développé en Java Swing — inspiré de Doodle Jump.
Guidez Axel vers les sommets en sautant de plateforme en plateforme, en collectant des pièces et des bonus, tout en évitant les ennemis.

---

## Présentation

Jeu-2D-Hop est un jeu de plateforme à défilement vertical développé en Java pur (Swing).
Le joueur contrôle **Axel**, un personnage qui saute automatiquement sur les plateformes et monte le plus haut possible.
Le jeu génère les niveaux de façon procédurale : plateformes normales, mobiles, évanescentes, ennemis, pièces et bonus apparaissent aléatoirement à mesure que vous montez.

---

## Fonctionnalités

- **Saut et double saut** — Axel peut effectuer jusqu'à deux sauts consécutifs
- **Plongée** — Accélération vers le bas pour traverser plus vite
- **Plateformes variées** — Normales, mobiles (oscillation horizontale) et évanescentes (disparaissent après atterrissage)
- **Ennemis** — Collision mortelle si Axel touche un bloc ennemi
- **Pièces** — Collectables valant 10 points chacune
- **Bonus** — Active un boost temporaire de 5 secondes + 500 points bonus en fin de partie
- **6 niveaux** — Difficulté croissante basée sur l'altitude atteinte
- **Génération procédurale** — Nouvelles plateformes, pièces et ennemis générés dynamiquement
- **Audio complet** — Musique de fond en boucle, sons de saut, collecte de pièce, bonus et mort
- **Écran de fin** — Score détaillé (score de base + bonus) avec options Rejouer / Quitter

---

## Stack technique

| Composant | Technologie |
|---|---|
| Langage | Java (JDK 8+) |
| Interface graphique | Java Swing (JFrame, JPanel) |
| Boucle de jeu | javax.swing.Timer (40 ms / ~25 FPS) |
| Audio | javax.sound.sampled (WAV) |

---

## Structure du projet

```
Jeu-2D-Hop/
├── Hop.java               # Point d'entrée — fenêtre, boucle de jeu, écran de fin
├── Axel.java              # Personnage : physique, collisions, collecte, état
├── Field.java             # Terrain : génération procédurale, défilement, score
├── Block.java             # Plateforme de base
├── MovingBlock.java       # Plateforme mobile (oscillation horizontale)
├── DisappearingBlock.java # Plateforme évanescente (disparaît après atterrissage)
├── Enemy.java             # Bloc ennemi (collision = mort)
├── Coin.java              # Pièce collectable (+10 pts)
├── Bonus.java             # Bonus collectable (boost 5 s + 500 pts)
├── GamePanel.java         # Vue principale : rendu du jeu, gestion clavier
├── InfoPanel.java         # Panneau d'informations : score, niveau
├── MusicPlayer.java       # Lecture de la musique de fond (boucle WAV)
├── SoundPlayer.java       # Lecture de sons ponctuels (WAV)
├── Images/                # Sprites et textures du jeu
└── src/sounds/            # Fichiers audio (background_music.wav, jump.wav, ...)
```

---

## Architecture

```
Hop (point d'entrée)
├── Field              ← terrain de jeu (400×600 px)
│   ├── ArrayDeque<Block>           ← plateformes (normal, moving, disappearing, enemy)
│   ├── List<Coin>                  ← pièces collectables
│   ├── List<Bonus>                 ← bonus collectables
│   └── génération procédurale      ← addBlock() à chaque nouvelle altitude
│
├── Axel               ← personnage principal
│   ├── Physique        (gravité, vitesse max, saut, plongée, latéral)
│   ├── Collisions      (blocs, pièces, bonus, ennemis)
│   └── Score           (altitude max + pièces + bonus)
│
├── GamePanel          ← rendu Swing + KeyListener
└── InfoPanel          ← affichage score et niveau
```

### Boucle de jeu (40 ms / ~25 FPS)

```
Timer.tick()
│
├── axel.update()
│   ├── updateSpeed()          ← gravité + contrôles clavier
│   ├── checkCollision()       ← atterrissage sur plateforme
│   ├── collectCoins()         ← +10 pts / pièce
│   ├── collectBonus()         ← boost 5 s activé
│   └── checkEnemyCollision()  ← mort si contact ennemi
│
├── field.update()
│   ├── scrollUp()             ← défilement de la caméra
│   ├── addBlock()             ← nouvelles plateformes générées en haut
│   └── removeOffScreenItems() ← nettoyage des objets hors écran
│
└── frame.repaint()            ← redraw
```

---

## Physique d'Axel

| Constante | Valeur | Description |
|---|---|---|
| `gravity` | 1.0 | Accélération gravitationnelle (px/frame²) |
| `maxJumpSpeed` | 20.0 | Vitesse verticale maximale au saut |
| `maxFallSpeed` | -12.0 | Vitesse de chute maximale |
| `lateralSpeed` | 8.0 | Vitesse de déplacement horizontal |
| `diveSpeed` | 3.0 | Accélération supplémentaire en plongée |

---

## Niveaux et progression

La difficulté augmente en fonction de l'altitude maximale atteinte :

| Niveau | Seuil d'altitude |
|---|---|
| 0 | 0 — 80 |
| 1 | 80 — 800 |
| 2 | 800 — 2 000 |
| 3 | 2 000 — 3 200 |
| 4 | 3 200 — 4 800 |
| 5 | 4 800 — 7 200 |

À chaque nouvelle plateforme générée :
- 20% de chance → `DisappearingBlock` (évanescent)
- 10% suivant → `MovingBlock` (mobile)
- Sinon → `Block` normal (variant selon le niveau)
- 10% de chance → un `Bonus` est ajouté
- Toujours → une `Coin` est ajoutée
- 10% de chance → un `Enemy` est ajouté

---

## Contrôles

| Touche | Action |
|---|---|
| ← Flèche gauche | Déplacer Axel à gauche |
| → Flèche droite | Déplacer Axel à droite |
| Espace | Sauter (double saut possible) |
| ↓ Flèche bas | Plonger (accélération vers le bas) |

---

## Score

Le score final est calculé ainsi à l'écran de fin :

```
Score de base  = altitude maximale atteinte - altitude de départ
Bonus Score    = nombre de bonus collectés × 500
Score Total    = Score de base + Bonus Score
```

Les pièces ajoutent également +10 points au score interne du terrain.

---

## Audio

| Fichier | Déclenchement |
|---|---|
| `background_music.wav` | En boucle dès le lancement |
| `jump.wav` | À chaque saut |
| `coin_collect.wav` | Collecte d'une pièce |
| `bonus_collect.wav` | Collecte d'un bonus |
| `death_sound.wav` | Mort d'Axel |

---

## Installation et lancement

### Prérequis

```bash
java -version   # JDK 8 ou supérieur requis
```

### Compilation

```bash
# Depuis la racine du projet
javac *.java
```

### Lancement

```bash
java Hop
```

> **Important :** lancer depuis la racine du projet pour que les chemins `src/sounds/` et `Images/` soient résolus correctement.

---

## Auteur

Aly KONATE — Projet universitaire Java Swing
