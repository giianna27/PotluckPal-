package ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Event;
import model.potluck.EventLog;
import model.potluck.Potluck;
import model.potluck.Potlucker;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// represents the main screen where users can access info about the potluck and add dishes, categories, and potluckers 
public class MainScreenGUI extends JPanel {
    private Potluck potluck;
    private PotluckGUI potluckGUI;
    private JPanel potluckInfoPanel;
    private JPanel potluckersInfoPanel;
    private JPanel categoriesPanel;
    private JPanel dishesPanel;
    private JLabel displayPotluckInfo;
    private Potlucker potlucker;
    private JList<String> potluckerList;
    private DefaultListModel<String> potluckerListModel;
    private JComboBox<CategoryName> categoryList;
    private DefaultListModel<String> dishListModel;
    private JList<String> dishList;
    private Dish dish;
    private List<String> potluckerOptions;
    private JTable dishTable;
    private DefaultTableModel dishTableModel;
    private String inputServingSize;
    private Integer dishServingSize;
    private CategoryName selectedCategoryName;

    // EFFECTS: constructs the main screen where users can navigate around their
    // potluck
    public MainScreenGUI(PotluckGUI potluckGUI, Potluck potluck) {
        this.potluckGUI = potluckGUI;
        this.potluck = potluck;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        setBackground(new Color(148, 188, 255));

        makeTabs();
    }

    // Referenced from The Java Tutorials:
    // https://docs.oracle.com/javase/tutorial/uiswing/components/tabbedpane.html
    // MODIFIES: this
    // EFFECTS: makes the tabbedPane to view different pieces of information about
    // the potluck event
    public void makeTabs() {

        JTabbedPane tabbedPane = new JTabbedPane();

        ImageIcon infoIcon = resizeIcon("./data/information-button.png", 15, 15);
        potluckInfoPanel = new JPanel();
        tabbedPane.addTab("Potluck Info", infoIcon, potluckInfoPanel,
                "Displays Potluck Info");
        displayPotluckInfo();

        ImageIcon potluckersIcon = resizeIcon("./data/friends.png", 15, 15);
        potluckersInfoPanel = new JPanel();
        tabbedPane.addTab("Potluckers", potluckersIcon, potluckersInfoPanel,
                "Displays Potluckers");
        displayPotluckersTab();

        ImageIcon categoriesIcon = resizeIcon("./data/options-lines.png", 15, 15);
        categoriesPanel = new JPanel();
        tabbedPane.addTab("Categories", categoriesIcon, categoriesPanel,
                "Displays Categories");
        displayCategoriesTab();

        ImageIcon dishesIcon = resizeIcon("./data/dinner.png", 20, 20);
        dishesPanel = new JPanel();
        tabbedPane.addTab("Dishes", dishesIcon, dishesPanel,
                "Displays Dishes");
        displayDishesTab();

        add(tabbedPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: resizes the icons to an appropriate size
    private ImageIcon resizeIcon(String path, int width, int height) {
        Image img = new ImageIcon(path).getImage();
        Image scaled = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    // MODIFIES: this
    // EFFECTS: displays inputted potluck info
    public void displayPotluckInfo() {
        displayPotluckInfo = new JLabel(potluck.getPotluckName() + " is happening on " + potluck.getDate() + "!");

        displayPotluckInfo.setFont(new Font("Times New Roman", Font.BOLD, 18));
        displayPotluckInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        displayPotluckInfo.setHorizontalAlignment(SwingConstants.CENTER);
        displayPotluckInfo.setVerticalAlignment(SwingConstants.CENTER);

        potluckInfoPanel.add(displayPotluckInfo);

        JButton saveButton = new JButton("Save Potluck");
        saveButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        saveButton.setFont(new Font("Arial", Font.PLAIN, 12));
        saveButton.addActionListener(e -> potluckGUI.saveCurrentPotluck());

        JButton quitPotluckerButton = new JButton("Quit");
        quitPotluckerButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        quitPotluckerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        quitPotluckerButton.addActionListener(e -> quit());

        JPanel buttonStack = new JPanel(new GridLayout(2, 1));

        buttonStack.add(saveButton);
        buttonStack.add(quitPotluckerButton);

        potluckInfoPanel.setLayout(new BorderLayout());
        potluckInfoPanel.add(displayPotluckInfo, BorderLayout.CENTER);
        potluckInfoPanel.add(buttonStack, BorderLayout.SOUTH);
    }

    // MODIFIES: this
    // EFFECTS: displays info about potluckers on the potlucker tab
    private void displayPotluckersTab() {

        JButton createPotluckerButton = new JButton("Create Potlucker");
        createPotluckerButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        createPotluckerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        createPotluckerButton.addActionListener(e -> createNewPotlucker());

        JButton deletePotluckerButton = new JButton("Delete Potlucker");
        deletePotluckerButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        deletePotluckerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        deletePotluckerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = potluckerList.getSelectedIndex();
                // potluck.getPotluckers().remove(index);
                Potlucker toRemove = potluck.getPotluckers().get(index);
                potluck.removePotlucker(toRemove);
                potluckerListModel.remove(index);
            }
        });

        JPanel buttonStack = new JPanel(new GridLayout(2, 1));

        buttonStack.add(createPotluckerButton);
        buttonStack.add(deletePotluckerButton);

        potluckersInfoPanel.setLayout(new BorderLayout());
        potluckersInfoPanel.add(buttonStack, BorderLayout.SOUTH);

        createPotluckerList();
    }

