package Animals;

import Graphics.*;
import Mobility.Mobile;
import Mobility.Point;
import Olympics.Medal;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;

/**
 * Represents an abstract class for an Animal with various attributes and behaviors.
 */
public abstract class Animal extends Mobile implements IClonable, IDrawable, IAnimal {


    /**
     * Enum representing the gender of the Animal.
     */
    public enum genderAnimal {Male, Female, Hermaphrodite}

    /**
     * Enum representing the orientation of the Animal.
     */
    public enum Orientation {EAST, SOUTH, WEST, NORTH}

    IDrawable drawableAnimal;
    IMoveable moveableAnimal;
    private String name = "name"; // The name of the animal
    private genderAnimal gender = genderAnimal.Female; // The gender of the animal
    private double weight = 0; // The weight of the animal
    private double speed = 0; // The speed of the animal
    private Medal[] medals = null; // Array of medals won by the animal
    private static int size = 65;
    private Orientation orien = Orientation.EAST;
    private int maxEnergy = 0;
    private int energyPerMeter = 0;
    private int energy = 0;
    private CompetitionPanel pan;
    private BufferedImage img1 = null, img2 = null, img3 = null, img4 = null;
    private String imgPath;
    private String category="Terrestrial";
    protected int energyConsumption;

    private double rest = 0.0;
    private int path;
    private boolean ifOnPanel;
    Date date;




    /**
     * Constructs an Animal with the specified position, name, gender, weight, speed, and medals.
     *
     * @param position the initial position of the animal
     * @param name     the name of the animal
     * @param gender   the gender of the animal
     * @param weight   the weight of the animal
     * @param speed    the speed of the animal
     * @param medals   the array of medals won by the animal
     */
    public Animal(Point position, String name, genderAnimal gender, double weight, double speed, Medal[] medals) {
        super(position);
        this.name = name;
        this.gender = gender;
        this.weight = weight;
        this.speed = speed;
        this.medals = new Medal[medals.length];
        for (int i = 0; i < medals.length; i++) {
            this.medals[i] = medals[i];
        }
    }

    /**
     * Constructs an Animal with the specified parameters.
     *
     * @param point         the initial position of the animal
     * @param name          the name of the animal
     * @param speed         the speed of the animal
     * @param maxEnergy     the maximum energy of the animal
     * @param energyPerMeter the energy consumption per meter
     * @param path          the path to the animal's image
     * @param pan           the competition panel
     * @param category      the category of the animal
     */
    public Animal(Point point, String name, double speed, int maxEnergy, int energyPerMeter, String path, CompetitionPanel pan, String category) {
        super(point);
        this.setOnPanel(false);
        this.name = name;
        this.speed = speed;
        this.maxEnergy = maxEnergy;
        this.energyPerMeter = energyPerMeter;
        this.imgPath = path;
        this.pan = pan;
        this.category = category;
        this.loadImages(path);
        drawableAnimal = new Drawable();
        moveableAnimal = new Moveable(name, speed, point);
        this.path = 1;
        pan.setEnabled(true);
         this.date = new Date();



    }

    /**
     * Abstract method to make a sound characteristic of the animal.
     */
    public abstract void makeAnimalSound();

    /**
     * Makes the animal perform its characteristic sound.
     */
    public void makeSound() {
        makeAnimalSound();
    }

    /**
     * Retrieves the speed of the animal.
     *
     * @return the speed of the animal
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the animal.
     *
     * @param speed the new speed of the animal
     * @return true if the speed was set successfully (greater than 0), false otherwise
     */
    protected boolean setSpeed(double speed) {
        if (speed > 0) {
            this.speed = speed;
            return true;
        }
        return false;
    }
    public void updatePath(int p) {
        this.path = p;
    }

    public int getPath() {
        return this.path;
    }

    /**
     * Retrieves the maximum energy of the animal.
     *
     * @return the maximum energy of the animal
     */
    public int getMaxEnergy() {
        return maxEnergy;
    }

    /**
     * Retrieves the energy consumption per meter of the animal.
     *
     * @return the energy consumption per meter of the animal
     */
    public int getEnergyPerMeter() {
        return energyPerMeter;
    }

    /**
     * Sets the orientation of the animal.
     *
     * @param newOrien the new orientation of the animal
     */
    public void setOrien(Orientation newOrien) {
        this.orien = newOrien;
    }

