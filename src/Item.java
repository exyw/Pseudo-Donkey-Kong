import bagel.*;
import bagel.util.*;

public abstract class Item {
    protected Rectangle bounds;
    protected Image image;
    protected ShadowDonkeyKong game;

    /**
     * Constructor for the Item class.
     * Initializes the bounds, image, and game instance for the item.
     *
     * @param x The center x-coordinate of the item.
     * @param y The center y-coordinate of the item.
     * @param image The image representing the item.
     * @param game The game instance, passed to this class for game-related functionality.
     */
    public Item(int x, int y, Image image, ShadowDonkeyKong game) {
        bounds = new Rectangle(x - image.getWidth() / 2, y - image.getHeight() / 2, image.getWidth(), image.getHeight());
        this.image = image;
        this.game = game;
    }

    // getter methods
    public Rectangle getBounds() { return bounds; }
    public double getBottom() {
        return bounds.bottom();
    }
    public double getTop() {return bounds.top();}
    public double getCentreX() {return bounds.centre().x;}
    public double getWidth() {
        return image.getWidth();
    }
    public double getHeight() {
        return image.getHeight();
    }
    public void draw() {
        image.draw(bounds.centre().x, bounds.centre().y);
    }
}
