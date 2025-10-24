import bagel.*;

public class DonkeyKong extends Obstacle {
    private static final Image DONKEY_KONG = new Image("res/donkey_kong.png");
    protected boolean defeated;

    /**
     * Constructor for DonkeyKong class.
     * Initializes Donkey Kong's position and sets the 'defeated' flag to false.
     *
     * @param x The center x-coordinate of Donkey Kong.
     * @param y The center y-coordinate of Donkey Kong.
     * @param game The game instance, passed to the superclass for initialization.
     */
    public DonkeyKong(int x, int y, ShadowDonkeyKong game) {
        super(x, y, DONKEY_KONG, game);
        this.defeated = false;
    }

    /**
     * Marks Donkey Kong as defeated.
     */
    public void isDefeated() {
        this.defeated = true;
    }
}
