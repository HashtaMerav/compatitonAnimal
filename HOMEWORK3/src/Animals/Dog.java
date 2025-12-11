package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Dog, which is a type of TerrestrialAnimal.
 */
public class Dog extends TerrestrialAnimals {
    private String breed = "German"; // The breed of the dog
    private static BufferedImage img1 = null, img2, img3, img4;

    /**
     * Retrieves the image for the dog.
     *
     * @return the BufferedImage representing the dog's image
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Dog with the specified name, gender, weight, speed, medals, number of legs, and breed.
     *
     * @param name   the name of the dog
     * @param gender the gender of the dog (MALE/FEMALE)
     * @param weight the weight of the dog
     * @param speed  the speed of the dog
     * @param medals the array of medals won by the dog
     * @param noLegs the number of legs of the dog
     * @param breed  the breed of the dog
     */
    public Dog(String name, genderAnimal gender, double weight, double speed, Medal medals[], int noLegs, String breed) {
        super(name, gender, weight, speed, medals, noLegs);
        this.breed = breed;
    }

    /**
     * Constructs a Dog with the specified position, name, speed, energy attributes, image path, competition panel, and category.
     *
     * @param point         the position of the dog
     * @param name          the name of the dog
     * @param speed         the speed of the dog
     * @param maxEnergy     the maximum energy of the dog
     * @param energyPerMeter the energy consumed per meter by the dog
     * @param path          the path to the dog's image
     * @param pan           the competition panel where the dog is displayed
     * @param category      the category of the dog
     */
    public Dog(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Dog, including its name, gender, weight, speed, medals, and breed.
     *
     * @return a string representation of the Dog
     */
    @Override
    public String toString() {
        String s = "---Dog---" + super.toString() + "\nBreed: " + breed;
        return s;
    }

    /**
     * Compares this Dog to another object for equality.
     * Two Dogs are considered equal if they have the same attributes, including breed.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Dog) {
            Dog otherDog = (Dog) other;
            bool = super.equals(other) && Objects.equals(otherDog.breed, breed);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Dog.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Woof Woof>");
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
