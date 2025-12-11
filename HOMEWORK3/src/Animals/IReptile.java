package Animals;

/**
 * This interface represents a reptile, defining behavior and constraints for reptiles.
 */
public interface IReptile {
    /**
     * The maximum speed a reptile can move.
     */
    public static final int MAX_SPEED = 5;

    /**
     * Increases the speed of the reptile by the specified amount.
     * If the new speed exceeds the maximum allowed speed, an exception is thrown.
     *
     * @param x the amount to increase the speed by
     * @throws IllegalArgumentException if the resulting speed exceeds MAX_SPEED
     */
    public void speedUp(int x);
}
