package Graphics;

import Mobility.Point;

/**
 * The {@code Moveable} class represents an object that can be moved
 * within a graphical context. It implements the {@link IMoveable} interface
 * and provides methods to get the object's name, speed, and location,
 * and to move the object to a new position.
 * <p>
 * This class manages objects with a name, speed, and location, and allows
 * updating the object's position.
 * </p>
 */
public class Moveable implements IMoveable {
    private String name;
    private double speed;
    private Point location;

    /**
     * Constructs a {@code Moveable} object with the specified name, speed,
     * and initial location.
     *
     * @param name The name of the object.
     * @param speed The speed of the object.
     * @param initialLocation The initial location of the object.
     */
    public Moveable(String name, double speed, Point initialLocation) {
        this.name = name;
        this.speed = speed;
        this.location = initialLocation;
    }

    /**
     * Returns the name of the object.
     *
     * @return The name of the object.
     */
    @Override
    public String getAnimaleName() {
        return name;
    }

    /**
     * Returns the speed of the object.
     *
     * @return The speed of the object.
     */
    @Override
    public double getSpeed() {
        return speed;
    }

    /**
     * Moves the object to the specified {@link Point}.
     *
     * @param p The new position for the object.
     * @return {@code true} if the move was successful, {@code false} otherwise.
     */
    @Override
    public boolean move(Point p) {
        if (p != null) {
            location = p;
            return true;
        }
        return false;
    }

    /**
     * Returns the current location of the object.
     *
     * @return The current location of the object.
     */
    public Point getLocation() {
        return location;
    }
}
