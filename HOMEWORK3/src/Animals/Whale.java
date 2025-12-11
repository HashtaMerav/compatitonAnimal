package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Whale, which is a type of WaterAnimal.
 */
public class Whale extends WaterAnimal {
    private String foodType = "fish"; // The type of food the whale eats
    private static BufferedImage img1;

    /**
     * Returns the image of the whale.
     *
     * @return the image of the whale
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Whale with the specified name, gender, weight, speed, medals, dive depth, and food type.
     *
     * @param name the name of the whale
     * @param gender the gender of the whale (MALE/FEMALE)
     * @param weight the weight of the whale
     * @param speed the speed of the whale
     * @param medals the array of medals won by the whale
     * @param diveDept the diving depth of the whale
     * @param foodType the type of food the whale eats
     */
    public Whale(String name, genderAnimal gender, double weight, double speed, Medal medals[], double diveDept, String foodType) {
        super(name, gender, weight, speed, medals, diveDept);
        this.foodType = foodType;
    }

    /**
     * Constructs a Whale with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point the position of the whale
     * @param name the name of the whale
     * @param speed the speed of the whale
     * @param maxEnergy the maximum energy of the whale
     * @param energyPerMeter the energy consumed per meter by the whale
     * @param path the path to the whale's image
     * @param pan the competition panel where the whale is displayed
     * @param category the category of the whale
     */
    public Whale(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Whale, including its name, gender, weight, speed, medals, dive depth, and food type.
     *
     * @return a string representation of the Whale
     */
    @Override
    public String toString() {
        return "---Whale---" + super.toString() + "\nFood type: " + foodType;
    }

    /**
     * Compares this Whale to another object for equality.
     * Two Whales are considered equal if they have the same attributes, including food type.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof Whale) {
            Whale otherWhale = (Whale) other;
            return super.equals(other) &&
                    Objects.equals(foodType, otherWhale.foodType);
        }
        return false;
    }

    /**
     * Prints the sound made by the Whale.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Splash>");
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
