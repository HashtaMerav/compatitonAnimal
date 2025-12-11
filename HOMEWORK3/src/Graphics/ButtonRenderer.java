package Graphics;

import Animals.Animal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.TableCellRenderer;

/**
 * ButtonRenderer is a custom TableCellRenderer used for rendering buttons in a JTable cell.
 * It provides a styled button with specific colors and font for table cells.
 */
class ButtonRenderer extends JButton implements TableCellRenderer {

    /**
     * Constructs a ButtonRenderer with default properties.
     */
    public ButtonRenderer() {
        setOpaque(true);
        setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for emphasis
        setForeground(Color.WHITE); // White text
    }

    /**
     * Prepares the button component for rendering in the table cell.
     *
     * @param table       the JTable that is asking the renderer to draw
     * @param value       the value to assign to the cell at (row, column)
     * @param isSelected  true if the cell is selected
     * @param hasFocus    true if the cell has focus
     * @param row         the row index of the cell being rendered
     * @param column      the column index of the cell being rendered
     * @return the component used for rendering
     */
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "Feed" : value.toString()); // Explicitly show "Feed"
        setBackground(new Color(135, 206, 250)); // Light blue background color
        setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); // Blue border
        if (isSelected) {
            setBackground(new Color(255, 165, 0)); // Bright orange when selected
        } else {
            setBackground(new Color(135, 206, 250)); // Default light blue
        }
        return this;
    }
}

/**
 * ButtonEditor is a custom DefaultCellEditor used for editing button cells in a JTable.
 * It handles button clicks and interactions for feeding animals.
 */
class ButtonEditor extends DefaultCellEditor {
    private JButton button;
    private String label;
    private boolean isPushed;
    private AddRegularDialog dialog;
    private int row;

    /**
     * Constructs a ButtonEditor with a JCheckBox and an AddRegularDialog.
     *
     * @param checkBox the check box to use for cell editing
     * @param dialog   the dialog containing the animal competition
     */
    public ButtonEditor(JCheckBox checkBox, AddRegularDialog dialog) {
        super(checkBox);
        this.dialog = dialog;
        button = new JButton();
        button.setOpaque(true);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for emphasis
        button.setForeground(Color.WHITE); // White text
        button.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); // Blue border
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fireEditingStopped();
            }
        });
    }

    /**
     * Prepares the button component for editing in the table cell.
     *
     * @param table       the JTable that is asking the editor to draw
     * @param value       the value to assign to the cell at (row, column)
     * @param isSelected  true if the cell is selected
     * @param row         the row index of the cell being edited
     * @param column      the column index of the cell being edited
     * @return the component used for editing
     */
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        this.row = row;
        label = (value == null) ? "Feed" : value.toString(); // Explicitly show "Feed"
        button.setText(label);
        if (isSelected) {
            button.setBackground(new Color(255, 165, 0)); // Bright orange when selected
        } else {
            button.setBackground(new Color(135, 206, 250)); // Default light blue
        }
        isPushed = true;
        return button;
    }

    /**
     * Returns the cell editor value.
     *
     * @return the value contained in the cell
     */
    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            // Access myAnimalCompetition using the getter method
            Animal[] animalGroup = dialog.getMyAnimalCompetition().get(row);
            if (animalGroup.length > 0 && animalGroup[0] != null) {
                Animal lastAnimal = animalGroup[0];
                String input = JOptionPane.showInputDialog(dialog, "Enter the amount of energy to feed:");
                try {
                    int energy = Integer.parseInt(input);
                    lastAnimal.eat(energy); // Call the eat method
                    // Calculate distance based on the energy added
                    int distance = (int) ((energy / (double) lastAnimal.getEnergyPerMeter()) * lastAnimal.getSpeed());
                    lastAnimal.setTotalDistance(distance); // Store the distance
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Invalid input, please enter a number.");
                }
            }
        }
        isPushed = false;
        return label;
    }

    /**
     * Stops cell editing and updates the cell value.
     *
     * @return true if editing was stopped successfully
     */
    @Override
    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    @Override
    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}
