import bagel.Image;

public class Platform extends Item {
    private static final Image PLATFORM_IMAGE = new Image("res/platform.png");

    /**
     * Creates a new platform centered at (x, y).
     *
     * @param x     The x-coordinate of the center of the platform.
     * @param y     The y-coordinate of the center of the platform.
     * @param game  Reference to the main game instance.
     */
    public Platform(int x, int y, ShadowDonkeyKong game) {
        super(x, y, PLATFORM_IMAGE, game);
    }
}
