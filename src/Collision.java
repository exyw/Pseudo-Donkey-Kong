import bagel.util.Rectangle;
import java.util.List;

public class Collision {
    private static final double VERTICAL_ALIGNMENT_TOLERANCE = 4.0;

    /**
     * Checks if a character is currently on a ladder.
     * A character is considered to be on a ladder if its centre x position is within the
     * ladder's horizontal bounds, and if mario is vertically aligned with the ladder.
     */
    protected static boolean isOnLadder(Item character, List<Ladder> ladders) {
        for (Ladder ladder : ladders) {
            // Check if Mario is vertically aligned
            double marioBottomY = character.getBottom();
            double ladderTop = ladder.getTop();
            double ladderBottom = ladder.getBottom();

            boolean verticallyAligned = marioBottomY >= ladderTop - 2 && marioBottomY <= ladderBottom;

            // Check if Mario's horizontal center is within the ladder's horizontal bounds
            double marioCenterX = character.getBounds().centre().x;
            double ladderLeft = ladder.getBounds().left();
            double ladderRight = ladder.getBounds().right();

            boolean horizontallyAligned = marioCenterX >= ladderLeft && marioCenterX <= ladderRight;

            if (verticallyAligned && horizontallyAligned) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if an item is currently located on top of a platform.
     * The item is considered to be on the platform if it horizontally overlaps
     * with the platform and the item is vertically aligned just above the platform.
     */
    protected static Platform isOnPlatform(Item item, List<Platform> platforms) {
        Rectangle charBounds = item.getBounds();
        double charBottom = charBounds.bottom();

        for (Platform platform : platforms) {
            Rectangle platBounds = platform.getBounds();
            double platTop = platBounds.top();

            // check horizontal overlap
            boolean horizontallyAligned =
                    charBounds.right() > platBounds.left() &&
                            charBounds.left() < platBounds.right();

            // check vertical alignment: bottom of item is (approximately) at top of platform
            boolean verticallyAligned = Math.abs(charBottom - platTop) < VERTICAL_ALIGNMENT_TOLERANCE;

            if (horizontallyAligned && verticallyAligned) {
                return platform;
            }
        }
        return null;
    }

    /**
     * Checks for collisions between Mario and the barrels.
     * If Mario collides with a barrel and has the hammer, the barrel is removed
     * and the player earns points. If Mario doesn't have the hammer, the game ends.
     */
    protected static void checkBarrelCollision(Mario mario, List<Barrel> barrels, Score score, ShadowDonkeyKong game) {
        barrels.removeIf(barrel -> {
            if (mario.getBounds().intersects(barrel.getBounds())) {
                if (mario.hasHammer()) {
                    score.addPoints(100);
                    // remove barrel
                    return true;
                } else {
                    game.setScreen(new EndScreen(game, score.getScore(), false));
                }
            }
            // else keep barrel
            return false;
        });
    }

    /**
     * Checks if Mario is jumping over any barrels.
     * If Mario's vertical position is close enough to the barrel and they are aligned horizontally,
     * the barrel is marked as "jumped" and Mario earns points.
     */
    protected static void checkBarrelJump(Mario mario, List<Barrel> barrels, Score score) {
        for (Barrel barrel : barrels) {
            if (!barrel.beingJumped && (Math.abs(barrel.getTop() - mario.getBottom()) <= barrel.getHeight())) {
                // Check if Mario is above the barrel and aligned horizontally
                if (Math.abs(mario.getCentreX() - barrel.getCentreX()) <= barrel.getWidth()) {
                    barrel.setJumping(true);
                    score.addPoints(30);
                }
            }
        }
    }

    /**
     * Checks for collisions between Mario and Donkey Kong.
     * If Mario collides with Donkey Kong and has the hammer, Donkey Kong is defeated
     * and the game ends with a victory. If Mario doesn't have the hammer, the game ends with a loss.
     */
    protected static void checkDonkeyKongCollision(Mario mario, DonkeyKong donkeyKong, Score score, ShadowDonkeyKong game) {
        if (mario.getBounds().intersects(donkeyKong.getBounds())) {
            if (mario.hasHammer()) {
                // Mario defeats Donkey Kong with the hammer
                donkeyKong.isDefeated();
                score.addPoints(3 * score.getTimeRemaining());
                game.setScreen(new EndScreen(game, score.getScore(), true));
            } else {
                // Mario loses if he touches Donkey Kong without a hammer
                game.setScreen(new EndScreen(game, score.getScore(), false));
            }
        }
    }

    /**
     * Checks for collisions between Mario and the hammer.
     * If Mario collides with the hammer, he picks it up and gains the ability to defeat barrels and Donkey Kong.
     */
    protected static void checkHammerCollision(Mario mario, Hammer hammer) {
        if (mario.getBounds().intersects(hammer.getBounds())) {
            // Mario picks up the hammer and gains the hammer power-up
            mario.setHasHammer(true);
            hammer.setCollected(true);
        }
    }
}
