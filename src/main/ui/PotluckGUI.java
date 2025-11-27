package ui;

import javax.swing.*;

import model.potluck.EventLog;
import model.potluck.Potluck;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport

// Represents the welcome page with options to create new potluck or load previously created potluck
public class PotluckGUI extends JFrame {
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/potluck.json";

    private Potluck potluck;

    // EFFECTS: contructs the GUI for potluckpal with a splashscreen, welcome page,
    // and screen switches
    public PotluckGUI() {
        super("PotluckPal");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        Window window = splashScreen();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        window.dispose();

        showWelcomeScreen();

        setVisible(true);
    }

    public static void main(String[] args) {
        new PotluckGUI();
    }

    // Splash screen references:
    // https://github.com/clairez308/RecipeHub.git
    // MODIFIES: this
    // EFFECTS: creates a splash screen when PotluckPal is opened;
    private Window splashScreen() {
        JWindow window = new JWindow();
        window.getContentPane().add(
                new JLabel(new ImageIcon("./data/splashScreen.png")));
        window.setBackground(new java.awt.Color(253, 241, 247, 0));

        int width = 600;
        int height = 600;
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - width) / 2;
        int y = (screen.height - height) / 2;
        window.setBounds(x, y, width, height);

        window.setVisible(true);
        return window;
    }

    // MODIFIES: this
    // EFFECTS: displays the welcome screen that allows users to either create a new
    // potluck or load a previous one
    public void showWelcomeScreen() {
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        welcomePanel.setBackground(new Color(148, 188, 255));

        JLabel titleLabel = new JLabel("Welcome to PotluckPal!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        welcomePanel.add(titleLabel);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 50)));

        JButton createPotluckButton = new JButton("Create New Potluck Event");
        createPotluckButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createPotluckButton.setFont(new Font("Arial", Font.PLAIN, 18));
        createPotluckButton.addActionListener(e -> switchToCreateNewPotluck());

        JButton loadButton = new JButton("Load Previous Potluck Event");
        loadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loadButton.setFont(new Font("Arial", Font.PLAIN, 18));
        loadButton.addActionListener(e -> loadPreviousPotluck());

        welcomePanel.add(createPotluckButton);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 20)));
        welcomePanel.add(loadButton);

        add(welcomePanel);
    }

    // MODIFIES: this
    // EFFECTS: switches to the page where info about a new potluck is collected and
    // created
    private void switchToCreateNewPotluck() {
        getContentPane().removeAll();
        CreatePotluckPanel createPotluckPanel = new CreatePotluckPanel(this);

        createPotluckPanel.setLayout(new BoxLayout(createPotluckPanel, BoxLayout.Y_AXIS));
        createPotluckPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        add(createPotluckPanel);
        revalidate();
        repaint();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: loads the previous potluck on file and brings user to the main
    // screen with data from previous potluck
    private void loadPreviousPotluck() {

        EventLog.getInstance().clear();

        try {
            potluck = jsonReader.read();
            JOptionPane.showMessageDialog(this, String.format("Loaded your potluck from " + JSON_STORE), "Loaded",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(null, String.format("Unable to read from file: " + JSON_STORE));
        }

        getContentPane().removeAll();
        MainScreenGUI mainScreenGUI = new MainScreenGUI(this, potluck);

        add(mainScreenGUI);
        revalidate();
        repaint();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: saves the potluck to file
    public void saveCurrentPotluck() {

        try {
            jsonWriter.open();
            jsonWriter.write(potluck);
            jsonWriter.close();
            JOptionPane.showMessageDialog(null, String.format("Saved potluck to " + JSON_STORE), "Saved",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, String.format("Unable to save potluck to " + JSON_STORE), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a new instance of a potluck and brings user to the main
    // screen
    public void createNewPotluck(String name, String dateString) {

        LocalDate date = LocalDate.parse(dateString);
        potluck = new Potluck(name, date);
        potluck.setPotluckName(name);
        potluck.setDate(date);
        showMainScreen();

    }

    // MODIFIES: this
    // EFFECTS: switches the frame to the main screen
    private void showMainScreen() {
        getContentPane().removeAll();
        MainScreenGUI mainScreen = new MainScreenGUI(this, potluck);

        mainScreen.setLayout(new BoxLayout(mainScreen, BoxLayout.Y_AXIS));
        mainScreen.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        add(mainScreen);
        revalidate();
        repaint();

        setVisible(true);
    }

}
