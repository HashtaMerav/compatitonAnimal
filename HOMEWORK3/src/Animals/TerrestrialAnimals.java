package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.util.Objects;

/**
 * Represents a Terrestrial Animal, which is a type of Animal that lives on land.
 */
public abstract class TerrestrialAnimals extends Animal implements ITerrestrialAnimal {
    private int noLegs = 4; // The number of legs the terrestrial animal has

    /**
     * Constructs a TerrestrialAnimal with the specified name, gender, weight, speed, medals, and number of legs.
     *
     * @param name the name of the terrestrial animal
     * @param gender the gender of the terrestrial animal (MALE/FEMALE)
     * @param weight the weight of the terrestrial animal
     * @param speed the speed of the terrestrial animal
     * @param medals the array of medals won by the terrestrial animal
     * @param noLegs the number of legs of the terrestrial animal
     */
    public TerrestrialAnimals(String name, genderAnimal gender, double weight, double speed, Medal medals[], int noLegs) {
        super(new Point(0, 20), name, gender, weight, speed, medals);
        this.noLegs = noLegs;
    }

    /**
     * Constructs a TerrestrialAnimal with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point the position of the terrestrial animal
     * @param name the name of the terrestrial animal
     * @param speed the speed of the terrestrial animal
     * @param maxEnergy the maximum energy of the terrestrial animal
     * @param energyPerMeter the energy consumed per meter by the terrestrial animal
     * @param path the path to the animal's image
     * @param pan the competition panel where the animal is displayed
     * @param category the category of the animal
     */
    public TerrestrialAnimals(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the TerrestrialAnimal, including its name, gender, weight, speed, medals, and number of legs.
     *
     * @return a string representation of the TerrestrialAnimal
     */
    @Override
    public String toString() {
        return super.toString() + "\nNumber of legs: " + noLegs;
    }

    /**
     * Compares this TerrestrialAnimal to another object for equality.
     * Two TerrestrialAnimals are considered equal if they have the same attributes, including number of legs.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof TerrestrialAnimals) {
            TerrestrialAnimals otherTerrestrialAnimals = (TerrestrialAnimals) other;
            return super.equals(other) &&
                    Objects.equals(noLegs, otherTerrestrialAnimals.noLegs);
        }
        return false;
    }

    /**
     * Prints the sound made by the TerrestrialAnimal.
     * This is a placeholder method and should be overridden by subclasses.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <animal-individual-sound>");
    }
}
