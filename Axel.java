import java.util.Iterator;
import java.util.List;
import javax.swing.Timer;
import java.awt.Rectangle;

public class Axel {
    // --- Les constantes globales
    public static final double maxFallSpeed = -12.0D; // Vitesse maximale de chute
    public static final double maxJumpSpeed = 20.0D; // Vitesse maximale de saut
    public static final double gravity = 1.0D;       // Accélération gravitationnelle
    public static final double diveSpeed = 3.0D;     // Vitesse de plongée
    public static final double lateralSpeed = 8.0D;  // Vitesse latérale
    public static final int width = 10;             // Largeur d'Axel
    public static final int height = 10;            // Hauteur d'Axel

    // --- Les attributs
    private double x;        // Position en x
    private double y;        // Position en y
    private double dx;       // Vitesse horizontale
    private double dy;       // Vitesse verticale
    private double tx;       // Position temporaire en x
    private double ty;       // Position temporaire en y
    private boolean falling; // Indique si Axel est en train de tomber
    private boolean jumping; // Indique si Axel saute
    private boolean diving;  // Indique si Axel chute
    private boolean left;    // Indique si Axel se déplace à gauche
    private boolean right;   // Indique si Axel se déplace à droite
    private boolean surviving; // Indique si Axel est toujours en vie
    private int maxAltitude = 0; // Altitude maximale atteinte
    private boolean isReachingPeak = false; // Indique si Axel atteint un sommet
    private boolean justLanded = false;    // Indique si Axel vient d'atterrir
    private final Field field;             // Champ de jeu associé

    private int jumpCount = 0;             // Compteur de sauts (pour le double saut)
    private boolean specialMoveUsed = false; // Indique si le mouvement spécial a été utilisé
    private boolean boosted = false;       // Indique si Axel est boosté

    private int coinsCollected = 0;        // Compteur de pièces collectées
    private int bonusesCollected = 0;      // Compteur de bonus collectés

    // --- Constructeur

    // Méthode publique
    public Axel(Field f, int x, int y) {
        /* 
         * @param f : Champ de jeu dans lequel Axel évolue
         * @param x : Position initiale en x
         * @param y : Position initiale en y
         */
        this.field = f;
        this.x = x;
        this.y = y;
        this.surviving = true; // Axel est vivant au départ
    }

    // Méthode publique : retourne la position x actuelle d'Axel
    public int getX() {
        /*
         * @return : La position x actuelle d'Axel sous forme d'entier
         */
        return (int) this.x;
    }

    // Méthode publique : retourne la position y actuelle d'Axel
    public int getY() {
        /*
         * @return : La position y actuelle d'Axel sous forme d'entier
         */
        return (int) this.y;
    }

    // Méthode publique : vérifie si Axel est tombé hors de l'écran
    public boolean fell() {
        /*
         * @return : true si Axel est tombé, false sinon
         */
        return !this.surviving;
    }

    // Méthode publique : retourne le score d'Axel
    public int getScore() {
        /*
         * @return : Score basé sur l'altitude maximale atteinte
         */
        return this.maxAltitude - this.field.getStartAltitude();
    }

    // Méthode publique : définit si Axel tombe
    public void setDiving(boolean diving) {
        /*
         * @param diving : true si Axel tombe, false sinon
         */
        this.diving = diving;
    }

    // Méthode publique : définit si Axel se déplace à gauche
    public void setLeft(boolean left) {
        /*
         * @param left : true si Axel se déplace à gauche, false sinon
         */
        this.left = left;
    }

    // Méthode publique : définit si Axel se déplace à droite
    public void setRight(boolean right) {
        /*
         * @param right : true si Axel se déplace à droite, false sinon
         */
        this.right = right;
    }

    // Méthode publique : retourne le nombre de pièces collectées
    public int getCoinsCollected() {
        /*
         * @return : Nombre de pièces collectées
         */
        return coinsCollected;
    }

    // Méthode publique : retourne le nombre de bonus collectés
    public int getBonusesCollected() {
        /*
         * @return : Nombre de bonus collectés
         */
        return bonusesCollected;
    }

    // Méthode publique : définit si Axel saute
    public void setJumping(boolean jumping) {
        /*
         * @param jumping : true si Axel saute, false sinon
         */
        if (jumping && jumpCount < 2) { // Autorise le double saut
            this.dy = maxJumpSpeed;
            this.falling = true;
            jumpCount++;
    
            // Joue le son de saut
            SoundPlayer.playSound("src/sounds/jump.wav");
        } else if (!jumping) {
            this.jumping = false; // Arrête le saut si le bouton est relâché
        }
    }    

    // Méthode publique : indique si Axel est toujours en vie
    public boolean isSurviving() {
        /*
         * @return : true si Axel est vivant, false sinon
         */
        return surviving;
    }

    // Méthode publique : met à jour la vitesse d'Axel
    public void updateSpeed() {
        /*
         * Met à jour les vitesses horizontale et verticale d'Axel en fonction
         * des contrôles et de la gravité
         */
        if (this.jumping && !this.falling) {
            this.dy = maxJumpSpeed;
            this.falling = true;
        }
        this.dx = 0.0D;
        if (this.left) this.dx = -lateralSpeed;
        if (this.right) this.dx = lateralSpeed;
        if (this.falling) {
            this.dy -= gravity;
            if (this.diving) this.dy -= diveSpeed;
            if (this.dy < maxFallSpeed) this.dy = maxFallSpeed;
        }
        this.tx = this.x + this.dx;
        this.ty = this.y + this.dy;

        // Vérifie si Axel atteint un sommet
        if (this.dy > 0) {
            isReachingPeak = true;
        } else if (this.dy < 0 && isReachingPeak) {
            isReachingPeak = false;
        }
    }

