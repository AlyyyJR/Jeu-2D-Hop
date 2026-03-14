import java.awt.Rectangle;

// Classe Enemy héritant de Block
public class Enemy extends Block {

    // --- Attributs
    private int direction = 1; // Direction de déplacement : 1 pour droite, -1 pour gauche

    // --- Constructeur
    // Méthode publique
    public Enemy(int x, int y, int width) {
        /*
         * Initialise un ennemi avec les coordonnées, la largeur et les attributs d'un bloc.
         * 
         * @param x : Position horizontale de l'ennemi
         * @param y : Position verticale (altitude) de l'ennemi
         * @param width : Largeur de l'ennemi
         */
        super(x, y, width); // Appelle le constructeur de la classe parent Block
    }

    // --- Méthodes d'accès aux attributs (overrides)
    
    // Méthode publique : retourne la position x actuelle de l'ennemi
    public int getX() {
        /*
         * @return : La position x actuelle de l'ennemi
         */
        return super.getX();
    }

    // Méthode publique : met à jour la position x de l'ennemi
    public void setX(int newX) {
        /*
         * @param newX : Nouvelle position x de l'ennemi
         */
        super.setX(newX);
    }

    // Méthode publique : retourne la position y actuelle de l'ennemi
    public int getY() {
        /*
         * @return : La position y actuelle de l'ennemi
         */
        return super.getY();
    }

    // Méthode publique : met à jour la position y de l'ennemi
    public void setY(int newY) {
        /*
         * @param newY : Nouvelle position y de l'ennemi
         */
        super.setY(newY);
    }

    // --- Méthodes de mise à jour (overrides)

    // Méthode publique : met à jour la position de l'ennemi
    @Override
    public void update(int fieldWidth) {
        /*
         * Met à jour la position horizontale de l'ennemi en fonction de sa direction.
         * Change de direction lorsque l'ennemi atteint les bords du champ de jeu.
         * 
         * @param fieldWidth : Largeur totale du champ de jeu
         */
        this.setX(this.getX() + direction * 2); // Mise à jour horizontale de la position
        this.setX(this.getX() + SPEED * direction); // Applique la vitesse
        if (this.getX() <= 0 || this.getX() + this.getWidth() >= fieldWidth) {
            direction *= -1; // Inverse la direction aux bords du champ
        }
    }

    public Rectangle getBoundingBox() {
        return new Rectangle(this.getLeft(), this.getAltitude(), this.getWidth(), this.getWidth());
    }    
}
