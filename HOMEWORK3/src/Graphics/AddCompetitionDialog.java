package Graphics;

import Animals.Animal;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * A dialog for adding a new competition type.
 * This dialog allows the user to select a competition type and stores the selected type.
 */
public class AddCompetitionDialog extends JDialog {
    private static String selectedCompetitionType="Terrestrial"; //
    private static String selectedCompetitionRegularOrCourier ; //

    private volatile ArrayList<ArrayList<Animal[]>> animalsInGroups;

    /**
     * Constructs a new {@code AddCompetitionDialog} instance.
     *
     * @param parent The parent frame of this dialog.
     */
    public AddCompetitionDialog(JFrame parent, CompetitionPanel pan, ArrayList<Animal> animals1, ArrayList<Animal> animals2,ArrayList<ArrayList<Animal[]>> animalsInGroups) {
        super(parent, "Add Competition", true);
        setLayout(new BorderLayout());
        this.animalsInGroups=animalsInGroups;

        // Create a panel with a FlowLayout
        JPanel panel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Select competition type:");
        panel.add(label);

        // Options for competition types
        String[] options = {"Terrestrial", "Water", "Air"};
        JComboBox<String> comboBox = new JComboBox<>(options);
        panel.add(comboBox);

        // Buttons for competition types
        JButton regularButton = new JButton("Regular Competition");
        regularButton.addActionListener(e -> {
            selectedCompetitionType = (String) comboBox.getSelectedItem();
            System.out.println("Selected competition type: " + selectedCompetitionType);
            selectedCompetitionRegularOrCourier = "Regular";
            AddRegularDialog addRegularDialog=new AddRegularDialog(parent,pan,animals1,animals2,this.animalsInGroups);
            addRegularDialog.setVisible(true);
            System.out.println("Selected competition type: Regular");
            dispose(); // Close the dialog

        });

        JButton relayButton = new JButton("Courier Competition");
        relayButton.addActionListener(e -> {
            selectedCompetitionType = (String) comboBox.getSelectedItem();
            System.out.println("Selected competition type: " + selectedCompetitionType);
            selectedCompetitionRegularOrCourier = "Courier";
            System.out.println("Selected competition type: Courier");
            AddCourierDialog addCourierDialog=new AddCourierDialog(parent,pan,animals1,animals2,this.animalsInGroups);
            addCourierDialog.setVisible(true);
            dispose(); // Close the dialog
        });

        // Button panel for the competition buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(regularButton);
        buttonPanel.add(relayButton);
        add(buttonPanel, BorderLayout.SOUTH);
        add(panel, BorderLayout.CENTER);

        // Set dialog size and location
        setSize(350, 200);
        setLocationRelativeTo(parent);

    }

    /**
     * Returns the selected competition type.
     *
     * @return The selected competition type.
     */
    public static String getSelectedCompetitionType() {
        return selectedCompetitionType;
    }
    public static String getSelectedCompetitionRegularOrCourier() {
        return selectedCompetitionRegularOrCourier;
    }

}