    // Méthode publique : vérifie la collision avec un bloc
    public void checkCollision(Block b) {
        /*
         * @param b : Bloc avec lequel vérifier une collision
         */
        int margin = 5; // Marge pour améliorer la détection de collision
        if (b.getAltitude() < this.ty || this.tx < b.getLeft() || this.tx > b.getRight()) {
            this.falling = true;
        } else {
            if (this.falling) {
                justLanded = true; // Axel vient d'atterrir
            }
            this.ty = b.getAltitude();
            this.dy = 0.0D;
            this.falling = false;
    
            // Déclenche la disparition si le bloc est un DisappearingBlock
            if (b instanceof DisappearingBlock) {
                ((DisappearingBlock) b).triggerDisappearance();
            }
    
            if (this.ty > this.maxAltitude) {
                this.maxAltitude = (int) this.ty;
                this.field.updateLevel(this.maxAltitude);
            }
        }
    }    

    // Méthode publique : met à jour l'état d'Axel
    public void update() {
        /*
         * Met à jour les positions, détecte les collisions, et gère les
         * événements liés au jeu pour Axel
         */
        updateSpeed();
        checkCollision(this.field.closestBlockBelow(this.y));
        collectCoins(this.field);
        collectBonus(this.field);
        checkEnemyCollision(this.field.getBlocks());
        this.x = this.tx;
        this.y = this.ty;
        if (this.y < this.field.getBottom() - 10) {
            this.surviving = false;
        }
    }

    // Méthode publique : collecte les pièces
    public void collectCoins(Field field) {
        /*
         * @param field : Champ de jeu contenant les pièces
         * Détecte les collisions avec les pièces et les collecte
         */
        Iterator<Coin> iterator = field.getCoins().iterator();
        while (iterator.hasNext()) {
            Coin coin = iterator.next();
            if (coin.isCollectedBy(this)) {
                iterator.remove();
                coinsCollected++;
                field.increaseScore(10);
    
                // Joue le son de collecte de pièce
                SoundPlayer.playSound("src/sounds/coin_collect.wav");
            }
        }
    }    

    // Méthode publique : collecte les bonus
    public void collectBonus(Field field) {
        /*
         * @param field : Champ de jeu contenant les bonus
         * Détecte les collisions avec les bonus et les collecte
         */
        Iterator<Bonus> iterator = field.getBonuses().iterator();
        while (iterator.hasNext()) {
            Bonus bonus = iterator.next();
            if (bonus.isCollectedBy(this)) {
                iterator.remove();
                bonusesCollected++;
                activateBoost();
    
                // Joue le son de collecte de bonus
                SoundPlayer.playSound("src/sounds/bonus_collect.wav");
            }
        }
    }       

    // Méthode privée : active un boost temporaire
    private void activateBoost() {
        /*
         * Active un boost temporaire de 5 secondes pour Axel
         */
        boosted = true;
        Timer timer = new Timer(5000, e -> boosted = false);
        timer.setRepeats(false);
        timer.start();
    }

    // Méthode publique : vérifie les collisions avec les ennemis
    public void checkEnemyCollision(List<Block> blocks) {
        /*
         * Vérifie les collisions entre Axel et les blocs ennemis.
         * Axel meurt si une collision avec un ennemi est détectée.
         * 
         * @param blocks : Liste des blocs, y compris les ennemis
         */
        for (Block block : blocks) {
            if (block instanceof Enemy) {
                Enemy enemy = (Enemy) block;
    
                // Définissez une hauteur supplémentaire pour l'image de l'ennemi
                int enemyHeight = 30; // Hauteur de l'image d'ennemi au-dessus du bloc
                int collisionMargin = 5; // Marge pour la détection
    
                // Détecte si Axel passe par le bloc ou son image au-dessus
                boolean collisionX = this.x + Axel.width > enemy.getLeft() - collisionMargin &&
                                     this.x < enemy.getRight() + collisionMargin;
                boolean collisionY = this.y < enemy.getAltitude() + enemyHeight &&
                                     this.y + Axel.height > enemy.getAltitude();
    
                if (collisionX && collisionY) {
                    this.surviving = false; // Axel meurt en cas de collision
                }
            }
        }
    }    
    
    public Rectangle getBoundingBox() {
        return new Rectangle(this.getX(), this.getY(), width, height);
    }    

    // Méthode publique : active un mouvement spécial
    public void activateSpecialMove() {
        /*
         * Active un mouvement spécial si non utilisé et si Axel a sauté au moins une fois
         */
        if (!specialMoveUsed && jumpCount > 0) {
            this.dy += 15;
            specialMoveUsed = true;
        }
    }

    // Méthode publique : indique si Axel vient d'atterrir
    public boolean hasJustLanded() {
        /*
         * @return : true si Axel vient d'atterrir, false sinon
         */
        return justLanded;
    }

    // Méthode publique : réinitialise l'état d'atterrissage
    public void resetLandingState() {
        /*
         * Réinitialise les paramètres liés à l'atterrissage
         */
        justLanded = false;
        jumpCount = 0;
    }

    // Méthode publique : indique si Axel atteint un sommet
    public boolean isPeak() {
        /*
         * @return : true si Axel atteint un sommet, false sinon
         */
        return isReachingPeak;
    }

    // Méthode publique : indique si Axel est en chute
    public boolean isFalling() {
        /*
         * @return : true si Axel est en chute, false sinon
         */
        return falling;
    }
}
