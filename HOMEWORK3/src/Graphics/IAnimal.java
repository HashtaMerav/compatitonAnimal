package Graphics;

/**
 * The IAnimal interface defines the behaviors of an animal that can move and eat.
 * This interface extends the IMoveable interface, inheriting its movement capabilities.
 */
public interface IAnimal extends IMoveable {

    /**
     * Feeds the animal with the specified amount of energy.
     * @param energy the amount of energy to feed the animal
     * @return true if the animal successfully eats the energy, false otherwise
     */
    public boolean eat(int energy);
}
