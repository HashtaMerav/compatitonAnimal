package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents an Alligator, which is a type of WaterAnimal and implements the IReptile interface.
 */
public class Alligator extends WaterAnimal implements IReptile {

    /**
     * Exception thrown when the speed of the alligator exceeds the maximum allowed speed.
     */
    public class SpeedExceededException extends IllegalArgumentException {

        /**
         * Constructs a SpeedExceededException with the specified detail message.
         *
         * @param message the detail message
         */
        public SpeedExceededException(String message) {
            super(message);
        }
    }

    private String areaOfLiving = "Water"; // The area of living of the Alligator
    ITerrestrialAnimal terrestrialAnimal;
    private static BufferedImage img1, img2, img3, img4;

    /**
     * Retrieves the first image of the alligator.
     *
     * @return the first image of the alligator
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs an Alligator with the specified name, gender, weight, speed, medals, diving depth, and area of living.
     *
     * @param name          the name of the alligator
     * @param gender        the gender of the alligator (MALE/FEMALE)
     * @param weight        the weight of the alligator
     * @param speed         the speed of the alligator
     * @param medals        the array of medals won by the alligator
     * @param diveDept      the maximum depth the alligator can dive to
     * @param areaOfLiving  the area where the alligator lives
     * @param noLegs        the number of legs of the alligator
     * @throws IllegalArgumentException if speed exceeds MAX_SPEED (5)
     */
    public Alligator(String name, genderAnimal gender, double weight, double speed, Medal medals[], double diveDept, String areaOfLiving, int noLegs) {
        super(name, gender, weight, speed, medals, diveDept);
        terrestrialAnimal = new ConcreteTerrestrialAnimal(name, gender, weight, speed, medals, noLegs);
        if (speed > MAX_SPEED) {
            throw new SpeedExceededException("Can't crawl faster than 5");
        }
        this.areaOfLiving = areaOfLiving;
    }

    /**
     * Constructs an Alligator with the specified parameters for competition.
     *
     * @param point         the initial position of the alligator
     * @param name          the name of the alligator
     * @param speed         the speed of the alligator
     * @param maxEnergy     the maximum energy of the alligator
     * @param energyPerMeter the energy consumed per meter
     * @param path          the image path of the alligator
     * @param pan           the competition panel
     * @param category      the category of the alligator
     * @throws IllegalArgumentException if speed exceeds MAX_SPEED (5)
     */
    public Alligator(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
        if (speed > MAX_SPEED) {
            throw new IllegalArgumentException("Can't crawl faster than 5");
        }
    }

    /**
     * Increases the speed of the alligator by a specified amount.
     *
     * @param speedAdd the speed to add to the current speed of the alligator
     * @throws IllegalArgumentException if the resulting speed exceeds MAX_SPEED (5)
     */
    public void speedUp(int speedAdd) {
        if (this.getSpeed() + (double) speedAdd > MAX_SPEED) {
            throw new SpeedExceededException("Can't crawl faster than 5");
        }
        this.setSpeed(this.getSpeed() + (double) speedAdd);
    }

    /**
     * Returns a string representation of the Alligator, including its name, gender, weight, speed, medals, and area of living.
     *
     * @return a string representation of the Alligator
     */
    @Override
    public String toString() {
        String s = "---Alligator---" + super.toString() + "\nArea of living: " + areaOfLiving;
        return s;
    }

    /**
     * Compares this Alligator to another object for equality.
     * Two Alligators are considered equal if they have the same attributes, including area of living.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Alligator) {
            Alligator otherAlligator = (Alligator) other;
            bool = super.equals(other) && Objects.equals(this.areaOfLiving, otherAlligator.areaOfLiving);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Alligator.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Roar>");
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
