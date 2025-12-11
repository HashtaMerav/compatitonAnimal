package Graphics;

import Animals.Animal;
import MyThreads.RegularTournament;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

import static Graphics.AddCompetitionDialog.getSelectedCompetitionType;

/**
 * A dialog for adding a regular competition type.
 * This dialog allows the user to manage animals and start the competition.
 */
public class AddRegularDialog extends JDialog implements ActionListener {
    private ArrayList<ArrayList<Animal[]>> animalsInGroups;
    private ArrayList<Animal> animals1;
    private ArrayList<Animal> animals2;

    private volatile ArrayList<Animal[]> myAnimalCompetition;
    private JButton start;
    private CompetitionPanel pan;
    private String[] column;
    private JButton btnAddAnimal;
    private JPanel centerPanel;
    private JFrame parent;
    JTable jt;

    /**
     * Constructs a new {@code AddRegularDialog} instance.
     *
     * @param parent The parent frame of this dialog.
     * @param pan The competition panel.
     * @param animals1 List of animals for competition.
     * @param animals2 Another list of animals for competition.
     * @param animalsInGroups List of animal groups.
     */
    public AddRegularDialog(JFrame parent, CompetitionPanel pan, ArrayList<Animal> animals1, ArrayList<Animal> animals2, ArrayList<ArrayList<Animal[]>> animalsInGroups) {
        super(parent, "Add Regular Competition", true);
        this.setLayout(new BorderLayout());
        this.animalsInGroups = animalsInGroups != null ? animalsInGroups : new ArrayList<>();
        this.pan = pan;
        this.parent = parent;
        this.animals1 = animals1;
        this.animals2 = animals2;
        this.myAnimalCompetition = new ArrayList<>();

        // Setup start and add animal buttons
        this.start = new JButton("Start");
        this.start.setFont(new Font("David", Font.BOLD, 20));
        this.start.addActionListener(this);

        this.btnAddAnimal = new JButton("Add Animal");
        this.btnAddAnimal.setFont(new Font("David", Font.BOLD, 20));
        this.btnAddAnimal.addActionListener(this);

        // Panel for buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(this.start);
        buttonPanel.add(this.btnAddAnimal);

        // Center panel for displaying animal table
        this.centerPanel = new JPanel();
        this.add(this.centerPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);

        // Set dialog size and visibility
        this.setSize(1200, 500);
        this.setLocationRelativeTo(parent);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btnAddAnimal) {
            // Create a new array with size 1
            Animal[] newAnimalGroup = new Animal[1];

            this.myAnimalCompetition.add(newAnimalGroup);
            AddAnimalDialog addAnimalDialog = new AddAnimalDialog(this.parent, this.pan, this.animals1, this.animals2, newAnimalGroup,0);
            addAnimalDialog.setVisible(true);

            // Update the table to show the new animal
            updateAnimalTable();
        }

