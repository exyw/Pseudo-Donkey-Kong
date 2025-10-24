import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;

/**
 * Represents the playable Mario character with movement, jumping, and climbing capabilities.
 */
public class Mario extends Item {
    protected GameScreen gameScreen;
    private static final Image MARIO_LEFT = new Image("res/mario_left.png");
    private static final Image MARIO_RIGHT = new Image("res/mario_right.png");
    private static final Image MARIO_HAMMER_LEFT = new Image("res/mario_hammer_left.png");
    private static final Image MARIO_HAMMER_RIGHT = new Image("res/mario_hammer_right.png");

    protected static final double MOVE_SPEED = 3.0;
    private static final double CLIMB_SPEED = 2.0;
    protected boolean isJumping;
    protected double velocityY = 0;
    protected final double JUMP_SPEED = -5;
    protected final int TERMINAL_VELOCITY = 10;
    private  boolean hasHammer;
    private Direction facingDirection;

    protected Barrel barrelMarioIsJumping;

    protected enum Direction {
        LEFT, RIGHT, UP, DOWN, JUMP
    }

    public Mario(int x, int y, GameScreen gameScreen) {
        super(x, y, MARIO_LEFT, gameScreen.getGame());
        isJumping = false;
        hasHammer = false;
        facingDirection = Direction.LEFT; // default starting direction
        this.gameScreen = gameScreen;
    }

    /**
     * Applies gravity if Mario is not on a platform or ladder or is jumping.
     */
    public void applyGravity( ) {
        // Only apply gravity if not on a platform or ladder or jumping
        if (((Collision.isOnPlatform(this, gameScreen.getPlatforms()) == null) &&
                !Collision.isOnLadder(this, gameScreen.getLadders())) || isJumping) {
            // Apply gravity with terminal velocity
            velocityY = Math.min(velocityY + Physics.GRAVITY, TERMINAL_VELOCITY);

            // Move Mario vertically by velocity
            Point newPosition = new Point(bounds.topLeft().x, bounds.topLeft().y + velocityY);
            bounds.moveTo(newPosition);

            // Check if Mario is landing on a platform
            Platform standingOn = Collision.isOnPlatform(this, gameScreen.getPlatforms());
            if (standingOn != null && velocityY > 0) {  // If Mario is falling and hits a platform
                snapToPlatform(standingOn);  // Snap Mario to the platform
                velocityY = 0;  // Stop downward velocity after landing
                isJumping = false;  // Mario is no longer jumping
                if (barrelMarioIsJumping != null) {
                    barrelMarioIsJumping.setJumping(false);
                    barrelMarioIsJumping = null;
                }
            }
        } else {
            velocityY = 0;  // If on a platform or ladder, stop gravity
        }
    }

    /**
     * Updates Mario's image and bounding box to match the current image while preserving the center.
     */
    private void setImage(Image newImage) {
        // Get current center
        Point center = new Point(bounds.topLeft().x + (bounds.topRight().x - bounds.topLeft().x) / 2,
                bounds.topLeft().y + (bounds.bottom() - bounds.top()) / 2);

        // Update image
        this.image = newImage;

        // Update bounds to match new image dimensions, keeping the center
        double newWidth = image.getWidth();
        double newHeight = image.getHeight();
        bounds = new Rectangle(center.x - newWidth / 2, center.y - newHeight / 2, newWidth, newHeight);
    }

    public void moveLeft() {
        facingDirection = Direction.LEFT;
        setImage(hasHammer ? MARIO_HAMMER_LEFT : MARIO_LEFT);
        Point newPosition = new Point(this.getBounds().topLeft().x - MOVE_SPEED, this.getBounds().topLeft().y);
        this.getBounds().moveTo(newPosition);
    }

    public void moveRight() {
        facingDirection = Direction.RIGHT;
        setImage(hasHammer ? MARIO_HAMMER_RIGHT : MARIO_RIGHT);
        Point newPosition = new Point(this.getBounds().topLeft().x + MOVE_SPEED, this.getBounds().topLeft().y);
        this.getBounds().moveTo(newPosition);
    }

    public void climbUp() {
        Point newPosition = new Point(this.getBounds().topLeft().x, this.getBounds().topLeft().y - CLIMB_SPEED);
        this.getBounds().moveTo(newPosition);
    }

    public void climbDown() {
        Point newPosition = new Point(this.getBounds().topLeft().x, this.getBounds().topLeft().y + CLIMB_SPEED);
        this.getBounds().moveTo(newPosition);
    }

    public void jump() {
        isJumping = true;
        velocityY = JUMP_SPEED;
    }

    public boolean hasHammer() {
        return this.hasHammer;
    }

    public void setHasHammer(boolean hasHammer) {
        this.hasHammer = hasHammer;
        if (facingDirection == Direction.LEFT) {
            setImage(MARIO_HAMMER_LEFT);
        } else {
            setImage(MARIO_HAMMER_RIGHT);
        }
    }

    /**
     * Aligns Mario to the top of a platform after landing.
     */
    public void snapToPlatform(Platform platform) {
        double newY = platform.getTop() - this.getHeight();
        Point newPosition = new Point(this.getBounds().topLeft().x, newY);
        this.getBounds().moveTo(newPosition);
        if (barrelMarioIsJumping != null) {
            barrelMarioIsJumping.setJumping(false);
        }
    }

    public double getMoveSpeed() {
        return MOVE_SPEED;
    }

    /**
     * Determines whether Mario can move in a specific direction.
     */
    protected boolean validMove(Direction direction) {
        switch (direction) {
            case LEFT:
                // consider wall boundaries
                return bounds.left() - this.getMoveSpeed() >= 0;
            case RIGHT:
                // consider wall boundaries
                return bounds.right() + this.getMoveSpeed() <=
                        Integer.parseInt(gameScreen.getGameProps().getProperty("window.width"));
            case UP:
                return Collision.isOnLadder(this, gameScreen.getLadders());
            case DOWN:
                // if mario is on ladder or standing on top of ladder
                return Collision.isOnLadder(this, gameScreen.getLadders());
            case JUMP:
                return (Collision.isOnPlatform(this, gameScreen.getPlatforms()) != null);
            default:
                return false;
        }
    }
}