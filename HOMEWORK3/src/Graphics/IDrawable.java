package Graphics;

import java.awt.*;

/**
 * The {@code IDrawable} interface defines the contract for objects
 * that can be rendered on a graphical context. Implementing classes
 * must provide mechanisms to load images and draw them on the screen.
 * <p>
 * Implementing classes should define how images are loaded and how
 * the object is drawn using the {@link Graphics} object.
 * </p>
 */
public interface IDrawable {

    /** The path to the directory where images are stored. */
    public final static String PICTURE_PATH = "…";

    /**
     * Loads an image specified by the given filename.
     * <p>
     * Implementing classes should provide the logic to load the image
     * from the specified path.
     * </p>
     *
     * @param nm The name of the image file to load.
     */
    public void loadImages(String nm);

    /**
     * Draws the object onto the specified {@link Graphics} context.
     * <p>
     * Implementing classes should use the provided {@code Graphics} object
     * to render the object at the desired location on the screen.
     * </p>
     *
     * @param g The {@code Graphics} context used for drawing.
     */
    public void drawObject(Graphics g);
}