        if (e.getSource() == this.start) {
            if (this.myAnimalCompetition.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sorry, there are no animals in the competition.");
                return;
            }

            // Check if all groups have animals
            boolean allGroupsHaveAnimals = this.myAnimalCompetition.stream().allMatch(group -> group.length > 0 && group[0] != null);

            if (!allGroupsHaveAnimals) {
                JOptionPane.showMessageDialog(this, "Some groups are missing animals. Please add animals to all groups.");
                return;
            }

            // Check if all animals have been fed
            boolean allAnimalsFed = checkAllAnimalsFed();

            if (!allAnimalsFed) {
                JOptionPane.showMessageDialog(this, "Not all animals have been fed. Please feed all animals before starting the competition.");
                return;
            }

            this.animalsInGroups.add(this.myAnimalCompetition);

            // Initialize distance based on competition type
            String competitionType = getSelectedCompetitionType();
            double num;
            if ("Terrestrial".equals(competitionType)) {
                num = 5050;
            } else if ("Water".equals(competitionType) || "Air".equals(competitionType)) {
                num = 1500;
            } else {
                JOptionPane.showMessageDialog(this, "Invalid competition type. Please select a valid type.");
                return;
            }

            try {
                // Iterate over each array in the list
                for (Animal[] animalArray : myAnimalCompetition) {
                    if (animalArray != null) {
                        // Iterate over each animal in the array
                        for (Animal animal : animalArray) {
                            if (animal != null) {
                                System.out.println(animal);
                            }
                        }
                    }
                }

                RegularTournament tournament = new RegularTournament(num);
                tournament.setup(this.myAnimalCompetition);

                this.pan.setAnimalsInGroups(this.animalsInGroups);

                // Close the dialog after starting the competition
                this.dispose();

                // Optional: Show a message that the competition has started
                JOptionPane.showMessageDialog(this, "The competition has started!");
                repaint();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "An error occurred while setting up the tournament: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    /**
     * Updates the table displaying the animals in the competition.
     */
    public void updateAnimalTable() {
        this.centerPanel.removeAll();
        if (this.myAnimalCompetition.isEmpty()) {
            return;
        }

        int numGroups = this.myAnimalCompetition.size();
        int numColumns = numGroups; // One column per group

        // Prepare the data array
        String[][] data = new String[2][numColumns];
        this.column = new String[numColumns];

        // Column headers
        for (int i = 0; i < numColumns; i++) {
            this.column[i] = "Group " + (i + 1);
        }

        // Fill the data array
        for (int groupIndex = 0; groupIndex < numGroups; groupIndex++) {
            Animal[] animalGroup = this.myAnimalCompetition.get(groupIndex);
            StringBuilder animalNames = new StringBuilder();

            for (Animal animal : animalGroup) {
                if (animal != null) {
                    animalNames.append(animal.getAnimaleName()).append(", ");
                }
            }

            if (animalNames.length() > 0) {
                animalNames.setLength(animalNames.length() - 2); // Remove trailing comma
            }

            // Set animal names in the first row
            data[0][groupIndex] = animalNames.toString();

            // Set the EAT button in the second row
            data[1][groupIndex] = "EAT"; // Placeholder for EAT button
        }

        // Create a table with buttons
        jt = new JTable(data, this.column) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only the second row (EAT button row) is editable
                return row == 1;
            }
        };

        jt.setDefaultRenderer(Object.class, new ButtonRenderer());
        jt.setDefaultEditor(Object.class, new ButtonEditor(new JCheckBox(), this));

        jt.setGridColor(Color.BLACK);
        jt.setFont(new Font("David", Font.PLAIN, 14));
        JTableHeader tbh = jt.getTableHeader();
        tbh.setBackground(new Color(250, 200, 200));
        tbh.setFont(new Font("David", Font.BOLD, 16));

        JScrollPane sp = new JScrollPane(jt);
        sp.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        this.centerPanel.setLayout(new BorderLayout());
        this.centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.centerPanel.add(sp, BorderLayout.CENTER);
        this.centerPanel.repaint();
        this.centerPanel.revalidate();
    }

    /**
     * Checks if all animals in all groups have been fed.
     *
     * @return True if all animals are fed, false otherwise.
     */
    private boolean checkAllAnimalsFed() {
        for (Animal[] group : myAnimalCompetition) {
            for (Animal animal : group) {
                if (animal != null && animal.getEnergy() == 0) {
                    // Assuming that energy 0 means the animal has not been fed
                    return false;
                }
            }
        }
        return true;
    }

    public ArrayList<Animal[]> getMyAnimalCompetition() {
        return myAnimalCompetition;
    }

    /**
     * Simulates feeding an animal by setting its energy.
     *
     * @param animal The animal to eat.
     * @param energy The amount of energy to set.
     */
    private void feedAnimal(Animal animal, int energy) {
        if (animal != null) {
            animal.eat(energy);
            // Optionally, you can add more logic here to handle different energy levels or effects
        }
    }

    /**
     * Handles the action of feeding animals when the "EAT" button is clicked.
     */
    private class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private final JDialog dialog;

        public ButtonEditor(JCheckBox checkBox, JDialog dialog) {
            super(checkBox);
            this.dialog = dialog;
            this.button = new JButton();
            this.button.setOpaque(true);
            this.button.setFont(new Font("David", Font.BOLD, 14));
            this.button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int row = jt.getSelectedRow();
                    int col = jt.getSelectedColumn();
                    if (row == 1 && col >= 0) {
                        Animal[] animals = myAnimalCompetition.get(col);
                        if (animals.length > 0) {
                            Animal animal = animals[0];
                            // Prompt for energy input
                            String energyStr = JOptionPane.showInputDialog(dialog, "Enter energy amount for " + animal.getAnimaleName() + ":");
                            if (energyStr != null && !energyStr.trim().isEmpty()) {
                                try {
                                    int energy = Integer.parseInt(energyStr.trim());
                                    feedAnimal(animal, energy);
                                    updateAnimalTable(); // Update table after feeding
                                } catch (NumberFormatException ex) {
                                    JOptionPane.showMessageDialog(dialog, "Invalid energy amount. Please enter a valid number.");
                                }
                            }
                        }
                    }
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            button.setText((value == null) ? "EAT" : value.toString());
            return button;
        }
    }

    /**
     * Renderer for the EAT button in the table.
     */
    private class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setFont(new Font("David", Font.BOLD, 14));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "EAT" : value.toString());
            setBackground(isSelected ? Color.LIGHT_GRAY : Color.WHITE);
            return this;
        }
    }
}