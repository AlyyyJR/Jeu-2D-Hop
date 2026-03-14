import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Classe Field : Représente le champ de jeu, contenant les blocs, pièces, bonus et ennemis
public class Field implements Iterable<Block> {

    // --- Attributs
    public final int width; // Largeur du champ de jeu
    public final int height; // Hauteur du champ de jeu
    private int score = 0; // Score actuel du joueur

    private static final int altitudeGap = 80; // Espace vertical entre les blocs
    private static final int startAltitude = 40; // Altitude de départ
    private int level = 0; // Niveau actuel
    private static final int[] threshold = new int[]{80, 800, 2000, 3200, 4800, 7200}; // Seuils des niveaux
    private static final int maxLevel = threshold.length; // Nombre maximum de niveaux

    private int bottom; // Bord inférieur du champ visible
    private int top; // Bord supérieur du champ visible
    private final ArrayDeque<Block> blocks = new ArrayDeque<>(); // Liste des blocs dans le champ
    private final List<Coin> coins = new ArrayList<>(); // Liste des pièces
    private final List<Bonus> bonuses = new ArrayList<>(); // Liste des bonus
    private final List<Enemy> enemies = new ArrayList<>(); // Liste des ennemis

    // --- Constructeur
    public Field(int width, int height) {
        /*
         * Initialise le champ de jeu avec une largeur et une hauteur données.
         * Place les blocs initiaux.
         * 
         * @param width : Largeur du champ
         * @param height : Hauteur du champ
         */
        this.width = width;
        this.height = height;
        this.bottom = 0;
        this.top = height;

        // Initialisation des blocs de départ
        blocks.addFirst(new Block((width - 100) / 2, 40, 100));
        for (int alt = 120; alt < this.top; alt += 80) {
            addBlock(alt);
        }
    }

    // --- Méthodes publiques

    public void updateLevel(int y) {
        /*
         * Met à jour le niveau en fonction de l'altitude atteinte.
         * 
         * @param y : Altitude actuelle du joueur
         */
        if (this.level >= maxLevel) {
            return;
        }
        if (y > threshold[this.level]) {
            this.level++;
        }
    }

    public int getLevel() {
        /*
         * Retourne le niveau actuel.
         * 
         * @return : Niveau actuel
         */
        return this.level;
    }

    public int getStartAltitude() {
        /*
         * Retourne l'altitude de départ.
         * 
         * @return : Altitude de départ
         */
        return startAltitude;
    }

    public Iterator<Block> iterator() {
        /*
         * Retourne un itérateur pour parcourir les blocs.
         * 
         * @return : Itérateur des blocs
         */
        return this.blocks.iterator();
    }

    public int getBottom() {
        /*
         * Retourne la limite inférieure du champ visible.
         * 
         * @return : Bord inférieur
         */
        return this.bottom;
    }

    public int getTop() {
        /*
         * Retourne la limite supérieure du champ visible.
         * 
         * @return : Bord supérieur
         */
        return this.top;
    }

    public int getAltitudeGap() {
        /*
         * Retourne l'écart vertical entre les blocs.
         * 
         * @return : Écart vertical
         */
        return altitudeGap;
    }

    public int scrollY() {
        /*
         * Retourne la quantité de défilement vertical en fonction du niveau.
         * 
         * @return : Quantité de défilement
         */
        return this.level;
    }

    public void increaseScore(int amount) {
        /*
         * Augmente le score du joueur.
         * 
         * @param amount : Points à ajouter au score
         */
        this.score += amount;
    }

    public int getScore() {
        /*
         * Retourne le score actuel.
         * 
         * @return : Score actuel
         */
        return this.score;
    }

    public void scrollUp() {
        /*
         * Fait défiler le champ de jeu vers le haut.
         * Supprime les blocs en dehors de la vue et ajoute de nouveaux blocs.
         */
        this.bottom += scrollY();
        this.top += scrollY();
        Block lowestBlock = this.blocks.getLast();
        Block highestBlock = this.blocks.getFirst();
        if (lowestBlock.getAltitude() < this.bottom) {
            this.blocks.removeLast();
        }
        if (this.top - highestBlock.getAltitude() >= 80) {
            addBlock(highestBlock.getAltitude() + 80);
        }
    }

