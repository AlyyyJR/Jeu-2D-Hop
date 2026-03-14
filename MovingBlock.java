// Classe MovingBlock héritant de Block
public class MovingBlock extends Block {

    // --- Attributs
    private int direction = 1; // Direction de déplacement : 1 pour droite, -1 pour gauche
    private static final int SPEED = 2; // Vitesse de déplacement horizontale

    // --- Constructeur
    // Méthode publique
    public MovingBlock(int x, int y, int width) {
        /*
         * Initialise un bloc mobile avec les coordonnées et la largeur spécifiées.
         * 
         * @param x : Position horizontale du bloc
         * @param y : Position verticale (altitude) du bloc
         * @param width : Largeur du bloc
         */
        super(x, y, width); // Appelle le constructeur de la classe parent Block
    }

    // --- Méthodes d'accès aux attributs (overrides)

    // Méthode publique : retourne la position x actuelle du bloc
    public int getX() {
        /*
         * @return : La position x actuelle du bloc
         */
        return super.getX();
    }

    // Méthode publique : met à jour la position x du bloc
    public void setX(int newX) {
        /*
         * @param newX : Nouvelle position x du bloc
         */
        super.setX(newX);
    }

    // --- Méthode de mise à jour (override)

    // Méthode publique : met à jour la position du bloc mobile
    @Override
    public void update(int fieldWidth) {
        /*
         * Met à jour la position horizontale du bloc mobile en fonction de sa direction.
         * Change de direction lorsque le bloc atteint les bords du champ de jeu.
         * 
         * @param fieldWidth : Largeur totale du champ de jeu
         */
        this.setX(this.getX() + SPEED * direction); // Déplacement horizontal
        if (this.getX() <= 0 || this.getX() + this.getWidth() >= fieldWidth) {
            direction *= -1; // Inverse la direction aux bords
        }
    }
}