    /**
     * Retrieves the orientation of the animal.
     *
     * @return the orientation of the animal
     */
    public Orientation getOrien() {
        return orien;
    }
    public void setPan(CompetitionPanel pan) {
        this.pan = pan;
    }
    public void setOnPanel(boolean ifOnPanel) {
        this.ifOnPanel = ifOnPanel;
    }
    public boolean isOnPanel() {
        return this.ifOnPanel;
    }


    /**
     * Returns a string representation of the animal, including its name, gender, weight, speed, and medals.
     *
     * @return a string representation of the animal
     */
    @Override
    public String toString() {
        String s = super.toString() + "\nName: " + name +
                "\nGender: " + gender +
                "\nWeight: " + weight +
                "\nSpeed: " + speed +
                "\nMedals: " + Arrays.toString(medals);
        return s;
    }

    /**
     * Compares this animal to another object for equality.
     * Two animals are considered equal if they have the same attributes, including name, gender, weight, speed, and medals.
     *
     * @param other the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    public boolean equals(Object other) {
        boolean bool = false;
        if (other instanceof Animal) {
            Animal otherAnimal = (Animal) other;
            bool = super.equals(other) && (Objects.equals(name, otherAnimal.name)) &&
                    (Objects.equals(gender, otherAnimal.gender)) &&
                    (Objects.equals(weight, otherAnimal.weight)) &&
                    (Objects.equals(speed, otherAnimal.speed)) &&
                    (Arrays.equals(medals, otherAnimal.medals));
        }
        return bool;
    }

    /**
     * Retrieves the name of the animal.
     *
     * @return the name of the animal
     */
    public String getAnimaleName() {
        return name;
    }

    /**
     * Retrieves the image of the animal.
     *
     * @return the image of the animal
     */
    public BufferedImage getImage() {
        return img1;
    }

    /**
     * Retrieves the size of the animal.
     *
     * @return the size of the animal
     */
    public static int getSize() {
        return size;
    }

    /**
     * Loads images for the animal from the specified path.
     *
     * @param imgPath the path to the images
     */
    @Override
    public void loadImages(String imgPath) {
        if (imgPath == null) {
            System.out.println("imgPath is null.");
            return;
        }
        System.out.println("Loading images from: " + imgPath);

        try {
            img1 = ImageIO.read(new File("src" + imgPath + "E.png"));
            img2 = ImageIO.read(new File("src" + imgPath + "S.png"));
            img3 = ImageIO.read(new File("src" + imgPath + "W.png"));
            img4 = ImageIO.read(new File("src" + imgPath + "N.png"));
        } catch (IOException e) {
            System.out.println("Cannot load image: " + e.getMessage());
            try {
                img1 = ImageIO.read(new File("src" + imgPath));
            } catch (IOException e2) {
                System.out.println("Cannot load image: " + e2.getMessage());
            }
        }
    }

    /**
     * Retrieves the image path of the animal.
     *
     * @return the image path of the animal
     */
    public String getImgPath() {
        return imgPath;
    }

    /**
     * Retrieves the current energy of the animal.
     *
     * @return the current energy of the animal
     */
    public int getEnergy() {
        return energy;
    }
    public void setEnergy(int e) {
        this.energy=e;
    }


    /**
     * Retrieves the category of the animal.
     *
     * @return the category of the animal
     */
    public String getCategory() {
        return category;
    }

    /**
     * Increases the energy of the animal if the given energy is positive and does not exceed the maximum energy.
     *
     * @param energy the energy to add
     * @return true if the energy was added successfully, false otherwise
     */
    public boolean eat(int energy) {
        if (energy > 0 && energy <= maxEnergy) {
            this.energyConsumption += energy;
            this.energy +=energy;
            return true;
        }
        JOptionPane.showMessageDialog(this.pan, "Failed to add energy. The amount may be too large or invalid.", "Error", JOptionPane.ERROR_MESSAGE);

        return false;
    }

    /**
     * Draws the animal on the given graphics context.
     *
     * @param g the graphics context
     */
    public void drawObject(Graphics g) {
        if (orien == Orientation.EAST) {
            g.drawImage(img1, getLocation().getX(), getLocation().getY(), size, size, pan);
        }
        if (orien == Orientation.SOUTH) {
            g.drawImage(img2, getLocation().getX(), getLocation().getY(), size, size, pan);
        }
        if (orien == Orientation.WEST) {
            g.drawImage(img3, getLocation().getX(), getLocation().getY(), size, size, pan);
        }
        if (orien == Orientation.NORTH) {
            g.drawImage(img4, getLocation().getX(), getLocation().getY(), size, size, pan);
        }
    }

