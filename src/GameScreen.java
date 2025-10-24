import bagel.*;
import java.util.List;
import java.util.ArrayList;

/**
 * GameScreen represents the main game logic and visuals during gameplay.
 */
public class GameScreen extends Screen {
    private List<Barrel> barrels;
    private List<Platform> platforms;
    private List<Ladder> ladders;
    private Hammer hammer;
    private Mario mario;
    private DonkeyKong donkeyKong;
    private Score score;

    /**
     * Constructor initializes the game screen by loading game elements and characters
     */
    public GameScreen(ShadowDonkeyKong game) {
        super(game);
        loadItems();
        loadCharacters();

        // Set up the score display using gameProps
        int scoreX = Integer.parseInt(gameProps.getProperty("gamePlay.score.x"));
        int scoreY = Integer.parseInt(gameProps.getProperty("gamePlay.score.y"));
        Font scoreFont = new Font("res/FSO8BITR.TTF", Integer.parseInt(gameProps.getProperty("gamePlay.score.fontSize")));
        score = new Score(scoreFont, scoreX, scoreY, Integer.parseInt(gameProps.getProperty("gamePlay.maxFrames")));
    }

    /**
     * Loads characters from gameProps and sets their initial positions
     */
    public void loadCharacters() {
        donkeyKong = new DonkeyKong(Integer.parseInt(gameProps.getProperty("donkey.start.x")), Integer.parseInt(gameProps.getProperty("donkey.start.y")), game);
        mario = new Mario(Integer.parseInt(gameProps.getProperty("mario.start.x")), Integer.parseInt(gameProps.getProperty("mario.start.y")), this);
    }

    /**
     * Loads platforms, barrels, ladders, and hammer from gameProps and adds them to the game
     */
    public void loadItems() {
        // Load platforms
        platforms = new ArrayList<>();
        String[] platformCoords = gameProps.getProperty("platforms").split(";");
        for (String coord : platformCoords) {
            String[] xy = coord.split(",");
            int x = Integer.parseInt(xy[0]);
            int y = Integer.parseInt(xy[1]);
            platforms.add(new Platform(x, y, game));
        }

        // Load barrels
        barrels = new ArrayList<>();
        int barrelCount = Integer.parseInt(gameProps.getProperty("barrel.count"));
        for (int i = 1; i <= barrelCount; i++) {
            String[] xy = gameProps.getProperty("barrel." + i).split(",");
            int x = Integer.parseInt(xy[0]);
            int y = Integer.parseInt(xy[1]);
            y = snapToPlatformTop(new Barrel(x, y, game));
            barrels.add(new Barrel(x, y, game));

        }
        // Load ladders
        ladders = new ArrayList<>();
        int ladderCount = Integer.parseInt(gameProps.getProperty("ladder.count"));
        for (int i = 1; i <= ladderCount; i++) {
            String[] xy = gameProps.getProperty("ladder." + i).split(",");
            int x = Integer.parseInt(xy[0]);
            int y = Integer.parseInt(xy[1]);
            y = snapToPlatformTop(new Ladder(x, y, game));
            ladders.add(new Ladder(x, y, game));
        }

        // Load hammer (assuming just one hammer)
        int hammerX = Integer.parseInt(gameProps.getProperty("hammer.start.x"));
        int hammerY = Integer.parseInt(gameProps.getProperty("hammer.start.y"));
        hammerY = snapToPlatformTop(new Hammer(hammerX, hammerY, game));
        hammer = new Hammer(hammerX, hammerY, game);
    }

    /**
     * Snaps the item to the top of a platform if it intersects with one.
     * Ensures proper alignment of characters and items
     */
    private int snapToPlatformTop(Item item) {
        for (Item platform: platforms) {
            if (item.getBounds().intersects(platform.getBounds())) {
                double distance = item.getBottom() - platform.getTop();
                return (int)(item.getBounds().centre().y - distance);
            }
        }
        // not intersecting a platform, keep original y
        return (int)(item.getBounds().centre().y);
    }

    // Accessor methods
    public List<Ladder> getLadders() {
        return ladders;
    }
    public List<Platform> getPlatforms() {
        return platforms;
    }

    /**
     * Handles player input to control Mario's movement
     */
    private void handleInput(Input input) {
        if (input.isDown(Keys.LEFT) && mario.validMove(Mario.Direction.LEFT)) {
            mario.moveLeft();
        }
        if (input.isDown(Keys.RIGHT) && mario.validMove(Mario.Direction.RIGHT)) {
            mario.moveRight();
        }
        if (input.isDown(Keys.UP) && mario.validMove(Mario.Direction.UP)) {
            mario.climbUp();
        }
        if (input.isDown(Keys.DOWN) && mario.validMove(Mario.Direction.DOWN)) {
            mario.climbDown();
        }
        if (input.isDown(Keys.SPACE) && mario.validMove(Mario.Direction.JUMP)) {
            mario.jump();
        }
    }

    /**
     * Called every frame to update the state of the game
     */
    @Override
    public void update(Input input) {
        game.draw();

        // gravity application
        mario.applyGravity();
        donkeyKong.applyGravity(this);
        for (Barrel barrel: barrels) {
            barrel.applyGravity(this);
        }

        handleInput(input);

        // collision detection
        if (mario.isJumping) {
            Collision.checkBarrelJump(mario, barrels, score);
        } else {
            for (Barrel barrel: barrels) {
                barrel.setJumping(false);
            }
        }
        Collision.checkHammerCollision(mario, hammer);
        Collision.checkBarrelCollision(mario, barrels, score, game);
        Collision.checkDonkeyKongCollision(mario, donkeyKong, score, game);

        // draw characters
        mario.draw();
        donkeyKong.draw();

        // if time runs out, switch to end screen
        if (!score.timeLeft()) {
            game.setScreen(new EndScreen(game, score.getScore(), false));
        }
    }

    /**
     * Draws the game background and all visual elements
     */
    @Override
    public void draw() {
        // draw background
        drawBackground();
        // draw score and timer in top left corner
        score.draw();
        // draw all items onto screen
        for (Platform platform : platforms) {
            platform.draw();
        }
        for (Ladder ladder : ladders) {
            ladder.draw();
        }
        for (Barrel barrel : barrels) {
            barrel.draw();
        }
        if (!hammer.isCollected()) {
            hammer.draw();
        }

    }
}
