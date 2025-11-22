package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.awt.event.ActionEvent;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport

// creates a new potluck with prompted info from user input
public class CreatePotluckPanel extends JPanel {
    private PotluckGUI potluckGUI;
    private JTextField potluckNameField;
    private JButton createPotluckButton;
    private JLabel giveNameLabel;
    private JLabel giveDateLabel;
    private JPanel createPanel;
    private JSpinner dateSpinner;

    private GroupLayout nameGroupLayout;

    private String enteredPotluckName;

    public CreatePotluckPanel(PotluckGUI potluckGUI) {
        this.potluckGUI = potluckGUI;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        createPrompt();
        setUpGroupLayout();
        setBackground(new Color(148, 188, 255));

    }

    // MODIFIES: this
    // EFFECTS: creates the texts and prompts for creating a new potluck
    public void createPrompt() {
        JLabel titleLabel = new JLabel("Create New Potluck Event");
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);
        add(titleLabel);

        createPanel = new JPanel();
        createPanel.setLayout(new BoxLayout(createPanel, BoxLayout.Y_AXIS));
        createPanel.setBorder(BorderFactory.createEmptyBorder(100, 1, 100, 1));
        createPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        createPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        createPanel.setBackground(new Color(148, 188, 255));
        add(createPanel);

        enterPotluckName();
        enterPotluckDate();

        add(giveNameLabel);
        add(potluckNameField);

        add(giveDateLabel);
        add(dateSpinner);

        createPotluckButton = new JButton("Create Potluck!");
        createPotluckButton.addActionListener(e -> handleCreatePotluck());
    }

    // MODIFIES: this
    // EFFECTS: sets up the group layout
    public void setUpGroupLayout() {

        nameGroupLayout = new GroupLayout(createPanel);
        createPanel.setLayout(nameGroupLayout);
        nameGroupLayout.setAutoCreateGaps(true);
        nameGroupLayout.setAutoCreateContainerGaps(true);

        setUpHorizontalGroup();
        setUpVerticalGroup();
    }

    // MODIFIES: this
    // EFFECTS: sets up the horizontal group
    public void setUpHorizontalGroup() {
        nameGroupLayout.setHorizontalGroup(
                nameGroupLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(nameGroupLayout.createSequentialGroup()
                                .addGap(20)
                                .addComponent(giveNameLabel)
                                .addGap(20)
                                .addComponent(potluckNameField))
                        .addGroup(nameGroupLayout.createSequentialGroup()
                                .addGap(20)
                                .addComponent(giveDateLabel)
                                .addGap(10)
                                .addComponent(dateSpinner))
                        .addGroup(nameGroupLayout.createSequentialGroup()
                                .addGap(20))
                        .addComponent(createPotluckButton));
    }

    // MODIFIES: this
    // EFFECTS: sets up the vertical group
    public void setUpVerticalGroup() {
        nameGroupLayout.setVerticalGroup(
                nameGroupLayout.createSequentialGroup()
                        .addGap(20)
                        .addGroup(nameGroupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(giveNameLabel)
                                .addComponent(potluckNameField))
                        .addGap(15)
                        .addGroup(nameGroupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(giveDateLabel)
                                .addComponent(dateSpinner))
                        .addGap(20)
                        .addComponent(createPotluckButton));
    }

    // MODIFIES: this
    // EFFECTS: creates label and text field for entering potluck name
    public void enterPotluckName() {

        giveNameLabel = new JLabel("Give your potluck a name:");
        giveNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        giveNameLabel.setAlignmentX(Component.TOP_ALIGNMENT);
        add(giveNameLabel);

        potluckNameField = new JTextField(20);
        potluckNameField.setSize(10, 10);
        potluckNameField.setColumns(10);

    }

    // MODIFIES: this
    // EFFECTS: creates label and field for entering potluck date
    public void enterPotluckDate() {

        giveDateLabel = new JLabel("Select the date of the potluck:");
        giveDateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        giveDateLabel.setAlignmentX(Component.TOP_ALIGNMENT);

        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        dateSpinner.setPreferredSize(new Dimension(30, 10));

        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);

        add(dateSpinner);
        add(giveDateLabel);
    }

    // MODIFIES: this
    // REQUIRES: potluckNameField != null and dateSpinner != null
    // EFFECTS: button event that saves the potluck name and the date the user set
    public void handleCreatePotluck() {

        String potluckName = potluckNameField.getText().trim();

        if (potluckName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Potlucks can't have no name! Please enter a name.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.enteredPotluckName = potluckName;

        Date selectedDate = (Date) dateSpinner.getValue();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dateString = sdf.format(selectedDate);

        potluckGUI.createNewPotluck(potluckName, dateString);
    }

}
