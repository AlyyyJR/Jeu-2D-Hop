import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

// Classe GamePanel : Représente le panneau de jeu, gère les graphismes et les interactions utilisateur
public class GamePanel extends JPanel implements KeyListener {

    // --- Attributs
    private Image blockImage; // Image utilisée pour représenter un bloc
    private Image backgroundImage; // Image de fond du jeu
    private Image coinImage; // Image utilisée pour représenter une pièce
    private Image bonusImage; // Image utilisée pour représenter un bonus
    private Image enemyImage; // Image utilisée pour représenter un ennemi
    private Image[] walkRightImages; // Images pour l'animation de marche vers la droite
    private Image[] walkLeftImages; // Images pour l'animation de marche vers la gauche
    private Image jumpUpRightImage; // Image pour un saut vers le haut à droite
    private Image jumpUpLeftImage; // Image pour un saut vers le haut à gauche
    private Image jumpDownRightImage; // Image pour une descente vers le bas à droite
    private Image jumpDownLeftImage; // Image pour une descente vers le bas à gauche
    private Image diveRightImage; // Image pour une plongée à droite
    private Image diveLeftImage; // Image pour une plongée à gauche
    private Image idleRightImage; // Image par défaut lorsque le personnage est immobile (droite)
    private Image idleLeftImage; // Image par défaut lorsque le personnage est immobile (gauche)
    private Image currentImage; // Image actuelle du personnage (change selon son état)
    private boolean isWalkingRight = false; // Indique si le personnage marche vers la droite
    private boolean isWalkingLeft = false; // Indique si le personnage marche vers la gauche
    private boolean isGoingUp = false; // Indique si le personnage est en train de monter
    private boolean isFallingDown = false; // Indique si le personnage est en train de tomber
    private boolean isDiving = false; // Indique si le personnage est en train de plonger
    private boolean isOnGround = true; // Indique si le personnage est en contact avec le sol
    private boolean isIdle = true; // Indique si le personnage est immobile
    private boolean lastDirectionRight = true; // Sauvegarde la dernière direction du personnage (droite ou gauche)
    private static final int BLOCK_HEIGHT = 10; // Hauteur des blocs (fixe)
    private int frameCounter = 0; // Compteur pour gérer les frames d'animation
    private int animationIndex = 0; // Index pour l'image actuelle dans l'animation
    private int animationSpeed = 2; // Vitesse de l'animation (nombre de frames avant de changer d'image)
    private final Axel axel; // Référence au personnage principal
    private final Field field; // Référence au champ de jeu

    // --- Constructeur
    public GamePanel(Field field, Axel axel) {
        /*
         * Initialise le panneau de jeu avec les images, le personnage et le champ.
         * 
         * @param field : Le champ de jeu
         * @param axel : Le personnage principal
         */
        this.field = field;
        this.axel = axel;

        // Initialisation des images
        blockImage = new ImageIcon("Images/Fond/block2.png").getImage();
        backgroundImage = new ImageIcon("Images/Fond/back1.png").getImage();
        coinImage = new ImageIcon("Images/Coin/coin.gif").getImage();
        bonusImage = new ImageIcon("Images/Bonus/bonus.png").getImage();
        enemyImage = new ImageIcon("Images/Enemy/enemy.png").getImage();
        
        // Charger les animations de marche
        walkRightImages = new Image[]{
            new ImageIcon("Images/Axel/Cours/Droite/cours1.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours2.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours3.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours4.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours5.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours6.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours7.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours8.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours9.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Droite/cours10.png").getImage()
        };

        walkLeftImages = new Image[]{
            new ImageIcon("Images/Axel/Cours/Gauche/cours1.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours2.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours3.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours4.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours5.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours6.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours7.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours8.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours9.png").getImage(),
            new ImageIcon("Images/Axel/Cours/Gauche/cours10.png").getImage()
        };
            

        // Charger les images pour d'autres états du personnage
        jumpUpRightImage = new ImageIcon("Images/Axel/Saut/Droite/jump.png").getImage();
        jumpUpLeftImage = new ImageIcon("Images/Axel/Saut/Gauche/jump.png").getImage();
        jumpDownRightImage = new ImageIcon("Images/Axel/Saut/Droite/fall.png").getImage();
        jumpDownLeftImage = new ImageIcon("Images/Axel/Saut/Gauche/fall.png").getImage();
        diveRightImage = new ImageIcon("Images/Axel/Saut/Droite/dive.png").getImage();
        diveLeftImage = new ImageIcon("Images/Axel/Saut/Gauche/dive.png").getImage();
        idleRightImage = new ImageIcon("Images/Axel/Base/base.png").getImage();
        idleLeftImage = new ImageIcon("Images/Axel/Base/base.png").getImage();
        
        currentImage = idleRightImage; 
        setPreferredSize(new Dimension(field.width, field.height));
    }

