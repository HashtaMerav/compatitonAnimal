/**
Merav Hashta 214718405
 Tehila Partoosh 325745495

**/
package Mobility;

import java.util.Objects;
/**
 * Represents a mobile object that can move to different locations and track the total distance moved.
 */
public abstract class Mobile implements ILocatable{
    private Point location= new Point(0,0);// Initializes location to default value (0,0)
    private double totalDistance = 0; // Initializes totalDistance to default value 0
    /**
     * Constructs a Mobile object with the specified initial location.
     *
     * @param point the initial location of the mobile object
     */
    public Mobile(Point point){
        boolean b=setLocation(point);

    }
    /**
     * Adds the specified distance to the total distance traveled by the mobile object.
     *
     * @param d the distance to add
     */
    public void addTotalDistance(double d){
        this.totalDistance+=d;

    }
    /**
     * Calculates the distance from the current location to the specified point.
     *
     * @param point the point to calculate the distance to
     * @return the distance to the specified point
     */
    public double calcDistance(Point point){
        double distance,dx,dy;
        dx = this.location.getX()-point.getX();
        dy = this.location.getY()-point.getY();
        distance = Math.sqrt(Math.pow(dx,2)+Math.pow(dy,2));
        return distance;
    }
    /**
     * Moves the mobile object to the specified point and updates the total distance traveled.
     *
     * @param point the new location of the mobile object
     * @return the distance moved
     */
    public boolean move(Point point){
        if(point==null|| point.getX()<0 || point.getY()<0){
            return false;
        }
        double distance=calcDistance(point);
        this.location=point;
//        setLocation(point);
        System.out.println(this.location.toString());
        addTotalDistance(distance);
        return true;

    }
    //implements ILocatable interface
    /**
     * Gets the current location of the mobile object.
     *
     * @return the current location
     */
    public Point getLocation(){
        return this.location;
    }
    /**
     * Sets the location of the mobile object to the specified point.
     *
     * @param p the new location
     * @return true if the location was set successfully, false otherwise
     */
    public boolean setLocation(Point p) {
        if (p == null || p.getX()<0 || p.getY()<0){
            return false;}
        return this.location.setX(p.getX())&&this.location.setY(p.getY());
    }
    /**
     * Returns a string representation of the mobile object, including its location and total distance traveled.
     *
     * @return a string representation of the mobile object
     */
    @Override
    public String toString() {
        return "\nLocation: "+ location.toString()+
                "\nTotal Distance: " + totalDistance ;
    }

    /**
     * Compares this mobile object to another object for equality.
     * Two mobile objects are considered equal if they have the same location and total distance traveled.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Mobile) {
            Mobile otherMobile = (Mobile) other;
            bool = (Objects.equals(location, otherMobile.location) &&
                    Double.compare(totalDistance, otherMobile.totalDistance) == 0);
        }
        return bool;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public double getDistance() {
        return totalDistance;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }
}

