package Mobility;

import Graphics.IClonable;

import java.util.Objects;
/**
 * Represents a point in a 2D space with x and y coordinates.
 */
public class Point implements IClonable {
    private int x=0; // Initializes x to default value 0
    private int y=0; // Initializes y to default value 0
    /**
     * Constructs a Point with the specified x and y coordinates.
     *
     * @param x the x coordinate, must be non-negative
     * @param y the y coordinate, must be non-negative
     * @throws IllegalArgumentException if x or y is negative
     */
    public Point(int x,int y){
        if(x<0 || y<0){
            throw new IllegalArgumentException("----------------------------------------\n" +
                    "Coordinates must be non-negative\n" +
                    "----------------------------------------");
        }
        this.x=x;
        this.y=y;
    }
    /**
     * Compares this Point to another object for equality.
     * Two Points are considered equal if they have the same x and y coordinates.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    public boolean equals(Object other) {
        boolean bool=false;
        if (other instanceof Point){
            Point otherPoint = (Point) other;
            bool =(Objects.equals(x,otherPoint.x) && Objects.equals(y,otherPoint.y));
        }
        return bool;
    }
    /**
     * Returns the x coordinate of this Point.
     */
    public int getX() {
        return x;
    }
    /**
     * Returns the y coordinate of this Point.
     */
    public int getY() {

        return y;
    }
    /**
     * Sets the x coordinate of this Point.
     *
     * @param x the new x coordinate, must be non-negative
     * @return true if the x coordinate was set successfully, false if x is negative
     */
    public boolean setX(int x) {
        if(x<0){return false;}
        this.x = x;
        return true;
    }
    /**
     * Sets the y coordinate of this Point.
     *
     * @param y the new y coordinate, must be non-negative
     * @return true if the y coordinate was set successfully, false if y is negative
     */
    public boolean setY(int y) {
        if(y<0){return false;}
        this.y = y;
        return true;
    }
    /**
     * Returns a string representation of this Point in the format "( x , y )".
     *
     * @return a string representation of this Point
     */
    @Override
    public String toString() {
        return "( "+x+" , "+y+" )";
    }
}
