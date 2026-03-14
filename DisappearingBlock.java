import javax.swing.Timer;

public class DisappearingBlock extends Block {
    private boolean active; // Indique si le bloc est actif (visible et utilisable)
    private boolean triggered; // Indique si le bloc a été déclenché

    public DisappearingBlock(int x, int y, int width) {
        super(x, y, width);
        this.active = true;
        this.triggered = false;
    }

    // Vérifie si le bloc est actif
    public boolean isActive() {
        return this.active;
    }

    // Déclenche la disparition du bloc après 1 seconde
    public void triggerDisappearance() {
        if (!triggered) {
            triggered = true;
            Timer timer = new Timer(1000, e -> this.active = false);
            timer.setRepeats(false); // Le timer ne se répète pas
            timer.start();
        }
    }
}
