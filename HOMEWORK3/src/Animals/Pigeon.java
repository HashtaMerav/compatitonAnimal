package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Pigeon, which is a type of AirAnimal.
 */
public class Pigeon extends AirAnimal {
    private String family = "family"; // The family to which the pigeon belongs
    private static BufferedImage img1;

    /**
     * Retrieves the image for the pigeon.
     *
     * @return the BufferedImage representing the pigeon's image
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Pigeon with the specified name, gender, weight, speed, medals, wingspan, and family.
     *
     * @param name     the name of the pigeon
     * @param gender   the gender of the pigeon (MALE/FEMALE)
     * @param weight   the weight of the pigeon
     * @param speed    the speed of the pigeon
     * @param medals   the array of medals won by the pigeon
     * @param wingspan the wingspan of the pigeon
     * @param family   the family to which the pigeon belongs
     */
    public Pigeon(String name, genderAnimal gender, double weight, double speed, Medal medals[], double wingspan, String family) {
        super(name, gender, weight, speed, medals, wingspan);
        this.family = family;
    }

    /**
     * Constructs a Pigeon with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point         the position of the pigeon
     * @param name          the name of the pigeon
     * @param speed         the speed of the pigeon
     * @param maxEnergy     the maximum energy of the pigeon
     * @param energyPerMeter the energy consumed per meter by the pigeon
     * @param path          the path to the pigeon's image
     * @param pan           the competition panel where the pigeon is displayed
     * @param category      the category of the pigeon
     */
    public Pigeon(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Pigeon, including its name, gender, weight, speed, medals, wingspan, and family.
     *
     * @return a string representation of the Pigeon
     */
    @Override
    public String toString() {
        String s = "---Pigeon---" + super.toString() + "\nFamily: " + family;
        return s;
    }

    /**
     * Compares this Pigeon to another object for equality.
     * Two Pigeons are considered equal if they have the same attributes, including family.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Pigeon) {
            Pigeon otherPigeon = (Pigeon) other;
            bool = super.equals(other) && Objects.equals(family, otherPigeon.family);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Pigeon.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Arr-rar-rar-rar-raah>");
    }

    @Override
    public String getAnimaleName() {
        return super.getAnimaleName();
    }

    @Override
    public void drawObject(Graphics g) {
        super.drawObject(g);
    }
}