    /**
     * Retrieves the competition panel of the animal.
     *
     * @return the competition panel of the animal
     */
    public CompetitionPanel getPan() {
        return this.pan;
    }

    protected boolean setSpeed(int speed) {
        if (speed < 0) {
            return false;
        } else {
            this.speed = speed;
            return true;
        }
    }
    public boolean setEnergyPerMeter(int energyPerMeter) {
        if (energyPerMeter > 0 && energyPerMeter <= this.maxEnergy) {
            this.energyPerMeter = energyPerMeter;
            return true;
        } else {
            return false;
        }
    }
    public int getEnergyConsumption() {

        return this.energyConsumption;
    }

    @Override
    public void setTotalDistance(double totalDistance) {
        super.setTotalDistance(totalDistance);
    }

    public void moveForward() {
        Point[] endLocationWater = new Point[]{new Point(1700, 130), new Point(1700, 314), new Point(1700, 503), new Point(1700, 702)};
        Point[] middleLocationTerrestrial = new Point[]{new Point(50, 30), new Point(1800, 0), new Point(1800, 806), new Point(50, 806)};
        int d = this.getEnergy() / this.getEnergyPerMeter();
        int meterPerTime = (int)this.speed / 20;
        this.rest += (double)this.speed / 20.0 - (double)meterPerTime;
        if (this.rest >= 20.0 && this.rest > 20.0) {
            meterPerTime += (int)this.rest / 20;
            this.rest -= (double)((int)this.rest / 20);
        }

        int new_x = this.getLocation().getX();
        int new_y = this.getLocation().getY();
        int x = meterPerTime + this.getLocation().getX();
        int y = meterPerTime + this.getLocation().getY();
        int n_x = this.getLocation().getX() - meterPerTime;
        int n_y = this.getLocation().getY() - meterPerTime;
        if (this instanceof WaterAnimal) {
            if (x >= endLocationWater[this.getPath() - 1].getX()) {
                new_x = endLocationWater[this.getPath() - 1].getX();
            } else {
                new_x = x;
            }
        } else if (this instanceof TerrestrialAnimals) {
            if (this.getLocation().getY() == middleLocationTerrestrial[0].getY()) {
                if (x >= middleLocationTerrestrial[0].getX() && x < middleLocationTerrestrial[1].getX()) {
                    new_x = x;
                } else if (x >= middleLocationTerrestrial[1].getX()) {
                    this.orien = Orientation.SOUTH;
                    new_x = middleLocationTerrestrial[1].getX();
                    new_y = y;
                }
            }

            if (this.getLocation().getX() == middleLocationTerrestrial[1].getX()) {
                if (y >= middleLocationTerrestrial[1].getY() && y < middleLocationTerrestrial[2].getY()) {
                    new_y = y;
                } else if (y >= middleLocationTerrestrial[2].getY()) {
                    this.orien = Orientation.WEST;
                    new_y = middleLocationTerrestrial[2].getY();
                    new_x = n_x;
                }
            }

            if (this.getLocation().getY() == middleLocationTerrestrial[2].getY()) {
                if (n_x <= middleLocationTerrestrial[2].getX() && n_x > middleLocationTerrestrial[3].getX()) {
                    new_x = n_x;
                } else if (n_x <= middleLocationTerrestrial[3].getX()) {
                    new_x = middleLocationTerrestrial[3].getX();
                    this.orien = Orientation.NORTH;
                    new_y = n_y;
                }
            }

            if (this.getLocation().getX() == middleLocationTerrestrial[3].getX()) {
                if (n_y <= middleLocationTerrestrial[3].getY() && n_y > middleLocationTerrestrial[0].getY()) {
                    new_y = n_y;
                } else if (n_y <= middleLocationTerrestrial[0].getY()) {
                    this.orien = Orientation.EAST;
                    new_y = middleLocationTerrestrial[0].getY();
                    new_x = x;
                }
            }
        } else if (this.getCategory().equals("Air")) {
            if (x > endLocationWater[this.getPath() - 1].getX()) {
                new_x = endLocationWater[this.getPath() - 1].getX();
            } else {
                new_x = x;
            }
        }

        this.move(new Point(new_x, new_y));
        this.getPan().repaint();
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return date;
    }
}

