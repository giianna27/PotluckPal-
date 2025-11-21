package ui;

import javax.swing.*;

import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Potluck;
import model.potluck.Potlucker;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

// represents the main screen where users can access info about the potluck and add dishes, 
// categories, and potluckers 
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
    private DefaultListModel<String> allDishListModel;
    private JList<String> allDishList;
    private Dish dish;
    private List<String> potluckerOptions;

    public MainScreenGUI(PotluckGUI potluckGUI, Potluck potluck) {
        this.potluckGUI = potluckGUI;
        this.potluck = potluck;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        makeTabs();
    }

    // Referenced from The Java Tutorials:
    // https://docs.oracle.com/javase/tutorial/uiswing/components/tabbedpane.html
    // EFFECTS: makes the tabbedPane to view different pieces of information about
    // the potluck event
    public void makeTabs() {

        JTabbedPane tabbedPane = new JTabbedPane();

        ImageIcon infoIcon = resizeIcon("./data/information-button.png", 20, 20);
        potluckInfoPanel = new JPanel();
        tabbedPane.addTab("Potluck Info", infoIcon, potluckInfoPanel,
                "Displays Potluck Info");
        displayPotluckInfo();

        ImageIcon potluckersIcon = resizeIcon("./data/friends.png", 20, 20);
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
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                potluckGUI.saveCurrentPotluck();
            }
        });
        potluckInfoPanel.setLayout(new BorderLayout());
        potluckInfoPanel.add(displayPotluckInfo, BorderLayout.CENTER);
        potluckInfoPanel.add(saveButton, BorderLayout.SOUTH);
    }

    // EFFECTS: displays info about potluckers on the potlucker tab
    private void displayPotluckersTab() {

        JButton createPotluckerButton = new JButton("Create Potlucker");
        createPotluckerButton.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        createPotluckerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        createPotluckerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNewPotlucker();
            }
        });
        potluckersInfoPanel.setLayout(new BorderLayout());
        // potluckersInfoPanel.add(displayPotluckInfo, BorderLayout.CENTER);
        potluckersInfoPanel.add(createPotluckerButton, BorderLayout.SOUTH);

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
    // EFFECTS: creates a new potlucker and adds to list
    private void createNewPotlucker() {
        String potluckerName = JOptionPane.showInputDialog("What is the potlucker's name?");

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
        dishesPanel.setLayout(new BorderLayout());
        dishesPanel.add(createDishButton, BorderLayout.SOUTH);

        createDishList();
        

    }

    // EFFECTS: creates a new dish with a series of questions and inputs
    private void createNewDish() {
        String dishName = JOptionPane.showInputDialog("What is the name of the dish or item?");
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

        CategoryName[] categoryStrings = CategoryName.values();
        CategoryName selectedCategoryName = (CategoryName) JOptionPane.showInputDialog(this,
                "Choose a category this dish belongs to:",
                "Select Category", JOptionPane.PLAIN_MESSAGE, null, categoryStrings, categoryStrings[0]);

        String inputServingSize = JOptionPane.showInputDialog(this, "How many people does the size of the dish serve?");
        int dishServingSize;
        try {
            dishServingSize = Integer.parseInt(inputServingSize);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        dish = new Dish(dishName, selectedPotlucker, selectedCategoryName, dishServingSize);
        potluck.addDish(dish);
        allDishListModel.addElement(dishName);

    }

    // EFFECTS: creates a list of dishes that were added
    private void createDishList() {
        allDishListModel = new DefaultListModel<>();

        for (Dish d : potluck.getDishes()) {
            allDishListModel.addElement(d.getDishName());
        }

        allDishList = new JList<>(allDishListModel);
        dishesPanel.add(new JScrollPane(allDishList));
    }

}