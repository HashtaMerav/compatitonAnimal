package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.util.Objects;

/**
 * Represents an Air Animal which is a type of Animal with wingspan.
 */
public abstract class AirAnimal extends Animal {
    private double wingspan = 0;

    /**
     * Constructs an AirAnimal with specified parameters.
     *
     * @param name      the name of the animal
     * @param gender    the gender of the animal
     * @param weight    the weight of the animal
     * @param speed     the speed of the animal
     * @param medals    the medals the animal has won
     * @param wingspan  the wingspan of the animal
     */
    public AirAnimal(String name, genderAnimal gender, double weight, double speed, Medal medals[], double wingspan) {
        super(new Point(0, 100), name, gender, weight, speed, medals);
        this.wingspan = wingspan;
    }

    /**
     * Constructs an AirAnimal with specified parameters.
     *
     * @param point           the initial position of the animal
     * @param name            the name of the animal
     * @param speed           the speed of the animal
     * @param maxEnergy       the maximum energy of the animal
     * @param energyPerMeter  the energy consumed per meter
     * @param path            the image path of the animal
     * @param pan             the competition panel
     * @param category        the category of the animal
     */
    public AirAnimal(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the AirAnimal, including its wingspan.
     *
     * @return a string representation of the AirAnimal
     */
    @Override
    public String toString() {
        String s = super.toString() + "\nWingspan: " + wingspan;
        return s;
    }

    /**
     * Compares this AirAnimal to another object for equality.
     * Two AirAnimals are considered equal if they have the same attributes including wingspan.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof AirAnimal) {
            AirAnimal otherAirAnimal = (AirAnimal) other;
            bool = super.equals(other) && Objects.equals(this.wingspan, otherAirAnimal.wingspan);
        }
        return bool;
    }

    /**
     * Makes the animal sound specific to the AirAnimal.
     * Prints a default sound message.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <animal-name> said <animal-individual-sound>");
    }
}