    // MODIFIES: this
    // EFFECTS: displays a list of potluckers in the potlucker tab with created
    // potluckers
    private void createPotluckerList() {
        potluckerListModel = new DefaultListModel<>();

        for (Potlucker p : potluck.getPotluckers()) {
            potluckerListModel.addElement(p.getPotluckerName());
        }

        potluckerList = new JList<>(potluckerListModel);
        potluckersInfoPanel.add(new JScrollPane(potluckerList));

    }

    // REQUIRES: potluckerName != null
    // MODIFIES: this
    // EFFECTS: creates a new potlucker and adds to list
    private void createNewPotlucker() {
        ImageIcon icon = resizeIcon("./data/man.png", 30, 30);
        String potluckerName = (String) JOptionPane.showInputDialog(null, "What is the potlucker's name?",
                "Add Potlucker", JOptionPane.QUESTION_MESSAGE, icon, null, null);

        if (potluckerName.isEmpty() || potluckerName == null) {
            JOptionPane.showMessageDialog(this, "Potluckers can't have no name! Please enter a name.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        potlucker = new Potlucker(potluckerName);
        potluck.addPotlucker(potlucker);
        potluckerListModel.addElement(potluckerName);
    }

    // Referenced from The Java Tutorial "How to Use Combo Boxes":
    // https://docs.oracle.com/javase/tutorial/uiswing/components/combobox.html
    // MODIFIES: this
    // EFFECTS: displays the categories tab
    private void displayCategoriesTab() {
        CategoryName[] categoryStrings = CategoryName.values();

        categoryList = new JComboBox<>(categoryStrings);
        categoryList.setSelectedIndex(0);
        categoryList.addActionListener(e -> showDishListForSelectedCategory());

        dishListModel = new DefaultListModel<>();
        dishList = new JList<>(dishListModel);

        categoriesPanel.setLayout(new BorderLayout());
        categoriesPanel.add(categoryList, BorderLayout.NORTH);
        categoriesPanel.add(new JScrollPane(dishList), BorderLayout.CENTER);
        categoriesPanel.add(dishList);
    }

    // MODIFIES: this
    // EFFECTS: displays the list of dishes in each category depending on selected
    // category from combo box
    private void showDishListForSelectedCategory() {
        dishListModel.clear();

        CategoryName selectedCategory = (CategoryName) categoryList.getSelectedItem();

        for (Dish dish : potluck.getDishes()) {
            if (dish.getCategory() == selectedCategory) {
                dishListModel.addElement(dish.getDishName());
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: displays the dishes tab with a full list of dishes and a button to
    // create a new dish
    private void displayDishesTab() {

        JButton createDishButton = new JButton("Create Dish");
        createDishButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        createDishButton.setFont(new Font("Arial", Font.PLAIN, 12));
        createDishButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNewDish();
            }
        });
        createDishTable();
        refreshDishTable();

        dishesPanel.setLayout(new BorderLayout());
        dishesPanel.add(new JScrollPane(dishTable), BorderLayout.CENTER);
        dishesPanel.add(createDishButton, BorderLayout.SOUTH);

    }

    // MODIFIES: this
    // EFFECTS: creates a new dish with a series of questions and inputs
    private void createNewDish() {
        ImageIcon icon = resizeIcon("./data/rice-bowl-with-chopsticks.png", 30, 30);
        String dishName = (String) JOptionPane.showInputDialog(null, "What is the name of the dish or item?",
                "Add Dish", JOptionPane.PLAIN_MESSAGE, icon, null, null);
        if (dishName.isEmpty() || dishName == null) {
            JOptionPane.showMessageDialog(this, "Dishes can't have no name! Please enter a name.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Potlucker> potluckerOptions = new ArrayList<>();

        for (Potlucker potlucker : potluck.getPotluckers()) {
            potluckerOptions.add(potlucker);
        }

        Potlucker[] potluckerArray = potluckerOptions.toArray(new Potlucker[0]);

        Potlucker selectedPotlucker = (Potlucker) JOptionPane.showInputDialog(this,
                "Which potlucker is bringing this dish?",
                "Select Potlucker", JOptionPane.PLAIN_MESSAGE, null, potluckerArray, potluckerArray[0]);

        createNewDishServingSize();

        dish = new Dish(dishName, selectedPotlucker, selectedCategoryName, dishServingSize);
        potluck.addDish(dish);
        refreshDishTable();
    }

    // MODIFIES: this
    // EFFECTS: prompts the user to choose a category and input a serving size for the dish
    public void createNewDishServingSize() {

        CategoryName[] categoryStrings = CategoryName.values();
        selectedCategoryName = (CategoryName) JOptionPane.showInputDialog(this,
                "Choose a category this dish belongs to:",
                "Select Category", JOptionPane.PLAIN_MESSAGE, null, categoryStrings, categoryStrings[0]);

        ImageIcon icon = resizeIcon("./data/users-group.png", 30, 30);
        inputServingSize = (String) JOptionPane.showInputDialog(this,
                "How many people does the size of the dish serve?",
                "Dish Serving Size", JOptionPane.PLAIN_MESSAGE, icon, null, null);
        try {
            dishServingSize = Integer.parseInt(inputServingSize);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    // Referenced from The Java Tutorials "How to Use Tables":
    // https://docs.oracle.com/javase/tutorial/uiswing/components/table.html#data
    // MODIFIES: this
    // EFFECTS: creates table for displaying dishes
    private void createDishTable() {
        String[] columnNames = { "Dish Name", "Potlucker", "Category", "Serving Size" };

        dishTableModel = new DefaultTableModel(columnNames, 1);

        dishTable = new JTable(dishTableModel);
    }

    // MODIFIES: this
    // EFFECTS: adds new dishes and updates the table's data
    private void refreshDishTable() {
        dishTableModel.setRowCount(0);

        for (Dish dish : potluck.getDishes()) {
            Object[] rowData = {
                    dish.getDishName(), dish.getPotlucker(), dish.getCategory(), dish.getServingSize()
            };
            dishTableModel.addRow(rowData);
        }
    }

    // Method sourced from AlarmSystem
    // URL: https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
    // MODIFIES: potluckGUI
    // EFFECTS: quits PotluckPal and prints log of events in console 
    private void quit() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.getDescription() + " on " + event.getDate());
        }
        System.exit(0);
        potluckGUI.dispose();
    }
}