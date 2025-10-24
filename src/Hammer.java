import bagel.*;

public class Hammer extends Item {
    private static final Image HAMMER_IMAGE = new Image("res/hammer.png");
    private boolean isCollected;

    /**
     * Constructor for the Hammer class.
     * Initializes the hammer's position and sets the collected flag to false.
     *
     * @param x The center x-coordinate of the hammer.
     * @param y The center y-coordinate of the hammer.
     * @param game The game instance, passed to the superclass for initialization.
     */
    public Hammer(int x, int y, ShadowDonkeyKong game) {
        super(x, y, HAMMER_IMAGE, game);
        isCollected = false;
    }

    /**
     * Returns the status of whether the hammer has been collected.
     */
    public boolean isCollected() {
        return isCollected;
    }

    /**
     * Sets the collected status of the hammer.
     */
    public void setCollected(boolean collected) {
        this.isCollected = collected;
    }
}
