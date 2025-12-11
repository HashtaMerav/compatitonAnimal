package Animals;

import Graphics.CompetitionPanel;
import Mobility.Point;
import Olympics.Medal;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * Represents a Cat, which is a type of TerrestrialAnimal.
 */
public class Cat extends TerrestrialAnimals {
    private boolean castrated = false; // Indicates if the cat is castrated
    private static BufferedImage img1, img2, img3, img4;

    /**
     * Retrieves the first image of the cat.
     *
     * @return the first image of the cat
     */
    public static BufferedImage getImg1() {
        return img1;
    }

    /**
     * Constructs a Cat with the specified name, gender, weight, speed, medals, number of legs, and castration status.
     *
     * @param name       the name of the cat
     * @param gender     the gender of the cat (MALE/FEMALE)
     * @param weight     the weight of the cat
     * @param speed      the speed of the cat
     * @param medals     the array of medals won by the cat
     * @param noLegs     the number of legs of the cat
     * @param castrated  true if the cat is castrated, false otherwise
     */
    public Cat(String name, genderAnimal gender, double weight, double speed, Medal medals[], int noLegs, boolean castrated) {
        super(name, gender, weight, speed, medals, noLegs);
        this.castrated = castrated;
    }

    /**
     * Constructs a Cat with the specified parameters for competition.
     *
     * @param point        the initial position of the cat
     * @param name         the name of the cat
     * @param speed        the speed of the cat
     * @param maxEnergy    the maximum energy of the cat
     * @param energyPerMeter the energy consumed per meter
     * @param path         the image path of the cat
     * @param pan          the competition panel
     * @param category     the category of the cat
     */
    public Cat(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point, name, speed, maxEnergy, energyPerMeter, path, pan, category);
    }

    /**
     * Returns a string representation of the Cat, including its name, gender, weight, speed, medals, and castration status.
     *
     * @return a string representation of the Cat
     */
    @Override
    public String toString() {
        String s = "---Cat---" + super.toString() + "\nIf castrated: " + castrated;
        return s;
    }

    /**
     * Compares this Cat to another object for equality.
     * Two Cats are considered equal if they have the same attributes, including castration status.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Cat) {
            Cat otherCat = (Cat) other;
            bool = super.equals(other) && Objects.equals(this.castrated, otherCat.castrated);
        }
        return bool;
    }

    /**
     * Prints the sound made by the Cat.
     */
    @Override
    public void makeAnimalSound() {
        System.out.println("Animal <" + this.getAnimaleName() + "> said <Meow>");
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
