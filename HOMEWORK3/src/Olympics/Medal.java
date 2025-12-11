
package Olympics;

import java.util.Objects;

/**
 * Represents a Medal with a specific type, tournament, and year.
 */
public class Medal {
    /**
     * Enumeration of possible medal colors.
     */
    public enum colors {Bronze, Silver, Gold}
    /**
     * Initializes the Medal with default values for type (Bronze), tournament ("tournament"), and year (0).
     */
    private colors type= colors.Bronze ;
    private String tournament = "tournment" ;
    private int year =0;
    /**
     * Constructs a Medal with the specified type, tournament, and year.
     *
     * @param type       the type of the medal (Bronze, Silver, Gold)
     * @param tournament the name of the tournament where the medal was won
     * @param year       the year the medal was won
     */
    public Medal(colors type, String tournament, int year){
        this.type=type;
        this.tournament=tournament;
        this.year=year;
    }


    /**
     * Returns a string representation of the Medal.
     */
    @Override
    public String toString() {
        return "{" +
                "type=" + type +
                ", tournament='" + tournament + '\'' +
                ", year=" + year +
                '}';
    }
    /**
     * Compares this Medal to another object for equality.
     * Two Medals are considered equal if they have the same type, tournament, and year.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    public boolean equals(Object other) {
        boolean bool=false;
        if (other instanceof Medal){
            Medal otherMedal = (Medal) other;
            bool =(Objects.equals(type,otherMedal.type) && Objects.equals(tournament,otherMedal.tournament)&& Objects.equals(year,otherMedal.year));
        }
        return bool;
    }
}
