// Classe Bonus : représente un bonus collectable dans le jeu
public class Bonus {

    // --- Attributs
    private int x; // Position horizontale du bonus
    private int y; // Position verticale (altitude) du bonus

    // --- Constructeur
    // Méthode publique
    public Bonus(int x, int y) {
        /*
         * Initialise un bonus avec les coordonnées spécifiées.
         * 
         * @param x : Position horizontale du bonus
         * @param y : Position verticale (altitude) du bonus
         */
        this.x = x;
        this.y = y;
    }

    // --- Méthodes d'accès aux attributs

    // Méthode publique : retourne la position x actuelle du bonus
    public int getX() {
        /*
         * @return : La position x actuelle du bonus
         */
        return x;
    }

    // Méthode publique : retourne la position y actuelle du bonus
    public int getY() {
        /*
         * @return : La position y actuelle du bonus
         */
        return y;
    }

    // Méthode publique : met à jour la position x du bonus
    public void setX(int newX) {
        /*
         * Met à jour la position horizontale du bonus.
         * 
         * @param newX : Nouvelle position x du bonus
         */
        this.x = newX;
    }

    // Méthode publique : met à jour la position y du bonus
    public void setY(int newY) {
        /*
         * Met à jour la position verticale du bonus.
         * 
         * @param newY : Nouvelle position y du bonus
         */
        this.y = newY;
    }

    // --- Méthode de collision

    // Méthode publique : vérifie si le bonus est collecté par Axel
    public boolean isCollectedBy(Axel axel) {
        /*
         * Vérifie si la position du bonus est suffisamment proche de celle d'Axel
         * pour être considérée comme collectée.
         * 
         * @param axel : Instance du personnage Axel
         * @return : true si le bonus est collecté, false sinon
         */
        // Ajout d'une marge pour une meilleure détection
        int collisionMargin = 1; 
        return Math.abs(axel.getX() - this.x) < Axel.width + collisionMargin &&
            Math.abs(axel.getY() - this.y) < Axel.height + collisionMargin;
    }

    // --- Méthode d'affichage

    @Override
    public String toString() {
        /*
         * Retourne une représentation textuelle du bonus, incluant ses coordonnées.
         * 
         * @return : Une chaîne de caractères décrivant la position du bonus
         */
        return "Bonus at (" + x + ", " + y + ")";
    }
}
