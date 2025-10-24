import bagel.*;

public class Ladder extends Item {
    private static final Image LADDER_IMAGE = new Image("res/ladder.png");

    /**
     * Constructs a new Ladder object at the specified coordinates.
     *
     * @param x The center x-coordinate of the ladder.
     * @param y The center y-coordinate of the ladder.
     * @param game The main game instance.
     */
    public Ladder(int x, int y, ShadowDonkeyKong game) {
        super(x, y, LADDER_IMAGE, game);
    }
}