    public void update() {
        /*
         * Met à jour l'état du champ (défilement et suppression des éléments hors écran).
         */
        scrollUp();
        removeOffScreenItems();
    
        // Supprime les blocs inactifs
        Iterator<Block> iterator = blocks.iterator();
        while (iterator.hasNext()) {
            Block block = iterator.next();
            if (block instanceof DisappearingBlock && !((DisappearingBlock) block).isActive()) {
                iterator.remove();
            } else if (block instanceof MovingBlock) {
                ((MovingBlock) block).update(width);
            }
        }
    }       

    public void removeOffScreenItems() {
        /*
         * Supprime les pièces et bonus qui sont en dehors de la zone visible.
         */
        coins.removeIf(coin -> coin.getY() < bottom);
        bonuses.removeIf(bonus -> bonus.getY() < bottom);
    }

    public Block closestBlockBelow(double y) {
        /*
         * Trouve le bloc le plus proche sous une certaine altitude.
         * 
         * @param y : Altitude de référence
         * @return : Bloc le plus proche en dessous ou un bloc fictif si aucun n'est trouvé
         */
        for (Block block : this.blocks) {
            if (block.getAltitude() <= y) {
                return block;
            }
        }
        return Block.DUMMY;
    }

    public List<Block> getBlocks() {
        /*
         * Retourne la liste de tous les blocs du champ.
         * 
         * @return : Liste des blocs
         */
        return new ArrayList<>(this.blocks); // Convertit l'ArrayDeque en ArrayList
    }    

    public List<Coin> getCoins() {
        /*
         * Retourne la liste des pièces.
         * 
         * @return : Liste des pièces
         */
        return coins;
    }

    public List<Bonus> getBonuses() {
        /*
         * Retourne la liste des bonus.
         * 
         * @return : Liste des bonus
         */
        return bonuses;
    }

    public List<Enemy> getEnemies() {
        /*
         * Retourne la liste des ennemis.
         * 
         * @return : Liste des ennemis
         */
        return enemies;
    }

    public void scrollToFollow(Axel axel) {
        /*
         * Fait défiler le champ de jeu pour suivre le personnage.
         * 
         * @param axel : Instance du personnage principal
         */
        int scrollThreshold = this.height / 2; // Déclenchement du défilement au milieu de l'écran.
        if (axel.getY() > scrollThreshold) {
            int scrollAmount = axel.getY() - scrollThreshold;
            this.bottom += scrollAmount;
            this.top += scrollAmount;

            // Déplace tous les blocs et objets dans le champ
            for (Block block : blocks) {
                block.setY(block.getAltitude() - scrollAmount);
            }
            for (Coin coin : coins) {
                coin.setY(coin.getY() - scrollAmount);
            }
            for (Bonus bonus : bonuses) {
                bonus.setY(bonus.getY() - scrollAmount);
            }
            for (Enemy enemy : enemies) {
                enemy.setY(enemy.getAltitude() - scrollAmount);
            }
        }
    }

    // --- Méthodes privées

    private void addBlock(int y) {
        /*
         * Ajoute un nouveau bloc à une certaine altitude.
         * Peut également ajouter des pièces, bonus ou ennemis.
         *
         * @param y : Altitude du nouveau bloc
         */
        double randomValue = Math.random();
        if (randomValue < 0.2) { // 20% de chance de créer un bloc qui disparaît
            blocks.addFirst(new DisappearingBlock(Block.nextInt(0, width - 100), y, Block.nextInt(50, 100)));
        } else if (randomValue < 0.3) { // 30% de chance de créer un bloc mobile
            blocks.addFirst(new MovingBlock(Block.nextInt(0, width - 100), y, Block.nextInt(50, 100)));
        } else {
            blocks.addFirst(Block.random(level, y, width));
        }
        if (Math.random() < 0.1) addBonus(y); // 10% de chance d'ajouter un bonus
        addCoin(y);
        if (Math.random() < 0.1) addEnemy(y); // 10% de chance d'ajouter un ennemi
    }        

    private void addCoin(int y) {
        /*
         * Ajoute une pièce à une certaine altitude.
         * 
         * @param y : Altitude de la pièce
         */
        coins.add(new Coin(Block.nextInt(0, width), y));
    }

    private void addBonus(int y) {
        /*
         * Ajoute un bonus à une certaine altitude.
         * 
         * @param y : Altitude du bonus
         */
        bonuses.add(new Bonus(Block.nextInt(0, width), y));
    }

    private void addEnemy(int y) {
        /*
         * Ajoute un ennemi à une certaine altitude.
         * 
         * @param y : Altitude de l'ennemi
         */
        blocks.addFirst(new Enemy(Block.nextInt(0, width - 100), y, Block.nextInt(50, 100)));
    }
}
