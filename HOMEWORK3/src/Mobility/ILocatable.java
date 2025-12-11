package Mobility;

/**
 * Represents an object that has a location and allows getting and setting the location.
 */
public interface ILocatable {
    /**
     * Represents an object that has a location and allows getting and setting the location.
     */
    public Point getLocation();
    /**
     * Sets the location of the object to the specified point.
     *
     * @param p the new location as a Point
     * @return true if the location was set successfully, false otherwise
     */
    public boolean setLocation(Point p);
}
