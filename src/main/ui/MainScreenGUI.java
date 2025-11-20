package ui;

import javax.swing.*;

import model.Potluck.Potluck;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// represents the main screen where users can access info about the potluck and add dishes, 
// categories, and potluckers 
public class MainScreenGUI extends JPanel {
    private Potluck potluck;
    private JPanel potluckInfoPanel;
    private JPanel potluckersInfoPanel;
    private JPanel categoriesPanel;
    private JPanel dishesPanel;

    public MainScreenGUI(Potluck potluck) {
        this.potluck = potluck;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        makeTabs();

    }

    // Referenced from The Java Tutorials:
    // https://docs.oracle.com/javase/tutorial/uiswing/components/tabbedpane.html
    // EFFECTS: makes the tabbedPane to view different pieces of information about the potluck event
    public void makeTabs() {

        JTabbedPane tabbedPane = new JTabbedPane();

        ImageIcon infoIcon = resizeIcon("./data/information-button.png", 20, 20);
        potluckInfoPanel = new JPanel();
        tabbedPane.addTab("Potluck Info", infoIcon, potluckInfoPanel,
                "Displays Potluck Info");

        // potlucker tab - has save button
        ImageIcon potluckersIcon = resizeIcon("./data/friends.png", 20, 20);
        potluckersInfoPanel = new JPanel();
        tabbedPane.addTab("Potluckers", potluckersIcon, potluckersInfoPanel,
                "Displays Potluckers");

        // categories tab
        ImageIcon categoriesIcon = resizeIcon("./data/options-lines.png", 20, 20);
        categoriesPanel = new JPanel();
        tabbedPane.addTab("Categories", categoriesIcon, categoriesPanel,
                "Displays Categories");

        // //dishes tab
        ImageIcon dishesIcon = resizeIcon("./data/dinner.png", 20, 20);
        dishesPanel = new JPanel();
        tabbedPane.addTab("Dishes", dishesIcon, dishesPanel,
                "Displays Dishes");

        add(tabbedPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: resizes the icons to an appropriate size
    private ImageIcon resizeIcon(String path, int width, int height) {
        Image img = new ImageIcon(path).getImage();
        Image scaled = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
}