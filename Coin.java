// Classe Coin : représente une pièce collectable dans le jeu
public class Coin {

    // --- Attributs
    private int x; // Position horizontale de la pièce
    private int y; // Position verticale (altitude) de la pièce

    // --- Constructeur
    // Méthode publique
    public Coin(int x, int y) {
        /*
         * Initialise une pièce avec les coordonnées spécifiées.
         * 
         * @param x : Position horizontale de la pièce
         * @param y : Position verticale (altitude) de la pièce
         */
        this.x = x;
        this.y = y;
    }

    // --- Méthodes d'accès aux attributs

    // Méthode publique : retourne la position x actuelle de la pièce
    public int getX() {
        /*
         * @return : La position x actuelle de la pièce
         */
        return x;
    }

    // Méthode publique : retourne la position y actuelle de la pièce
    public int getY() {
        /*
         * @return : La position y actuelle de la pièce
         */
        return y;
    }

    // Méthode publique : met à jour la position x de la pièce
    public void setX(int newX) {
        /*
         * Met à jour la position horizontale de la pièce.
         * 
         * @param newX : Nouvelle position x de la pièce
         */
        this.x = newX;
    }

    // Méthode publique : met à jour la position y de la pièce
    public void setY(int newY) {
        /*
         * Met à jour la position verticale de la pièce.
         * 
         * @param newY : Nouvelle position y de la pièce
         */
        this.y = newY;
    }

    // --- Méthode de collision

    // Méthode publique : vérifie si la pièce est collectée par Axel
    public boolean isCollectedBy(Axel axel) {
        /*
         * Vérifie si la position de la pièce est suffisamment proche de celle d'Axel
         * pour être considérée comme collectée.
         * 
         * @param axel : Instance du personnage Axel
         * @return : true si la pièce est collectée, false sinon
         */
        // Ajout d'une marge pour une meilleure détection
        int collisionMargin = 10; 
        return Math.abs(axel.getX() - this.x) < Axel.width + collisionMargin &&
            Math.abs(axel.getY() - this.y) < Axel.height + collisionMargin;
    }

    // --- Méthode d'affichage

    @Override
    public String toString() {
        /*
         * Retourne une représentation textuelle de la pièce, incluant ses coordonnées.
         * 
         * @return : Une chaîne de caractères décrivant la position de la pièce
         */
        return "Coin at (" + x + ", " + y + ")";
    }
}
