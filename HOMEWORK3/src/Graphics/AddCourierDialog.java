package Graphics;

import Animals.Animal;
import MyThreads.CourierTournament;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.JTableHeader;

import static Graphics.AddCompetitionDialog.getSelectedCompetitionType;

public class AddCourierDialog extends JDialog implements ActionListener {
    private ArrayList<ArrayList<Animal[]>> animalsInGroups;
    private ArrayList<Animal> animals1;
    private ArrayList<Animal> animals2;

    private volatile ArrayList<Animal[]> myAnimalCompetition;
    private JButton start;
    private CompetitionPanel pan;
    private String[] column;
    private JButton btmAddGroup;
    private JPanel centerPanel;
    private JFrame parent;
    private JTable jt;

    public AddCourierDialog(JFrame parent, CompetitionPanel pan, ArrayList<Animal> animals1, ArrayList<Animal> animals2, ArrayList<ArrayList<Animal[]>> animalsInGroups) {
        super(parent, "Add Courier Competition", true);
        this.setLayout(new BorderLayout());
        this.animalsInGroups = animalsInGroups != null ? animalsInGroups : new ArrayList<>();
        this.pan = pan;
        this.parent = parent;
        this.animals1 = animals1;
        this.animals2 = animals2;
        this.myAnimalCompetition = new ArrayList<>();

        // Setup start and add group buttons
        this.start = new JButton("Start");
        this.start.setFont(new Font("David", Font.BOLD, 20));
        this.start.addActionListener(this);

        this.btmAddGroup = new JButton("Add Group");
        this.btmAddGroup.setFont(new Font("David", Font.BOLD, 20));
        this.btmAddGroup.addActionListener(this);

        // Panel for buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(this.start);
        buttonPanel.add(this.btmAddGroup);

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
        if (e.getSource() == this.btmAddGroup) {
            // Open dialog for adding a new group
            String numAnimalsStr = JOptionPane.showInputDialog(this, "Enter number of animals in the group (2-3):");
            int numAnimals;
            try {
                numAnimals = Integer.parseInt(numAnimalsStr.trim());
                if (numAnimals < 2 || numAnimals > 3) {
                    JOptionPane.showMessageDialog(this, "Group must have 2 or 3 animals.");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number. Please enter a valid number.");
                return;
            }

            // Create a new array for the group
            Animal[] newAnimalGroup = new Animal[numAnimals];
            this.myAnimalCompetition.add(newAnimalGroup);

            // Open AddAnimalDialog for each animal in the group
            for (int i = 0; i < numAnimals; i++) {
                AddAnimalDialog addAnimalDialog = new AddAnimalDialog(this.parent, this.pan, this.animals1, this.animals2, newAnimalGroup, i);
                addAnimalDialog.setModal(true);
                addAnimalDialog.setVisible(true);
            }

            // Update the table to show the new group of animals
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
                num = 1508;
            } else {
                JOptionPane.showMessageDialog(this, "Invalid competition type. Please select a valid type.");
                return;
            }

            CourierTournament c = new CourierTournament(num);
            c.setup(this.myAnimalCompetition);
            this.pan.setAnimalsInGroups(this.animalsInGroups);

            // Close the dialog after starting the competition
            this.dispose();
            JOptionPane.showMessageDialog(this, "The competition has started!");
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
        int maxAnimalsInGroup = this.myAnimalCompetition.stream()
                .mapToInt(arr -> arr.length)
                .max()
                .orElse(0);

        // Prepare the data array
        String[][] data = new String[maxAnimalsInGroup][numGroups]; // Columns for each group
        this.column = new String[numGroups];

        // Set column headers for each group
        for (int groupIndex = 0; groupIndex < numGroups; groupIndex++) {
            this.column[groupIndex] = "Group " + (groupIndex + 1);
        }

        // Fill the data array
        for (int rowIndex = 0; rowIndex < maxAnimalsInGroup; rowIndex++) {
            // Fill each group column with animals
            for (int groupIndex = 0; groupIndex < numGroups; groupIndex++) {
                Animal[] animalGroup = this.myAnimalCompetition.get(groupIndex);
                if (rowIndex < animalGroup.length && animalGroup[rowIndex] != null) {
                    data[rowIndex][groupIndex] = animalGroup[rowIndex].getAnimaleName();
                } else {
                    data[rowIndex][groupIndex] = "";
                }
            }
        }

        // Create a new JTable with the updated data
        jt = new JTable(data, this.column);

        jt.setGridColor(Color.BLACK);
        jt.setFont(new Font("David", Font.PLAIN, 14));
        JTableHeader tbh = jt.getTableHeader();
        tbh.setBackground(new Color(250, 200, 200));
        tbh.setFont(new Font("David", Font.BOLD, 16));

        JScrollPane sp = new JScrollPane(jt);
        sp.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add the JScrollPane containing the table to the center panel
        this.centerPanel.setLayout(new BorderLayout());
        this.centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.centerPanel.add(sp, BorderLayout.CENTER);

        // Create a panel for the EAT buttons and add them below each group
        JPanel eatButtonPanel = new JPanel(new GridLayout(1, numGroups));
        for (int groupIndex = 0; groupIndex < numGroups; groupIndex++) {
            JButton eatButton = new JButton("EAT");
            int finalGroupIndex = groupIndex; // For use in the action listener
            eatButton.addActionListener(e -> {
                String energyStr = JOptionPane.showInputDialog(this, "Enter energy amount for Group " + (finalGroupIndex + 1) + ":");
                try {
                    int energy = Integer.parseInt(energyStr.trim());
                    for (Animal animal : this.myAnimalCompetition.get(finalGroupIndex)) {
                        if (animal != null) {

                            animal.eat(energy); // Assuming eat method adds the energy to the animal
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid energy amount. Please enter a valid number.");
                }
            });
            eatButtonPanel.add(eatButton);
        }

        this.centerPanel.add(eatButtonPanel, BorderLayout.SOUTH);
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
}
