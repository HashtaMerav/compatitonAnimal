package Graphics;

import Mobility.Point;

/**
 * The {@code IMoveable} interface defines the contract for objects
 * that can be moved within a graphical context. Implementing classes
 * must provide mechanisms to retrieve the object's name, speed, and
 * perform movement operations.
 * <p>
 * This interface is used for objects that have the ability to move
 * to a new position and provide information about their speed and name.
 * </p>
 */
public interface IMoveable {

    /**
     * Retrieves the name of the animal or object.
     * <p>
     * Implementing classes should provide the logic to return
     * the name of the animal or object.
     * </p>
     *
     * @return The name of the animal or object.
     */
    public String getAnimaleName();

    /**
     * Retrieves the speed of the animal or object.
     * <p>
     * Implementing classes should provide the logic to return
     * the current speed of the animal or object.
     * </p>
     *
     * @return The speed of the animal or object.
     */
    public double getSpeed();

    /**
     * Moves the object to the specified {@link Point}.
     * <p>
     * Implementing classes should provide the logic to update the
     * object's position to the new point.
     * </p>
     *
     * @param p The new position for the object.
     * @return {@code true} if the move was successful, {@code false} otherwise.
     */
    public boolean move(Point p);
}
