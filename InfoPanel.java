import java.awt.Graphics;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

// Classe InfoPanel : Panneau pour afficher les informations de jeu (niveau, score, pièces, bonus)
public class InfoPanel extends JPanel {

    // --- Attributs
    private Field field; // Référence au champ de jeu
    private Axel axel; // Référence au personnage principal
    private JLabel level; // Label pour afficher le niveau de difficulté
    private JLabel score; // Label pour afficher le score actuel
    private JLabel coinCount; // Label pour afficher le nombre de pièces collectées
    private JLabel bonusCount; // Label pour afficher le nombre de bonus collectés

    // --- Constructeur
    public InfoPanel(Field field, Axel axel) {
        /*
         * Initialise le panneau d'informations.
         * 
         * @param field : Référence au champ de jeu
         * @param axel : Référence au personnage principal
         */
        this.axel = axel;
        this.field = field;

        // Configuration de la disposition des labels
        setLayout(new GridLayout(1, 4)); // Ajustement pour afficher 4 labels (niveau, score, pièces, bonus)

        // Initialisation des labels
        this.level = new JLabel("Difficulté : " + field.getLevel());
        this.score = new JLabel("Score : " + axel.getScore());
        this.coinCount = new JLabel("Pièces : " + axel.getCoinsCollected());
        this.bonusCount = new JLabel("Bonus : " + axel.getBonusesCollected());

        // Ajout des labels au panneau
        add(this.level);
        add(this.score);
        add(this.coinCount);
        add(this.bonusCount);
    }

    // --- Méthodes publiques

    public void update() {
        /*
         * Met à jour les informations affichées sur le panneau.
         */
        this.level.setText("Difficulté : " + this.field.getLevel());
        this.score.setText("Score : " + this.axel.getScore());
        this.coinCount.setText("Pièces : " + this.axel.getCoinsCollected());
        this.bonusCount.setText("Bonus : " + this.axel.getBonusesCollected());
    }

    @Override
    public void paintComponent(Graphics g) {
        /*
         * Redessine le panneau avec les informations mises à jour.
         * 
         * @param g : Contexte graphique pour le dessin
         */
        super.paintComponent(g);
        update(); // Met à jour les informations avant de redessiner
        this.level.repaint(); // Redessine le label du niveau
        this.score.repaint(); // Redessine le label du score
        this.coinCount.repaint(); // Redessine le label des pièces
        this.bonusCount.repaint(); // Redessine le label des bonus
    }
}
