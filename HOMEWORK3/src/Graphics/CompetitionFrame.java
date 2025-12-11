package Graphics;

import MyThreads.Referee;
import MyThreads.Scores;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.Map;

/**
 * The main frame for the competition application.
 * This frame includes a menu bar with options for exiting the application and viewing help information,
 * as well as panels for displaying competition-related content and animal images.
 */
public class CompetitionFrame extends JFrame {

    /**
     * The main method to launch the competition application.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {

        // Create the main frame
        JFrame frame = new JFrame("Competition");

        // Create the menu bar
        JMenuBar menubar = new JMenuBar();
        JMenu file_menu = new JMenu("File");
        JMenu help_menu = new JMenu("Help");
        JMenuItem exit_item = new JMenuItem("Exit");
        JMenuItem help_item = new JMenuItem("Help");

        // Add menus and menu items to the menu bar
        frame.setJMenuBar(menubar);
        menubar.add(file_menu);
        menubar.add(help_menu);
        file_menu.add(exit_item);
        help_menu.add(help_item);



        // Add action listener for the exit menu item
        exit_item.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Add action listener for the help menu item
        help_item.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Home Work 2 GUI", "Message", JOptionPane.INFORMATION_MESSAGE);
            }

        });


        // Create a label for displaying the animal image
        JLabel animalImageLabel = new JLabel();
        animalImageLabel.setBounds(0, 0, 100, 100); // Set bounds for the label

        // Create a new panel to hold animal images
        JPanel animalImagePanel = new JPanel();
        animalImagePanel.setLayout(new FlowLayout()); // Arrange images horizontally

        // Create the competition panel
        CompetitionPanel competitionPanel = new CompetitionPanel(frame);

        // Add the competition panel to the frame
        frame.add(competitionPanel);

        // Set default close operation and frame properties
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Make the frame visible
        frame.setVisible(true);
    }


}
