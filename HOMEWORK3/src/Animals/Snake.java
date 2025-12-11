package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Snake, which is a type of TerrestrialAnimals and implements the IReptile interface.
 */
public class Snake extends TerrestrialAnimals implements IReptile {

    /**
     * Enum representing the levels of poisonousness of the snake.
     */
    public enum ifPoisonous { low, medium, high }

    private ifPoisonous poisonous = ifPoisonous.low; // The poisonous level of the snake
    private double length = 1; // The length of the snake
    private static BufferedImage img1, img2, img3, img4;

    /**
     * Retrieves the image for the snake.
     *
     * @return the BufferedImage representing the snake's image
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Snake with the specified attributes.
     *
     * @param name       the name of the snake
     * @param gender     the gender of the snake (MALE/FEMALE)
     * @param weight     the weight of the snake
     * @param speed      the speed of the snake
     * @param medals     the array of medals won by the snake
     * @param noLegs     the number of legs of the snake (should be 0)
     * @param poisonous  the level of poisonousness of the snake
     * @param length     the length of the snake
     * @throws IllegalArgumentException if the speed is greater than the maximum allowed speed
     */
    public Snake(String name, genderAnimal gender, double weight, double speed, Medal medals[], int noLegs, ifPoisonous poisonous, double length) {
        super(name, gender, weight, speed, medals, noLegs);
        if (speed > MAX_SPEED) {
            throw new IllegalArgumentException("Can't crawl faster than 5");
        }
        this.poisonous = poisonous;
        this.length = length;
    }

    /**
     * Constructs a Snake with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point         the position of the snake
     * @param name          the name of the snake
     * @param speed         the speed of the snake
     * @param maxEnergy     the maximum energy of the snake
     * @param energyPerMeter the energy consumed per meter by the snake
     * @param path          the path to the snake's image
     * @param pan           the competition panel where the snake is displayed
     * @param category      the category of the snake
     * @throws IllegalArgumentException if the speed is greater than the maximum allowed speed
     */
    public Snake(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
        if (speed > MAX_SPEED) {
            throw new IllegalArgumentException("Can't crawl faster than 5");
        }
    }

    /**
     * Increases the speed of the snake by a specified amount, ensuring it does not exceed the maximum speed.
     *
     * @param speedAdd the amount to increase the speed by
     * @throws IllegalArgumentException if the resulting speed exceeds the maximum allowed speed
     */
    public void speedUp(int speedAdd) {
        if (this.getSpeed() + (double) speedAdd > MAX_SPEED) {
            throw new IllegalArgumentException("Can't crawl faster than 5");
        }
        this.setSpeed(this.getSpeed() + (double) speedAdd);
    }

    /**
     * Returns a string representation of the Snake, including its name, gender, weight, speed, medals, poisonous level, and length.
     *
     * @return a string representation of the Snake
     */
    @Override
    public String toString() {
        return "---Snake---" + super.toString() + "\nPoisonous: " + poisonous + "\nLength: " + length;
    }

    /**
     * Compares this Snake to another object for equality.
     * Two Snakes are considered equal if they have the same attributes, including poisonous level and length.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof Snake) {
            Snake otherSnake = (Snake) other;
            return super.equals(other) &&
                    Objects.equals(poisonous, otherSnake.poisonous) &&
                    Objects.equals(length, otherSnake.length);
        }
        return false;
    }

    /**
     * Prints the sound made by the Snake.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <ssssssss>");
    }

    @Override
    public String getAnimaleName() {
        return super.getAnimaleName();
    }

    @Override
    public void drawObject(Graphics g) {
        super.drawObject(g);
    }
}
