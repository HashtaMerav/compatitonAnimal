package Graphics;

import Animals.*;
import Mobility.Point;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


import static Graphics.AddCompetitionDialog.getSelectedCompetitionType;
import static Graphics.AddCompetitionDialog.getSelectedCompetitionRegularOrCourier;


/**
 * A dialog for adding a new animal to a competition. This dialog allows users to select
 * the type of competition, the type of animal, and the sub-type of the animal, along with
 * providing details about the animal such as name, speed, and energy attributes.
 */
public class AddAnimalDialog extends JDialog {

    /** A map holding the images for different animals. */
    private static final Map<String, BufferedImage> animalImages = new HashMap<>();

    /** A map holding the image paths for different animals. */
    private static final Map<String, String> animalImagePaths = new HashMap<>();

    /** The newly created animal. */
    Animal newAnimal;

    static {
        try {
            // Load animal images
            loadImage("Dog1", "/images/dog1E.png");
            loadImage("Dog2", "/images/dog2E.png");
            loadImage("Dog3", "/images/dog3E.png");
            loadImage("Dog4", "/images/dog4E.png");
            loadImage("Dog5", "/images/dog5E.png");
            loadImage("Dog6", "/images/dog6E.png");
            loadImage("Cat1", "/images/cat1E.png");
            loadImage("Cat2", "/images/cat2E.png");
            loadImage("Snake1", "/images/snake1E.png");
            loadImage("Snake2", "/images/snake2E.png");
            loadImage("Snake3", "/images/snake3E.png");
            loadImage("Alligator1", "/images/alligator1.png");
            loadImage("Alligator2", "/images/alligator2.png");
            loadImage("Alligator3", "/images/alligator3.png");
            loadImage("Dolphin1", "/images/dolphin1.png");
            loadImage("Dolphin2", "/images/dolphin2.png");
            loadImage("Dolphin3", "/images/dolphin3.png");
            loadImage("Whale1", "/images/whale.png");
            loadImage("Whale2", "/images/whale2.png");
            loadImage("Eagle1", "/images/eagle1.png");
            loadImage("Eagle2", "/images/eagle2.png");
            loadImage("Eagle3", "/images/eagle3.png");
            loadImage("Pigeon", "/images/pigeon.png");
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Initialize image paths
        initializeImagePaths();
    }

    /**
     * Loads an image from the given path and adds it to the maps.
     *
     * @param key The key under which the image will be stored.
     * @param path The path to the image resource.
     * @throws IOException If there is an error reading the image.
     */
    private static void loadImage(String key, String path) throws IOException {
        BufferedImage image = ImageIO.read(Objects.requireNonNull(AddAnimalDialog.class.getResource(path)));
        animalImages.put(key, image);
        animalImagePaths.put(key, path);
    }

    /**
     * Initializes the paths for the animal images.
     */
    private static void initializeImagePaths() {
        animalImagePaths.put("Dog1", "/images/dog1");
        animalImagePaths.put("Dog2", "/images/dog2");
        animalImagePaths.put("Dog3", "/images/dog3");
        animalImagePaths.put("Dog4", "/images/dog4");
        animalImagePaths.put("Dog5", "/images/dog5");
        animalImagePaths.put("Dog6", "/images/dog6");
        animalImagePaths.put("Cat1", "/images/cat1");
        animalImagePaths.put("Cat2", "/images/cat2");
        animalImagePaths.put("Snake1", "/images/snake1");
        animalImagePaths.put("Snake2", "/images/snake2");
        animalImagePaths.put("Snake3", "/images/snake3");
        animalImagePaths.put("Alligator1", "/images/alligator1.png");
        animalImagePaths.put("Alligator2", "/images/alligator2.png");
        animalImagePaths.put("Alligator3", "/images/alligator3E.png");
        animalImagePaths.put("Dolphin1", "/images/dolphin1.png");
        animalImagePaths.put("Dolphin2", "/images/dolphin2.png");
        animalImagePaths.put("Dolphin3", "/images/dolphin3.png");
        animalImagePaths.put("Whale1", "/images/whale.png");
        animalImagePaths.put("Whale2", "/images/whale2.png");
        animalImagePaths.put("Eagle1", "/images/eagle1.png");
        animalImagePaths.put("Eagle2", "/images/eagle2.png");
        animalImagePaths.put("Eagle3", "/images/eagle3.png");
        animalImagePaths.put("Pigeon", "/images/pigeon.png");
    }

    /**
     * Returns the image associated with the given key.
     *
     * @param key The key of the image.
     * @return The image associated with the key.
     */
    public static BufferedImage getImage(String key) {
        return animalImages.get(key);
    }

    /**
     * Exception thrown when an animal type is not compatible with the selected competition type.
     */
    public static class InvalidCompetitionTypeException extends Exception {
        /**
         * Constructs a new InvalidCompetitionTypeException with the specified detail message.
         *
         * @param message The detail message.
         */
        public InvalidCompetitionTypeException(String message) {
            super(message);
        }
    }

    private CompetitionPanel competitionPanel;
    private static Animal selectedAnimal; // Changes to save the selected animal
    Point point = new Point(50, 30);
    static int animalCount = 0;
    String category;

    /**
     * Creates a new AddAnimalDialog.
     *
     * @param parent The parent frame for the dialog.
     * @param pan The CompetitionPanel associated with the dialog.
     * @param animals The list of animals to which the new animal will be added.
     * @param animals2 Another list of animals to which the new animal will be added.
     */
    public AddAnimalDialog(JFrame parent, CompetitionPanel pan, ArrayList<Animal> animals, ArrayList<Animal> animals2,Animal[] arr,int numA) {
        super(parent, "Add Animal", true);
        this.competitionPanel = pan;

        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(10, 2));

        JLabel competitionLabel = new JLabel("Select competition type:");
        panel.add(competitionLabel);

        String[] competitionOptions = {"Terrestrial", "Water", "Air"};
        JComboBox<String> competitionComboBox = new JComboBox<>(competitionOptions);
        panel.add(competitionComboBox);

        JLabel animalTypeLabel = new JLabel("Select animal type:");
        panel.add(animalTypeLabel);

        String[] animalOptions = {"Dog", "Cat", "Snake", "Alligator", "Dolphin", "Whale", "Eagle", "Pigeon"};
        JComboBox<String> animalComboBox = new JComboBox<>(animalOptions);
        panel.add(animalComboBox);

        JLabel animalSubTypeLabel = new JLabel("Select animal sub-type:");
        panel.add(animalSubTypeLabel);

        JComboBox<String> animalSubTypeComboBox = new JComboBox<>();
        panel.add(animalSubTypeComboBox);
        JLabel trackLabel = new JLabel("Select track :");
        JComboBox<String> trackComboBox = new JComboBox<>();

        if(!getSelectedCompetitionType().equals("Terrestrial")){
            panel.add(trackLabel);
            panel.add(trackComboBox);
        }


        // Add action listener to the animal combo box to populate sub-types
        animalComboBox.addActionListener(e -> {
            String selectedAnimal = (String) animalComboBox.getSelectedItem();
            animalSubTypeComboBox.removeAllItems();
            if (selectedAnimal != null) {
                populateAnimalSubTypes(animalSubTypeComboBox, selectedAnimal);
            }
        });

        // Add action listener to the competition combo box to validate selection and update track options
        competitionComboBox.addActionListener(e -> {
            String selectedCompetition = (String) competitionComboBox.getSelectedItem();
            String currentCompetitionType = getSelectedCompetitionType();
            if (selectedCompetition != null && !selectedCompetition.equals(currentCompetitionType)) {
                JOptionPane.showMessageDialog(this, "Selected competition type does not match the current competition type.", "Invalid Selection", JOptionPane.ERROR_MESSAGE);
                competitionComboBox.setSelectedItem(currentCompetitionType);
            }
            if (selectedCompetition != null) {
                category = selectedCompetition;
                // Update track options based on competition type
                trackComboBox.removeAllItems();
                if ("Air".equals(selectedCompetition)) {
                    for (int i = 1; i <= 5; i++) {
                        trackComboBox.addItem(String.valueOf(i));
                    }
                } else if ("Water".equals(selectedCompetition)) {
                    for (int i = 1; i <= 4; i++) {
                        trackComboBox.addItem(String.valueOf(i));
                    }
                }

            }
        });

        // Add action listener to the track combo box to set the starting point based on selected track
        trackComboBox.addActionListener(e -> {
            String track = (String) trackComboBox.getSelectedItem();
            String competitionType = (String) competitionComboBox.getSelectedItem();
            if (track != null && competitionType != null) {
                if (getSelectedCompetitionType().equals("Water")) {
                    switch (track) {
                        case "1":
                            point = new Point(170, 120);
                            break;
                        case "2":
                            point = new Point(170, 320);
                            break;
                        case "3":
                            point = new Point(170, 520);
                            break;
                        case "4":
                            point = new Point(170, 720);
                            break;
                    }
                }
                if (getSelectedCompetitionType().equals("Air")) {
                    switch (track) {
                        case "1":
                            point = new Point(160, 0);
                            break;
                        case "2":
                            point = new Point(160, 220);
                            break;
                        case "3":
                            point = new Point(160, 420);
                            break;
                        case "4":
                            point = new Point(160, 620);
                            break;
                        case "5":
                            point = new Point(160, 820);
                            break;
                    }
                }
            }
        });

        // Add action listener to validate compatibility between selected animal and competition type
        animalComboBox.addActionListener(e -> {
            String selectedAnimal = (String) animalComboBox.getSelectedItem();
            String selectedCompetition = (String) competitionComboBox.getSelectedItem();
            if (selectedAnimal != null && selectedCompetition != null) {
                try {
                    checkCompatibility(selectedCompetition, selectedAnimal);
                } catch (InvalidCompetitionTypeException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Selection", JOptionPane.ERROR_MESSAGE);
                    animalComboBox.setSelectedItem(null); // Resetting the combo box if the selection is not suitable
                }
            }
        });

        panel.add(new JLabel("Name:"));
        JTextField nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Speed:"));
        JTextField speedField = new JTextField();
        panel.add(speedField);

        panel.add(new JLabel("Max Energy:"));
        JTextField maxEnergyField = new JTextField();
        panel.add(maxEnergyField);

        panel.add(new JLabel("Energy Per Meter:"));
        JTextField energyPerMeterField = new JTextField();
        panel.add(energyPerMeterField);

        add(panel, BorderLayout.CENTER);

        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> {
            String selectedCompetition = (String) competitionComboBox.getSelectedItem();
            String selectedAnimal = (String) animalComboBox.getSelectedItem();
            String selectedSubType = (String) animalSubTypeComboBox.getSelectedItem();
            String name = nameField.getText();
            double speed;
            int maxEnergy;
            int energyPerMeter;
            try {
                speed = Double.parseDouble(speedField.getText());
                maxEnergy = Integer.parseInt(maxEnergyField.getText());
                energyPerMeter = Integer.parseInt(energyPerMeterField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for speed, max energy, and energy per meter.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                assert selectedCompetition != null;
                checkCompatibility(selectedCompetition, selectedAnimal);

                // Create an animal according to the selected type
                assert selectedSubType != null;
                String imagePath = animalImagePaths.get(selectedSubType);

                newAnimal = createNewAnimal(point, selectedSubType, name, speed, maxEnergy, energyPerMeter, imagePath, category);

                // Optionally update the CompetitionPanel or any other components if needed
                if (newAnimal == null) {
                    JOptionPane.showMessageDialog(this, "Failed to create the animal. Please check your inputs.", "Creation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Add the new animal to the animals list
                animals.add(newAnimal);
                animals2.add(newAnimal);
                arr[numA]=newAnimal;


                setVisible(false); // Hide dialog

            } catch (InvalidCompetitionTypeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Selection", JOptionPane.ERROR_MESSAGE);
            }

        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(400, 400));
        pack();
        setLocationRelativeTo(parent);
    }


    //create a animal according to selected type
    /**
     * Creates a new {@code Animal} object based on the selected animal subtype and other input parameters.
     *
     * @param point          The starting point of the animal in the competition.
     * @param selectedSubType The subtype of the animal to be created.
     * @param name           The name of the animal.
     * @param speed          The speed of the animal.
     * @param maxEnergy      The maximum energy of the animal.
     * @param energyPerMeter The energy consumption per meter of the animal.
     * @param path           The path to the animal's image file.
     * @param category       The competition category for the animal.
     * @return               A new {@code Animal} object corresponding to the selected subtype.
     */
    private Animal createNewAnimal(Point point, String selectedSubType, String name, Double speed, int maxEnergy, int energyPerMeter, String path, String category) {
        Animal animal = null;

        switch (selectedSubType) {
            case "Dog1":
            case "Dog2":
            case "Dog3":
            case "Dog4":
            case "Dog5":
            case "Dog6":
                animal = new Dog(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
            case "Cat1":
            case "Cat2":
                animal = new Cat(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
            case "Snake1":
            case "Snake2":
            case "Snake3":
                try {
                    animal = new Snake(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Max Speed", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "Alligator1":
            case "Alligator2":
            case "Alligator3":
                try {
                    animal = new Alligator(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Max Speed", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "Dolphin1":
            case "Dolphin2":
            case "Dolphin3":
                animal = new Dolphin(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
            case "Whale1":
            case "Whale2":
                animal = new Whale(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
            case "Eagle1":
            case "Eagle2":
            case "Eagle3":
                animal = new Eagle(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
            case "Pigeon":
                animal = new Pigeon(point, name, speed, maxEnergy, energyPerMeter, path, competitionPanel, category);
                break;
        }
        return animal;
    }

    /**
     * Populates the {@code animalSubTypeComboBox} with animal sub-types based on the selected animal type.
     *
     * @param animalSubTypeComboBox The {@code JComboBox} to populate with sub-types.
     * @param animalType            The selected type of animal.
     */
    private void populateAnimalSubTypes(JComboBox<String> animalSubTypeComboBox, String animalType) {
        switch (animalType) {
            case "Dog":
                animalSubTypeComboBox.addItem("Dog1");
                animalSubTypeComboBox.addItem("Dog2");
                animalSubTypeComboBox.addItem("Dog3");
                animalSubTypeComboBox.addItem("Dog4");
                animalSubTypeComboBox.addItem("Dog5");
                animalSubTypeComboBox.addItem("Dog6");
                break;
            case "Cat":
                animalSubTypeComboBox.addItem("Cat1");
                animalSubTypeComboBox.addItem("Cat2");
                break;
            case "Snake":
                animalSubTypeComboBox.addItem("Snake1");
                animalSubTypeComboBox.addItem("Snake2");
                animalSubTypeComboBox.addItem("Snake3");
                break;
            case "Alligator":
                animalSubTypeComboBox.addItem("Alligator1");
                animalSubTypeComboBox.addItem("Alligator2");
                animalSubTypeComboBox.addItem("Alligator3");
                break;
            case "Dolphin":
                animalSubTypeComboBox.addItem("Dolphin1");
                animalSubTypeComboBox.addItem("Dolphin2");
                animalSubTypeComboBox.addItem("Dolphin3");
                break;
            case "Whale":
                animalSubTypeComboBox.addItem("Whale1");
                animalSubTypeComboBox.addItem("Whale2");
                break;
            case "Eagle":
                animalSubTypeComboBox.addItem("Eagle1");
                animalSubTypeComboBox.addItem("Eagle2");
                animalSubTypeComboBox.addItem("Eagle3");
                break;
            case "Pigeon":
                animalSubTypeComboBox.addItem("Pigeon");
                break;
        }
    }

    /**
     * Checks if the selected animal type is compatible with the specified competition type.
     *
     * @param competitionType The type of competition (e.g., Terrestrial, Air, Water).
     * @param animalType      The type of animal to be checked.
     * @throws InvalidCompetitionTypeException If the animal type is not suitable for the given competition type.
     */
    private void checkCompatibility(String competitionType, String animalType) throws InvalidCompetitionTypeException {
        if (competitionType.equals("Terrestrial")) {
            if (!(animalType.startsWith("Dog") || animalType.equals("Cat") || animalType.equals("Snake") || animalType.equals("Alligator"))) {
                throw new InvalidCompetitionTypeException("Animal type is not suitable for Terrestrial competition.");
            }
        } else if (competitionType.equals("Air")) {
            if (!(animalType.equals("Eagle") || animalType.equals("Pigeon"))) {
                throw new InvalidCompetitionTypeException("Animal type is not suitable for Air competition.");
            }
        } else if (competitionType.equals("Water")) {
            if (!(animalType.equals("Dolphin") || animalType.equals("Whale") || animalType.equals("Alligator"))) {
                throw new InvalidCompetitionTypeException("Animal type is not suitable for Water competition.");
            }
        }
    }

    /**
     * Gets the newly created animal after the dialog has been confirmed.
     *
     * @return The newly created {@code Animal} object.
     */
    public Animal getNewAnimal() {
        return newAnimal;
    }
}