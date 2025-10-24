import bagel.*;

/**
 * The Barrel class represents a barrel in the game, and initially falls if not situated on a platform.
 * It extends the Obstacle class and includes logic for tracking
 * the state of the barrel, such as whether it's destroyed or being jumped over.
 */
public class Barrel extends Obstacle {
    protected boolean destroyed;
    private static final Image BARREL_IMAGE = new Image("res/barrel.png");
    protected boolean beingJumped = false;

    /**
     * Constructs a Barrel at the specified center x and y position.
     * The barrel is initially not destroyed.
     *
     * @param x The x-coordinate of the center of the barrel.
     * @param y The y-coordinate of the center of the barrel.
     * @param game The game instance for managing the game state.
     */
    public Barrel(int x, int y, ShadowDonkeyKong game) {
        super(x, y, BARREL_IMAGE, game);
        destroyed = false;
    }

    /**
     * sets the 'beingJumped' state of the barrel.
     * flag used so that mario can only score once when jumping over a barrel.
     */
    public void setJumping(boolean b) {
        beingJumped = b;
    }
}

