package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents an Eagle, which is a type of AirAnimal.
 */
public class Eagle extends AirAnimal {
    private double altitudeOfFlight = 0; // The altitude of flight of the eagle
    public static final int MAX_ALTITUDE = 1000; // The maximum altitude the eagle can fly
    private static BufferedImage img1;

    /**
     * Retrieves the image for the eagle.
     *
     * @return the BufferedImage representing the eagle's image
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs an Eagle with the specified name, gender, weight, speed, medals, wingspan, and altitude of flight.
     *
     * @param name the name of the eagle
     * @param gender the gender of the eagle (MALE/FEMALE)
     * @param weight the weight of the eagle
     * @param speed the speed of the eagle
     * @param medals the array of medals won by the eagle
     * @param wingspan the wingspan of the eagle
     * @param altitudeOfFlight the altitude of flight of the eagle
     * @throws IllegalArgumentException if the altitude of flight is higher than 1000 or lower than 0
     */
    public Eagle(String name, genderAnimal gender, double weight, double speed, Medal medals[], double wingspan, double altitudeOfFlight) {
        super(name, gender, weight, speed, medals, wingspan);
        if (altitudeOfFlight > MAX_ALTITUDE) {
            throw new IllegalArgumentException("The flight altitude cannot be higher than 1000");
        }
        if (altitudeOfFlight < 0) {
            throw new IllegalArgumentException("The flight altitude cannot be lower than 0");
        }

        this.altitudeOfFlight = altitudeOfFlight;
    }

    /**
     * Constructs an Eagle with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point         the position of the eagle
     * @param name          the name of the eagle
     * @param speed         the speed of the eagle
     * @param maxEnergy     the maximum energy of the eagle
     * @param energyPerMeter the energy consumed per meter by the eagle
     * @param path          the path to the eagle's image
     * @param pan           the competition panel where the eagle is displayed
     * @param category      the category of the eagle
     */
    public Eagle(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Eagle, including its name, gender, weight, speed, medals, wingspan, and altitude of flight.
     *
     * @return a string representation of the Eagle
     */
    @Override
    public String toString() {
        String s = "---Eagle---" + super.toString() + "\nAltitude of flight: " + altitudeOfFlight;
        return s;
    }

    /**
     * Compares this Eagle to another object for equality.
     * Two Eagles are considered equal if they have the same attributes, including altitude of flight.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Eagle) {
            Eagle otherEagle = (Eagle) other;
            bool = super.equals(other) &&
                    Objects.equals(altitudeOfFlight, otherEagle.altitudeOfFlight);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Eagle.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Clack-wack-chack>");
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
