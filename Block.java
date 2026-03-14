import java.util.Random;

public class Block {
    // --- Attributs
    private int x;            // Position horizontale du bloc
    private int y;            // Position verticale (altitude) du bloc
    private int width;        // Largeur du bloc
    private int direction = 1; // Direction du mouvement (1 pour droite, -1 pour gauche)

    // --- Constantes globales
    public static final Block DUMMY = new Block(0, 0, 0); // Bloc factice (placeholder)
    private static final int minWidth = 50;               // Largeur minimale d'un bloc
    private static final int maxWidth = 100;              // Largeur maximale d'un bloc
    protected static final int SPEED = 2;                 // Vitesse de déplacement des blocs
    private static final Random random = new Random();    // Générateur de nombres aléatoires

    // --- Constructeur
    // Méthode publique
    public Block(int x, int y, int width) {
        /*
         * @param x : Position initiale en x
         * @param y : Position initiale en y
         * @param width : Largeur du bloc
         */
        this.x = x;
        this.y = y;
        this.width = width;
    }

    // --- Méthodes statiques

    // Méthode publique : génère un entier aléatoire entre deux bornes
    public static int nextInt(int min, int max) {
        /*
         * @param min : Valeur minimale (incluse)
         * @param max : Valeur maximale (exclue)
         * @return : Un entier aléatoire entre min et max
         */
        return min + random.nextInt(max - min);
    }

    // Méthode publique : génère un bloc aléatoire
    public static Block random(int level, int y, int fieldWidth) {
        /*
         * @param level : Niveau actuel du jeu (pour ajuster la difficulté)
         * @param y : Position verticale du bloc
         * @param fieldWidth : Largeur totale du champ de jeu
         * @return : Un nouveau bloc avec une position et une largeur aléatoires
         */
        int width = nextInt(50 - 5 * level, 100 - 10 * level);
        int x = nextInt(0, fieldWidth - width);
        return new Block(x, y, width);
    }

    // --- Méthodes d'accès aux attributs

    // Méthode publique : retourne la position x actuelle du bloc
    public int getX() {
        /*
         * @return : La position x actuelle du bloc
         */
        return x;
    }

    // Méthode publique : retourne la position y actuelle du bloc
    public int getY() {
        /*
         * @return : La position y actuelle du bloc
         */
        return y;
    }

    // Méthode publique : met à jour la position x du bloc
    public void setX(int newX) {
        /*
         * @param newX : Nouvelle position x du bloc
         */
        this.x = newX;
    }

    // Méthode publique : met à jour la position y du bloc
    public void setY(int newY) {
        /*
         * @param newY : Nouvelle position y du bloc
         */
        this.y = newY;
    }

    // Méthode publique : retourne l'altitude (y) actuelle du bloc
    public int getAltitude() {
        /*
         * @return : Altitude actuelle du bloc
         */
        return this.y;
    }

    // Méthode publique : retourne la position x du bord gauche du bloc
    public int getLeft() {
        /*
         * @return : Position x du bord gauche du bloc
         */
        return this.x;
    }

    // Méthode publique : retourne la position x du bord droit du bloc
    public int getRight() {
        /*
         * @return : Position x du bord droit du bloc
         */
        return this.x + this.width;
    }

    // Méthode publique : retourne la largeur actuelle du bloc
    public int getWidth() {
        /*
         * @return : Largeur actuelle du bloc
         */
        return this.width;
    }

    // --- Méthodes de mise à jour

    // Méthode publique : met à jour la position du bloc
    public void update(int fieldWidth) {
        /*
         * Met à jour la position horizontale du bloc en fonction de sa direction.
         * Change de direction lorsque le bloc atteint les bords du champ de jeu.
         * 
         * @param fieldWidth : Largeur totale du champ de jeu
         */
        this.x += direction * 2; // Mise à jour de la position horizontale
        this.setX(this.getX() + direction * SPEED);
        if (this.x <= 0 || this.x + this.width >= fieldWidth) {
            direction *= -1; // Inverse la direction
        }
    }
}
