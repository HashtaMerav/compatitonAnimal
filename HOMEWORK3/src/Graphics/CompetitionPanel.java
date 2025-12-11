package Graphics;

import Animals.Animal;
import Mobility.Point;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/**
 * CompetitionPanel is a JPanel that manages the graphical interface for animal competitions.
 * It provides buttons for adding competitions, adding animals, clearing animals, feeding animals,
 * displaying animal information, and exiting the application.
 */
public class CompetitionPanel extends JPanel {
    private static int animalCount = 0; // Tracks the number of animals added

    private static ArrayList<Animal> animalsExistList = new ArrayList<>(); // Static list of existing animals
    private static ArrayList<Animal> animalsAllList = new ArrayList<>(); // Static list of all animals
    private  static ArrayList<ArrayList<Animal[]>> animalsInGroups = null;

    Animal[] arr=null;
    Image background;

    /**
     * Constructs a CompetitionPanel.
     *
     * @param frame the parent JFrame
     */
    public CompetitionPanel(JFrame frame) {
        try {
            background = ImageIO.read(new File("src/Images/competitionBackground.png"));
        } catch (IOException e) {
            System.out.println("Cannot load image: " + e.getMessage());
        }
        animalsExistList = new ArrayList<>(); // Initialize the list
        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5)); // 1 row, 5 columns

        JButton addCompetitionButton = new JButton("Add Competition");
        addCompetitionButton.setPreferredSize(new Dimension(0, 50)); // height setting
        addCompetitionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddCompetitionDialog addCompetitionDialog = new AddCompetitionDialog(frame,CompetitionPanel.this,animalsExistList, animalsAllList,animalsInGroups);
                addCompetitionDialog.setVisible(true);
                setAnimalsInGroups(animalsInGroups);
            }
        });


        JButton clearButton = new JButton("Clear");
        clearButton.setPreferredSize(new Dimension(0, 50));
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearLastAnimal();
            }
        });

        JButton eatButton = new JButton("Eat");
        eatButton.setPreferredSize(new Dimension(0, 50));
        eatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eatOfAnimal();
            }
        });

        JButton infoButton = new JButton("Info");
        infoButton.setPreferredSize(new Dimension(0, 50));
        infoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayAnimalsInfo(animalsAllList);
            }
        });

        JButton exitButton = new JButton("Exit");
        exitButton.setPreferredSize(new Dimension(0, 50));
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        JButton scoresButton = new JButton("Scores");
        scoresButton.setPreferredSize(new Dimension(0, 50));
        scoresButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showScores();
            }
        });

        // Adding buttons to the button panel
        buttonPanel.add(addCompetitionButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(eatButton);
        buttonPanel.add(infoButton);
        buttonPanel.add(scoresButton);
        buttonPanel.add(exitButton);

        this.add(buttonPanel, BorderLayout.SOUTH);

    }

    /**
     * Displays the information of the animals in a table.
     *
     * @param animalsExistList the list of animals to display
     */
    public void displayAnimalsInfo(ArrayList<Animal> animalsExistList) {
        String[] columnNames = {"Animal", "Category", "Type", "Speed", "Energy Amount", "Distance", "Energy Consumption"};
        Object[][] data = new Object[animalsExistList.size()][7];

        for (int i = 0; i < animalsExistList.size(); i++) {
            Animal animal = animalsExistList.get(i);
            data[i][0] = animal.getAnimaleName();
            data[i][1] = animal.getCategory();
            data[i][2] = animal.getClass().getSimpleName();
            data[i][3] = animal.getSpeed();
            data[i][4] = animal.getEnergy();
            data[i][5] = animal.getTotalDistance();
            data[i][6] = animal.getEnergyConsumption();
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        // Create a dialog to display the table
        JDialog dialog = new JDialog();
        dialog.setTitle("Animal Info");
        dialog.getContentPane().add(scrollPane, BorderLayout.CENTER);
        dialog.pack(); // Adjust the dialog size to fit the table
        dialog.setSize(1000, 300);
        dialog.setLocationRelativeTo(null); // Center the dialog on the screen
        dialog.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null) {
            g.drawImage(background, 0, 0, 1950, 900, this);
        }

            System.out.println("i come");

            for (Animal animal : animalsExistList) {
                if (animal != null) {
                    animal.drawObject(g);
                }
            }

    }

    /**
     * Adds energy to the last animal in the list and moves it according to the energy added.
     */
    public void eatOfAnimal() {
        if (animalsExistList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No animals available.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Animal lastAnimal = animalsExistList.get(animalsExistList.size() - 1);

        JDialog dialog = new JDialog();
        dialog.setTitle("Adding energy to the animal");

        JLabel label = new JLabel("Enter energy amount:");
        JTextField energyField = new JTextField(10);

        JButton addButton = new JButton("Add Energy");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int energyToAdd = Integer.parseInt(energyField.getText());
                    int currentX = lastAnimal.getLocation().getX();
                    int currentY = lastAnimal.getLocation().getY();
                    int distance = (int) ((energyToAdd / (double) lastAnimal.getEnergyPerMeter()) * lastAnimal.getSpeed());

                    if (lastAnimal.eat(energyToAdd)) {
                        JOptionPane.showMessageDialog(dialog, "Energy added successfully.");
                        Animal.Orientation orientation;
                        Point newPoint;
                        int panelWidth = 1800;
                        switch (lastAnimal.getCategory()) {
                            case "Terrestrial":
                                int panelHeight = 800;
                                switch (lastAnimal.getOrien()) {
                                    case EAST: // East
                                        currentX += distance;
                                        if (currentX >= panelWidth) {
                                            currentX = panelWidth;
                                            orientation = Animal.Orientation.SOUTH;
                                            lastAnimal.setOrien(orientation); // Change direction to South
                                        }
                                        break;
                                    case SOUTH: // South
                                        currentY += distance;
                                        if (currentY >= panelHeight) {
                                            currentY = panelHeight;
                                            orientation = Animal.Orientation.WEST;
                                            lastAnimal.setOrien(orientation); // Change direction to South                                        }
                                        }
                                        break;
                                    case WEST: // West
                                        currentX -= distance;
                                        if (currentX <= 0) {
                                            currentX = 0;
                                            orientation = Animal.Orientation.NORTH;
                                            lastAnimal.setOrien(orientation); // Change direction to South                                        }
                                        }
                                        break;
                                    case NORTH: // North
                                        currentY -= distance;
                                        if (currentY <= 0) {
                                            currentY = 0;
                                            orientation = Animal.Orientation.EAST;
                                            lastAnimal.setOrien(orientation); // Change direction to South
                                            JOptionPane.showMessageDialog(dialog, "You are finish competition.", "finish", JOptionPane.ERROR_MESSAGE);

                                        }
                                        break;
                                }
                                break;

                            case "Water":
                            case "Air":
                                int maxX = 1700;
                                currentX += distance;
                                if (currentX >= maxX) {
                                    currentX = maxX;
                                }

                                break;
                        }
                        newPoint = new Point(currentX, currentY);
                        lastAnimal.move(newPoint);

                        repaint();

                    } else {
                        JOptionPane.showMessageDialog(dialog, "Failed to add energy. The amount may be too large or invalid.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    dialog.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel panel = new JPanel();
        panel.add(label);
        panel.add(energyField);
        panel.add(addButton);

        dialog.getContentPane().add(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);


    }

    private void clearLastAnimal() {
        if (!animalsExistList.isEmpty()) {
            animalsExistList.remove(animalsExistList.size() - 1);
            repaint(); // Refresh the panel to remove the animal
        } else {
            JOptionPane.showMessageDialog(this, "No animals to remove.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void setAnimalsInGroups(ArrayList<ArrayList<Animal[]>> animalsInGroups) {
        this.animalsInGroups = animalsInGroups;
        repaint();

    }

    public ArrayList<ArrayList<Animal[]>> getAnimalsInGroups() {
        return animalsInGroups;
    }
    private void showScores() {
        ArrayList<Animal> animalsScore = new ArrayList<>();

        // Ensure that animalsInGroups is not null
        if (animalsExistList != null) {
            // Iterate over each group of animals
            for (Animal animal : animalsExistList) {
                if (animal != null) {
                    animalsScore.add(animal);
                }
            }
        }

        // Sort the animals by finish time (earliest first)
        animalsScore.sort((a1, a2) -> {
            if (a1.getDate() == null) return 1;
            if (a2.getDate() == null) return -1;
            return a1.getDate().compareTo(a2.getDate());
        });

        // Prepare data for display in the table
        String[] columnNames = {"Animal Name", "Finish Time"};
        Object[][] data = new Object[animalsScore.size()][2];

        for (int i = 0; i < animalsScore.size(); i++) {
            Animal animal = animalsScore.get(i);
            data[i][0] = animal.getAnimaleName();
            data[i][1] = formatDate(animal.getDate());
        }

        JTable table = new JTable(data, columnNames);
        table.setFillsViewportHeight(true);
        table.setRowHeight(30);

        JTableHeader header = table.getTableHeader();
        header.setBackground(UIManager.getColor("Button.background"));
        header.setForeground(UIManager.getColor("Button.foreground"));
        header.setFont(new Font("Calibri", Font.BOLD, 14));
        header.setBorder(UIManager.getBorder("Button.border"));

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setFont(new Font("Calibri", Font.PLAIN, 12));
                setHorizontalAlignment(CENTER);

                // Highlight the row with the earliest finish time
                if (row == 0) { // Assuming the first row has the earliest finish time
                    c.setBackground(new Color(255, 223, 186)); // Light orange background for highlight
                } else {
                    c.setBackground(Color.WHITE); // Default background
                }
                return c;
            }
        };
        table.setDefaultRenderer(Object.class, cellRenderer);

        JScrollPane scrollPane = new JScrollPane(table);

        JFrame scoresFrame = new JFrame("Scores");
        scoresFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        scoresFrame.setSize(600, 300);
        scoresFrame.add(scrollPane);
        scoresFrame.setLocationRelativeTo(null);
        scoresFrame.setVisible(true);
    }

    /**
     * Formats a Date object into a readable string.
     *
     * @param date the date to format
     * @return formatted date string
     */
    private String formatDate(Date date) {
        if (date == null) {
            return "N/A";
        }
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formatter.format(date);
    }



}