import bagel.*;
import java.util.Properties;

/**
 * Abstract class representing a screen in the game (e.g., home screen, game screen, end screen).
 * Handles common properties like background and access to configuration files.
 */
public abstract class Screen {
    protected final Properties gameProps;
    protected final Properties messageProps;
    protected final ShadowDonkeyKong game;
    private final Image background;

    /**
     * Constructs a Screen with shared game and message properties, and loads the background image.
     *
     * @param game The main game instance, providing access to shared properties and control methods.
     */
    public Screen(ShadowDonkeyKong game) {
        this.gameProps = game.getGameProps();
        this.messageProps = game.getMessageProps();
        this.game = game;
        background = new Image(gameProps.getProperty("backgroundImage"));
    }

    /**
     * Updates the screen logic (e.g., handling input or transitioning screens).
     */
    public abstract void update(Input input);

    /**
     * Renders the visual components of the screen.
     */
    public abstract void draw();

    // Draws the background
    protected void drawBackground() {
        background.drawFromTopLeft(0, 0);
    }

    // Getters for game properties and message properties
    public Properties getGameProps() {
        return gameProps;
    }
    public Properties getMessageProps() {
        return messageProps;
    }
    public ShadowDonkeyKong getGame() {
        return game;
    }
}
