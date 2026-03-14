import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class Hop {
    // --- Attributs de la classe Hop ---
    public static final int WIDTH = 400;  // Largeur de la fenêtre
    public static final int HEIGHT = 600; // Hauteur de la fenêtre

    private final JFrame frame;        // Fenêtre principale du jeu
    private final Field field;         // Terrain de jeu
    private final Axel axel;           // Personnage contrôlé par le joueur
    private Timer timer;               // Timer pour rafraîchir le jeu
    private GamePanel gamePanel;       // Panneau pour afficher le jeu
    private InfoPanel infoPanel;       // Panneau d'informations (score, niveau)

    // --- Constructeur ---
    public Hop() {
        /*
         * Initialise les éléments du jeu, la fenêtre et les panneaux.
         * 
         * @param None
         */
        this.field = new Field(400, 600); // Initialise le terrain de jeu
        this.axel = new Axel(this.field, 200, this.field.getAltitudeGap() / 2); // Place Axel
        this.gamePanel = new GamePanel(this.field, this.axel); // Initialise le panneau de jeu
        this.infoPanel = new InfoPanel(this.field, this.axel); // Initialise le panneau d'informations
        this.frame = new JFrame("Hop!"); // Crée la fenêtre
        this.frame.setLayout(new BorderLayout()); // Utilise un layout en BorderLayout
        this.frame.add(this.gamePanel, "Center"); // Place le panneau de jeu au centre
        this.frame.add(this.infoPanel, "North");  // Place le panneau d'informations en haut
        this.frame.addKeyListener(this.gamePanel); // Ajoute un écouteur pour les touches
        this.frame.pack(); // Ajuste la taille de la fenêtre
        this.frame.setVisible(true); // Rend la fenêtre visible
        this.frame.setDefaultCloseOperation(3); // Définit l'action de fermeture
        // Joue la musique de fond
        MusicPlayer.playBackgroundMusic("src/sounds/background_music.wav");
    }

    // --- Méthodes publiques ---
    public void round() {
        /*
         * Met à jour les états du jeu à chaque tour :
         * - Met à jour Axel et le terrain.
         * - Vérifie les collisions.
         * - Rafraîchit l'affichage.
         * - Termine le jeu si Axel est touché.
         *
         * @param None
         */
        this.axel.update(); // Mise à jour de l'état d'Axel
        this.field.update(); // Mise à jour des blocs, pièces et bonus

        this.gamePanel.updateAnimation(); // Met à jour l'animation
        this.gamePanel.updateJumpState(); // Met à jour l'état de saut
        this.frame.repaint(); // Redessine la fenêtre

        // Vérifie si Axel a survécu
        if (!this.axel.isSurviving()) {
             // Joue le son de mort
            SoundPlayer.playSound("src/sounds/death_sound.wav");
            gameOverScreen(this.axel.getScore()); // Affiche l'écran de fin
        }
    }

    public boolean over() {
        /*
         * Vérifie si le jeu est terminé (Axel est tombé).
         *
         * @return true si le jeu est terminé, false sinon.
         */
        return this.axel.fell();
    }

    public void gameOverScreen(int score) {
        /*
         * Affiche l'écran de fin avec le score final et des options.
         * 
         * @param score : Score final du joueur.
         */
        MusicPlayer.stopBackgroundMusic(); // Arrête la musique de fond
    
        // Calcul des points bonus
        int bonusScore = axel.getBonusesCollected() * 500; // 500 points par bonus
        int finalScore = score + bonusScore;
    
        this.frame.getContentPane().removeAll(); // Supprime les anciens composants
        JLabel label = new JLabel("<html>Score : " + score + "<br>Bonus Score : +" + bonusScore + "<br>Score Total : " + finalScore + "</html>");
        label.setFont(new Font("Verdana", Font.BOLD, 20)); // Style du texte
        label.setHorizontalAlignment(JLabel.CENTER); // Centrer le texte
    
        JButton restartButton = new JButton("Rejouer"); // Bouton pour relancer le jeu
        restartButton.addActionListener(e -> {
            this.frame.dispose(); // Ferme la fenêtre actuelle
            main(null); // Relance le jeu
        });
    
        JButton quitButton = new JButton("Quitter"); // Bouton pour quitter le jeu
        quitButton.addActionListener(e -> System.exit(0)); // Quitte le programme
    
        JPanel panel = new JPanel(new GridLayout(2, 1)); // Panneau avec deux boutons
        panel.add(restartButton);
        panel.add(quitButton);
    
        this.frame.setLayout(new BorderLayout());
        this.frame.add(label, BorderLayout.CENTER); // Ajoute le score au centre
        this.frame.add(panel, BorderLayout.SOUTH); // Ajoute les boutons en bas
        this.frame.revalidate(); // Rafraîchit l'affichage
        this.frame.repaint();
    }    

    public static void main(String[] args) {
        /*
         * Point d'entrée principal du programme.
         * Initialise le jeu et démarre la boucle.
         * 
         * @param args : Arguments de la ligne de commande.
         */
        Hop game = new Hop(); // Crée une instance du jeu
        game.timer = new Timer(40, e -> { // Rafraîchit le jeu toutes les 40 ms
            game.round();
            if (game.over()) {
                game.timer.stop(); // Arrête le jeu si terminé
                game.frame.remove(game.gamePanel); // Supprime le panneau de jeu
            }
        });
        game.timer.start(); // Démarre le timer
    }
}