    // --- Méthodes publiques
    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyPressed(KeyEvent e) {
         /*
         * Gère les actions à effectuer lorsque des touches sont pressées.
         * 
         * @param e : L'événement de la touche pressée
         */
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP: // Saut
                this.axel.setJumping(true);
                isGoingUp = true;
                isOnGround = false;
                isFallingDown=false;
                currentImage = getCurrentImage();
                break;
            case KeyEvent.VK_DOWN: // Chute
                this.axel.setDiving(true);
                isGoingUp = false;
                isDiving = true;
                isFallingDown = false;
                currentImage = getCurrentImage();
                break;
            case KeyEvent.VK_LEFT: // Déplacement à gauche
                this.axel.setLeft(true);
                isWalkingLeft = true;
                isWalkingRight = false;
                isIdle = false;
                lastDirectionRight = false;
                break;
            case KeyEvent.VK_RIGHT: // Déplacement à droite
                this.axel.setRight(true);
                isWalkingRight = true;
                isWalkingLeft = false;
                isIdle = false;
                lastDirectionRight = true;
                break;
            case KeyEvent.VK_SPACE: // Mouvement spécial - double saut
                this.axel.activateSpecialMove();
                break;
        }
        updateAnimation();
        updateJumpState();
        repaint();
    }
    
    public void keyReleased(KeyEvent e) {
        /*
         * Gère les actions à effectuer lorsque des touches sont relâchées.
         * 
         * @param e : L'événement de la touche relâchée
         */
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP: // Arrêt de sauter
                this.axel.setJumping(false);
                break;
            case KeyEvent.VK_DOWN: // Arrêt de plonger
                this.axel.setDiving(false);
                isDiving = false;
                isFallingDown = true;
                currentImage = getCurrentImage();
                break;
            case KeyEvent.VK_LEFT: // Arrêt déplacement à gauche
                this.axel.setLeft(false);
                isWalkingLeft = false;
                isIdle = true;
                break;
            case KeyEvent.VK_RIGHT: // Arrêt déplacement à droite
                this.axel.setRight(false);
                isWalkingRight = false;
                isIdle = true;
                break;
        }
        updateAnimation();
        updateJumpState();
        repaint();
    }

    // --- Méthode privée : Retourne l'image actuelle d'Axel en fonction de son état
    private Image getCurrentImage() {
        /*
        * Détermine l'image actuelle d'Axel selon son état (montée, chute, marche, plongeon, etc.)
        * 
        * @return : L'image correspondant à l'état actuel d'Axel
        */
        
        // Si le personnage est en l'air (non au sol)
        if (!isOnGround) {
            // Si le personnage est en plongée
            if (isDiving) {
                return lastDirectionRight ? diveRightImage : diveLeftImage; // Plongée selon la dernière direction
            }

            // Si le personnage est en montée (saut vers le haut)
            if (isGoingUp) {
                if (isWalkingRight) {
                    return jumpUpRightImage; // Image de montée à droite
                } else if (isWalkingLeft) {
                    return jumpUpLeftImage; // Image de montée à gauche
                } else {
                    return lastDirectionRight ? jumpUpRightImage : jumpUpLeftImage; // Si immobile, utilise la dernière direction
                }
            } 
            // Si le personnage est en descente (chute)
            else if (isFallingDown) {
                if (isWalkingRight) {
                    return jumpDownRightImage; // Image de descente à droite
                } else if (isWalkingLeft) {
                    return jumpDownLeftImage; // Image de descente à gauche
                } else {
                    return lastDirectionRight ? jumpDownRightImage : jumpDownLeftImage; // Si immobile, utilise la dernière direction
                }
            }
        }

        // Si le personnage est au sol
        else {
            // Si le personnage marche à droite
            if (isWalkingRight) {
                if (axel.isFalling()) {
                    return jumpDownRightImage;
                } else {
                    return walkRightImages[animationIndex]; // Animation de marche vers la droite
                }
            }

            // Si le personnage marche à gauche
            if (isWalkingLeft) {
                if (axel.isFalling()) {
                    return jumpDownLeftImage;
                } else {
                    return walkLeftImages[animationIndex]; // Animation de marche vers la gauche
                }
            }

            // Si le personnage est immobile
            if (isIdle) {
                if (axel.isFalling()) {
                    return lastDirectionRight ? jumpDownRightImage : jumpDownLeftImage;
                } else {
                    return lastDirectionRight ? idleRightImage : idleLeftImage; // Image idle selon la dernière direction
                }
            }
        }

        // Par défaut, renvoie l'image idle à droite
        return idleRightImage;
    }

    // --- Méthode publique : Met à jour l'état de saut d'Axel
    public void updateJumpState() {
        /*
        * Met à jour les indicateurs d'état d'Axel (montée, chute, atterrissage, etc.)
        * et actualise l'image actuelle en conséquence.
        */

        if (axel.hasJustLanded()) {
            isOnGround = true;          // Axel est au sol
            isFallingDown = false;      // Pas de chute
            isDiving = false;           // Pas de plongée
            currentImage = getCurrentImage(); // Actualise l'image
            axel.resetLandingState();   // Réinitialise l'état d'atterrissage
        }
        if (axel.isFalling()) {
            isGoingUp = false;          // Axel ne monte plus
            isFallingDown = true;       // Axel descend
            currentImage = getCurrentImage();
        }
        if (!axel.isPeak() && !isOnGround) {
            isGoingUp = false;          // Axel ne monte plus
            isFallingDown = true;       // Axel descend
            currentImage = getCurrentImage(); // Met à jour l'image pour la chute
        } else if (axel.isPeak() && axel.getY() > 0) {
            isGoingUp = true;           // Axel monte
            isFallingDown = false;      // Pas encore de chute
            currentImage = getCurrentImage();
        }
    }

    // --- Méthode publique : Met à jour l'animation d'Axel
    public void updateAnimation() {
        /*
        * Met à jour l'image actuelle d'Axel en fonction de son animation (marche,
        * saut, chute, etc.).
        */

        // Si Axel marche à droite
        if (isWalkingRight) {
            if (axel.isFalling()) {
                currentImage = jumpDownRightImage; // Image de chute à droite
            } else {
                frameCounter++;
                if (frameCounter >= animationSpeed) {
                    animationIndex = (animationIndex + 1) % walkRightImages.length; // Avance dans l'animation
                    frameCounter = 0; // Réinitialise le compteur
                }
                currentImage = walkRightImages[animationIndex]; // Image courante
            }
        }

        // Si Axel marche à gauche
        else if (isWalkingLeft) {
            if (axel.isFalling()) {
                currentImage = jumpDownLeftImage; // Image de chute à gauche
            } else {
                frameCounter++;
                if (frameCounter >= animationSpeed) {
                    animationIndex = (animationIndex + 1) % walkLeftImages.length; // Avance dans l'animation
                    frameCounter = 0; // Réinitialise le compteur
                }
                currentImage = walkLeftImages[animationIndex]; // Image courante
            }
        }

        // Si Axel est immobile
        else {
            if (axel.isFalling()) {
                currentImage = lastDirectionRight ? jumpDownRightImage : jumpDownLeftImage; // Image de chute immobile
            } else {
                animationIndex = 0; // Réinitialise à l'image idle
                frameCounter = 0;
                currentImage = lastDirectionRight ? idleRightImage : idleLeftImage; // Image idle
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        /*
        * Méthode qui redessine tous les éléments du panneau de jeu : 
        * le fond, les blocs, les pièces, les bonus, les ennemis et Axel.
        * 
        * @param g : L'objet Graphics utilisé pour dessiner les éléments à l'écran.
        */
        super.paintComponent(g); // Appelle la méthode de base pour redessiner le composant.

        // Met à jour l'état de saut d'Axel (montée, descente, etc.)
        updateJumpState();

        // --- Dessiner le fond
        g.drawImage(
            backgroundImage,  // L'image de fond
            0,                // Position X
            0,                // Position Y
            getWidth(),       // Largeur : occupe toute la fenêtre
            getHeight(),      // Hauteur : occupe toute la fenêtre
            null              // Observateur (souvent null)
        );

        // --- Dessiner chaque bloc avec l'image associée
        for (Block block : this.field) {
            g.drawImage(
                blockImage,                        // L'image à dessiner
                block.getLeft(),                   // Position X (bord gauche du bloc)
                this.field.getTop() - block.getAltitude(), // Position Y calculée pour ajuster à l'écran
                block.getWidth(),                  // Largeur du bloc
                BLOCK_HEIGHT,                      // Hauteur du bloc
                null                               // Observateur (souvent null)
            );
        }

        // --- Dessiner Axel (le personnage)
        g.drawImage(
            currentImage,                              // L'image actuelle d'Axel
            this.axel.getX() - 23,                     // Position X, ajustée pour centrer l'image
            this.field.getTop() - this.axel.getY() - 48, // Position Y, ajustée pour centrer l'image
            48, 48,                                   // Taille de l'avatar (48x48 pixels)
            null
        );

        // --- Dessin des pièces
        for (Coin coin : field.getCoins()) {
            g.drawImage(
                coinImage,                             // Image de la pièce
                coin.getX(),                           // Position X
                field.getTop() - coin.getY(),          // Position Y
                20, 20,                                // Taille de l'image (20x20 pixels)
                null
            );
        }

        // --- Dessin des bonus
        for (Bonus bonus : field.getBonuses()) {
            g.drawImage(
                bonusImage,                            // Image du bonus
                bonus.getX(),                          // Position X
                field.getTop() - bonus.getY(),         // Position Y
                20, 20,                                // Taille de l'image (20x20 pixels)
                null
            );
        }

        // --- Dessin des ennemis
        for (Block block : field) {
            if (block instanceof Enemy) {
                // Dessiner le bloc de l'ennemi
                g.drawImage(
                    blockImage,                        // Image du bloc
                    block.getLeft(),                   // Position X
                    field.getTop() - block.getAltitude(), // Position Y
                    block.getWidth(),                  // Largeur
                    BLOCK_HEIGHT,                      // Hauteur du bloc
                    null
                );
        
                // Dessiner l'image de l'ennemi au-dessus du bloc
                g.drawImage(
                    enemyImage,                        // Image de l'ennemi
                    block.getLeft(),                   // Position X
                    field.getTop() - block.getAltitude() - 50, // Position Y (au-dessus du bloc)
                    block.getWidth(),                  // Largeur
                    50,                                // Hauteur de l'image
                    null
                );
            }
        }        
    }
}
