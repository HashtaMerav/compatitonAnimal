package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.util.Objects;

/**
 * Represents a WaterAnimal, which is a type of Animal that lives in water and can dive.
 */
public abstract class WaterAnimal extends Animal {
    /**
     * Exception thrown when an invalid diving depth is encountered.
     */
    public class DeepException extends IllegalArgumentException {
        public DeepException(String message) {
            super(message);
        }
    }

    public static final int MAX_DIVE = -800; // The maximum depth a water animal can dive
    private double diveDept = 0; // The current diving depth of the water animal

    /**
     * Constructs a WaterAnimal with the specified name, gender, weight, speed, medals, and diving depth.
     *
     * @param name the name of the water animal
     * @param gender the gender of the water animal (MALE/FEMALE)
     * @param weight the weight of the water animal
     * @param speed the speed of the water animal
     * @param medals the array of medals won by the water animal
     * @param diveDept the diving depth of the water animal
     * @throws IllegalArgumentException if diveDept is less than MAX_DIVE or greater than 0
     */
    public WaterAnimal(String name, genderAnimal gender, double weight, double speed, Medal medals[], double diveDept) {
        super(new Point(50, 0), name, gender, weight, speed, medals);
        if (diveDept < MAX_DIVE || diveDept > 0) {
            throw new DeepException("Can't dive deeper than -800 or more than 0");
        }
        this.diveDept = diveDept;
    }

    /**
     * Constructs a WaterAnimal with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point the position of the water animal
     * @param name the name of the water animal
     * @param speed the speed of the water animal
     * @param maxEnergy the maximum energy of the water animal
     * @param energyPerMeter the energy consumed per meter by the water animal
     * @param path the path to the animal's image
     * @param pan the competition panel where the animal is displayed
     * @param category the category of the water animal
     */
    public WaterAnimal(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Allows the water animal to dive by reducing its dive depth.
     *
     * @param d the depth to dive
     * @throws IllegalArgumentException if diving deeper than MAX_DIVE (-800)
     */
    public void dive(double d) {
        if (this.diveDept - d < MAX_DIVE) {
            throw new IllegalArgumentException("Can't dive deeper than -800");
        }
        this.diveDept -= d;
    }

    /**
     * Returns a string representation of the WaterAnimal, including its name, gender, weight, speed, medals, and diving depth.
     *
     * @return a string representation of the WaterAnimal
     */
    @Override
    public String toString() {
        return super.toString() + "\nDiving depth: " + diveDept;
    }

    /**
     * Compares this WaterAnimal to another object for equality.
     * Two WaterAnimals are considered equal if they have the same attributes, including diving depth.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof WaterAnimal) {
            WaterAnimal otherWaterAnimal = (WaterAnimal) other;
            return super.equals(other) &&
                    Objects.equals(diveDept, otherWaterAnimal.diveDept);
        }
        return false;
    }

    /**
     * Prints the sound made by the WaterAnimal.
     * This is a placeholder method and should be overridden by subclasses.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <animal-individual-sound>");
    }
}
