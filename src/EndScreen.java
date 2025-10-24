import bagel.*;
import java.util.Properties;

public class EndScreen extends Screen {
    protected final int SCORE;
    protected final boolean WIN;
    private final Font scoreFont;
    protected String status;

    /**
     * Constructor for the EndScreen class.
     * Initializes the score, win/lose status, and font for drawing text.
     *
     * @param game The game instance, passed to the superclass for initialization.
     * @param SCORE The final score for the player.
     * @param WIN Whether the player won or lost the game.
     */
    public EndScreen(ShadowDonkeyKong game, int SCORE, boolean WIN) {
        super(game);
        this.SCORE = SCORE;
        this.WIN = WIN;

        // Initialize the font used for displaying text
        scoreFont = new Font(gameProps.getProperty("font"), Integer.parseInt(gameProps.getProperty("gameEnd.scores.fontSize")));
    }

    /**
     * Handles user input during the end screen.
     * If the SPACE key is pressed, transition to the HomeScreen.
     */
    @Override
    public void update(Input input) {
        game.draw();
        if (input.isDown(Keys.SPACE)) {
            game.setScreen(new HomeScreen(game));
        }
    }

    /**
     * Draws the end screen, displaying the game status, score, and prompt to continue.
     */
    @Override
    public void draw() {
        drawBackground();

        // Set the status message based on win or loss
        if (WIN) {
            status = messageProps.getProperty("gameEnd.won");
        } else {
            status = messageProps.getProperty("gameEnd.lost");
        }
        // Draw the status message (win/loss) at the center of the screen
        scoreFont.drawString(status, (Window.getWidth() - scoreFont.getWidth(status)) / 2, Integer.parseInt(gameProps.getProperty("gameEnd.status.y")));

        // Display the score
        String scoreText = messageProps.getProperty("gameEnd.score") + " " + SCORE;
        scoreFont.drawString(scoreText, (Window.getWidth() - scoreFont.getWidth(scoreText)) / 2, Integer.parseInt(gameProps.getProperty("gameEnd.scores.y")));

        // Draw the prompt to continue (press SPACE)
        String prompt = messageProps.getProperty("gameEnd.continue");
        scoreFont.drawString(prompt, (Window.getWidth() - scoreFont.getWidth(prompt)) / 2, Integer.parseInt(gameProps.getProperty("gameEnd.status.y")) + 50);
    }
}
