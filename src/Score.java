import bagel.Font;

/**
 * Manages the score and time tracking for the game.
 */
public class Score {
    private int score;
    private final Font font;
    private final int x;
    private final int y;
    private final int MAXFRAMES;
    private int frameCount;

    /**
     * Creates a Score object to display and track score and time.
     *
     * @param font       Font used to draw the score and time.
     * @param x          X-coordinate to display the score.
     * @param y          Y-coordinate to display the score.
     * @param maxFrames  Maximum number of frames for the timer (e.g., 3600 for 60 seconds at 60 FPS).
     */
    public Score(Font font, int x, int y, int maxFrames) {
        this.font = font;
        this.x = x;
        this.y = y;
        this.score = 0;
        this.MAXFRAMES = maxFrames;
        frameCount = 0;
    }

    public void addPoints(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public int getTimeRemaining() {
        return (MAXFRAMES - frameCount) / 60;
    }

    public void draw() {
        font.drawString("Score " + score, x, y);
        font.drawString("Time " + (MAXFRAMES - frameCount) / 60, x, y + 30);
    }

    /**
     * Increments the frame counter and checks if time is still left.
     * returns true if time remains, false otherwise.
     */
    public boolean timeLeft() {
        frameCount++;
        return frameCount < MAXFRAMES;
    }
}
