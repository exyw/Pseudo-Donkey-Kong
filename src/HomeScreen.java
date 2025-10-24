import bagel.*;

public class HomeScreen extends Screen {
    private final Font titleFont;
    private final Font promptFont;

    /**
     * Constructor for the HomeScreen class.
     * Initializes the fonts for the title and prompt text based on game properties.
     *
     * @param game The game instance, passed to the superclass for initialization.
     */
    public HomeScreen(ShadowDonkeyKong game) {
        super(game);

        // initialise the title and prompt fonts
        titleFont = new Font(gameProps.getProperty("font"), Integer.parseInt(gameProps.getProperty("home.title.fontSize")));
        promptFont = new Font(gameProps.getProperty("font"), Integer.parseInt(gameProps.getProperty("home.prompt.fontSize")));
    }

    /**
     * Updates the home screen, handling input from the user.
     * If the 'Enter' key is pressed, transitions to the GameScreen.
     */
    @Override
    public void update(Input input) {
        game.draw();
        if (input.wasPressed(Keys.ENTER)) {
            // switch to GameScreen when 'Enter' key is pressed
            game.setScreen(new GameScreen(game));
        }
    }


    /**
     * Draws the home screen elements, including the title and prompt text.
     */
    @Override
    public void draw() {
        drawBackground();
        String title = gameProps.getProperty("home.title");
        titleFont.drawString(title, (Window.getWidth() - titleFont.getWidth(title)) / 2, Integer.parseInt(gameProps.getProperty("home.title.y")));
        String prompt = gameProps.getProperty("home.prompt");
        promptFont.drawString(prompt, (Window.getWidth() - promptFont.getWidth(prompt)) / 2, Integer.parseInt(gameProps.getProperty("home.prompt.y")));
    }
}
