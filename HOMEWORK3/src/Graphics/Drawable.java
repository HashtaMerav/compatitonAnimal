package Graphics;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * The Drawable class implements the IDrawable interface and provides methods to load and draw images.
 */
public class Drawable implements IDrawable {
    private BufferedImage image;

    /**
     * Loads an image from the specified file name.
     * @param nm the name of the image file to load
     */
    @Override
    public void loadImages(String nm) {
        try {
            image = ImageIO.read(new File(PICTURE_PATH + nm));
        } catch (IOException e) {
            System.out.println("Cannot load image: " + nm);
            e.printStackTrace();
        }
    }

    /**
     * Draws the loaded image onto the given Graphics context.
     * @param g the Graphics context to draw on
     */
    @Override
    public void drawObject(Graphics g) {
        if (image != null) {
            g.drawImage(image, 0, 0, null);
        }
    }
}
