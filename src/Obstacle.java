import bagel.*;
import bagel.util.Point;

public abstract class Obstacle extends Item {
    private double velocityY;

    /**
     * Creates a new Obstacle at the specified (x, y) position with the given image and game reference.
     *
     * @param x      The x-coordinate of the obstacle's center position.
     * @param y      The y-coordinate of the obstacle's center position.
     * @param image  The image used to represent the obstacle.
     * @param game   The game instance the obstacle belongs to.
     */
    public Obstacle(int x, int y, Image image, ShadowDonkeyKong game) {
        super(x, y, image, game);
    }

    /**
     * Applies gravity to the obstacle if it's not on a platform.
     * Increases vertical velocity up to a terminal velocity and updates its vertical position.
     * Resets vertical velocity to 0 if the obstacle is on a platform and snaps it to the platform.
     */
    public void applyGravity(GameScreen screen) {
        if (Collision.isOnPlatform(this, screen.getPlatforms()) == null) {
            velocityY = Math.min(velocityY + Physics.GRAVITY, Physics.TERMINAL_VELOCITY);
            Point pos = this.getBounds().topLeft();
            this.getBounds().moveTo(new Point(pos.x, pos.y + velocityY));
        } else {
            Platform newPlatform = Collision.isOnPlatform(this, screen.getPlatforms());
            snapToPlatform(newPlatform);
            velocityY = 0;
        }
    }

    /**
     * Aligns Object to the top of a platform after falling.
     */
    public void snapToPlatform(Platform platform) {
        double newY = platform.getTop() - this.getHeight();
        Point newPosition = new Point(this.getBounds().topLeft().x, newY);
        this.getBounds().moveTo(newPosition);
    }
}
