package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Dolphin, which is a type of WaterAnimal.
 */
public class Dolphin extends WaterAnimal {
    /**
     * Enum representing the types of water dolphins can live in.
     */
    public enum Wtypes { Sea, Sweet }

    private Wtypes waterType = Wtypes.Sea; // The type of water the dolphin lives in
    private static BufferedImage img1;

    /**
     * Retrieves the image for the dolphin.
     *
     * @return the BufferedImage representing the dolphin's image
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Dolphin with the specified name, gender, weight, speed, medals, diving depth, and water type.
     *
     * @param name the name of the dolphin
     * @param gender the gender of the dolphin (MALE/FEMALE)
     * @param weight the weight of the dolphin
     * @param speed the speed of the dolphin
     * @param medals the array of medals won by the dolphin
     * @param diveDept the diving depth of the dolphin
     * @param waterType the type of water the dolphin lives in (Sea/Sweet)
     */
    public Dolphin(String name, genderAnimal gender, double weight, double speed, Medal medals[], double diveDept, Wtypes waterType) {
        super(name, gender, weight, speed, medals, diveDept);
        this.waterType = waterType;
    }

    /**
     * Constructs a Dolphin with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point         the position of the dolphin
     * @param name          the name of the dolphin
     * @param speed         the speed of the dolphin
     * @param maxEnergy     the maximum energy of the dolphin
     * @param energyPerMeter the energy consumed per meter by the dolphin
     * @param path          the path to the dolphin's image
     * @param pan           the competition panel where the dolphin is displayed
     * @param category      the category of the dolphin
     */
    public Dolphin(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Dolphin, including its name, gender, weight, speed, medals, diving depth, and water type.
     *
     * @return a string representation of the Dolphin
     */
    @Override
    public String toString() {
        String s = "---Dolphin---" + super.toString() + "\nWater type: " + waterType;
        return s;
    }

    /**
     * Compares this Dolphin to another object for equality.
     * Two Dolphins are considered equal if they have the same attributes, including water type.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Dolphin) {
            Dolphin otherDolphin = (Dolphin) other;
            bool = super.equals(other) &&
                    Objects.equals(waterType, otherDolphin.waterType);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Dolphin.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Click-click>");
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
