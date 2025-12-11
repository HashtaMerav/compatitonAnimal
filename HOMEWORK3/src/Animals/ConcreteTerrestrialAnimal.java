package Animals;

import Olympics.Medal;

/**
 * Represents a concrete implementation of a TerrestrialAnimal.
 */
public class ConcreteTerrestrialAnimal extends TerrestrialAnimals {

    /**
     * Constructs a ConcreteTerrestrialAnimal with the specified parameters.
     *
     * @param name      the name of the terrestrial animal
     * @param gender    the gender of the terrestrial animal (MALE/FEMALE)
     * @param weight    the weight of the terrestrial animal
     * @param speed     the speed of the terrestrial animal
     * @param medals    the array of medals won by the terrestrial animal
     * @param noLegs    the number of legs of the terrestrial animal
     */
    public ConcreteTerrestrialAnimal(String name, genderAnimal gender, double weight, double speed, Medal[] medals, int noLegs) {
        super(name, gender, weight, speed, medals, noLegs);
    }
}
