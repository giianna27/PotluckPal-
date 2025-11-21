package ui;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.time.LocalDate;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.potluck.Category;
import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Potluck;
import model.potluck.Potlucker;
import model.potluck.Potluck.*;

@ExcludeFromJacocoGeneratedReport
// A potluck application that allows users to plan potlucks
public class PotluckPal {
    private static final String JSON_STORE = "./data/potluck.json";
    private Potluck potluck;
    private boolean keepGoing;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    // private Potlucker potlucker;
    // private Dish dish;
    // private List<Dish> dishes;

    public PotluckPal() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runPotluckPal();

    }

    // EFFECTS: runs the PotluckPal application
    private void runPotluckPal() {
        boolean keepGoing = true;
        String command = null;

        init();

        landingPage();

        if (potluck == null) {
            landingPage();
        } else {

            while (keepGoing) {
                displayMenu();
                command = input.nextLine().trim();

                if (command.equals("q")) {
                    keepGoing = false;
                } else {
                    processMenuCommand(command);
                }
            }
        }

        System.out.println("\n Bye bye!");
    }

    // EFFECTS: displays the menu of command options
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ni -> View Potluck Info");
        System.out.println("\np -> View Potluckers");
        System.out.println("\nc -> View Categories");
        System.out.println("\nd -> View Dishes");
        System.out.println("\ns -> Save Potluck to file ");
        System.out.println("\nl -> Load Potluck from file ");
        System.out.println("\nq -> Quit PotluckPal");
    }

    // MODIFIES: this
    // EFFECTS: initializes the application with the starting values
    public void init() {
        this.potluck = new Potluck(null, null);
        this.keepGoing = true;
        this.input = new Scanner(System.in);
    }

    // EFFECTS: displays initial prompt to create a new potluck
    public void landingPage() {
        printDivider();
        System.out.println("Welcome to PotluckPal! Let's help you plan a potluck!");
        printDivider();

        System.out.println("Press p to create a new potluck event.");
        System.out.println("\nPress l to load previously created potluck event.");
        String command = this.input.nextLine();
        processLandingPageCommand(command);
    }

    // EFFECTS: processes user command from landing page
    public void processLandingPageCommand(String command) {
        if (command.equals("p")) {
            createNewPotluck();
        } else if (command.equals("l")) {
            loadPotluck();
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a new potluck
    public void createNewPotluck() {

        System.out.println("\nPlease give your potluck a name:");
        String potluckName = input.nextLine().trim();

        LocalDate date = null;
        boolean validDate = false;

        while (!validDate) {
            System.out.println("\nPlease enter the date of your potluck (YYYY-MM-DD):");
            String dateInput = input.nextLine().trim();
            date = LocalDate.parse(dateInput);

            if (date.isBefore(LocalDate.now())) {
                System.out.println("That date has already passed! Please set your potluck to a date in the future.");
            } else {
                validDate = true;
            }
        }

        this.potluck = new Potluck(potluckName, date);

        System.out.println("\n" + potluckName + " has been scheduled for " + date + "!");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processMenuCommand(String command) {
        if (command.equals("i")) {
            displayPotluckInfo();
        } else if (command.equals("p")) {
            displayPotluckers();
        } else if (command.equals("c")) {
            displayCategories();
        } else if (command.equals("d")) {
            displayDishes();
        } else if (command.equals("s")) {
            savePotluck();
        } else if (command.equals("l")) {
            loadPotluck();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // EFFECTS: displays the details of the potluck including name and date
    private void displayPotluckInfo() {
        if (this.potluck != null) {
            System.out.println("\n--- Potluck Details ---");
            System.out.println("Name: " + this.potluck.getPotluckName());
            System.out.println("Date: " + this.potluck.getDate());
        } else {
            System.out.println("No potluck has been created yet.");
        }
    }

    // EFFECTS: displays the potluckers in the potluck
    private void displayPotluckers() {
        if (this.potluck != null) {
            System.out.println("\n--- Potluckers ---");
            System.out.println("\nPress n to create a new potlucker.");

            for (Potlucker potlucker : this.potluck.getPotluckers()) {
                System.out.println("\n");
                System.out.println("- " + potlucker.getPotluckerName());
            }

            System.out.println("\n-----------------------------");

            String command = this.input.nextLine();
            processCreatePotluckerCommand(command);
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user command from displayPotluckers page
    public void processCreatePotluckerCommand(String command) {
        if (command.equals("n")) {
            createNewPotlucker();
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a new potlucker
    public void createNewPotlucker() {
        System.out.println("What is the potlucker's name?");
        String potluckerName = input.nextLine().trim();

        Potlucker potlucker = new Potlucker(potluckerName);
        this.potluck.addPotlucker(potlucker);

        System.out.println("\n" + potluckerName + " has been added to the potluck!");

    }

    // EFFECTS: displays the categories in the potluck
    public void displayCategories() {
        if (this.potluck != null) {
            System.out.println("\n--- Categories ---");

            for (Category category : this.potluck.getCategories()) {
                System.out.println("\n- " + category.getCategory());
            }
        }

        if (!this.potluck.getCategories().isEmpty()) {
            System.out.println("\nTo view the dishes in each category, press b");
            String command = this.input.nextLine();
            processViewDishesInCategoriesCommand(command);
        }
        System.out.println("\n-----------------------------");
    }

    // EFFECTS: processes user command to display the dishes in each category
    public void processViewDishesInCategoriesCommand(String command) {
        if (command.equals("b")) {
            displayDishesInCategories();
        }
    }

    // EFFECTS: displays the dishes in each category
    public void displayDishesInCategories() {
        System.out.println("\n-----------------------------");
        for (Category category : this.potluck.getCategories()) {
            System.out.println("\n" + category.getCategory());

            for (Dish dish : this.potluck.getDishes()) {
                if (dish.getCategory() == category.getCategory()) {
                    System.out.println("   -" + dish.getDishName());
                }
            }
        }
    }

    // EFFECTS: displays the dishes in the potliuck
    public void displayDishes() {
        if (this.potluck != null) {
            System.out.println("\n--- Dishes" + " (" + this.potluck.getNumDishesTotal() + ") " + "---");
            System.out.println("\nPress s to create a new dish.");

            for (Dish dish : this.potluck.getDishes()) {
                System.out.println("- " + dish.getDishName());
            }

            System.out.println("\n-----------------------------");

            String command = this.input.nextLine();
            processCreateDishCommand(command);
        }
    }

    // EFFECTS: processes user command to create a dish
    public void processCreateDishCommand(String command) {
        if (command.equals("s")) {
            createNewDish();
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a new dish
    public void createNewDish() {
        String dishName = getDishNameFromUser();
        if (dishName == null) {
            return;
        }

        Potlucker potlucker = getPotluckerForDish();
        if (potlucker == null) {
            return;
        }

        CategoryName categoryName = getCategoryForDish();

        int servingSize = getServingSize();

        Dish dish = new Dish(dishName, potlucker, categoryName, servingSize);
        this.potluck.addDish(dish);
        potlucker.addDishToPotlucker(dish);

        System.out.println("\n" + dishName + " has been added to the potluck!");

    }

    // EFFECTS: gets dish name from user, checks for duplicates, returns null if
    // duplicate
    private String getDishNameFromUser() {
        System.out.println("\nPlease give your dish a name:");
        String dishName = input.nextLine().trim();
        boolean repeatDish = false;

        for (Dish dish : this.potluck.getDishes()) {
            if (dishName == dish.getDishName()) {
                repeatDish = true;
                System.out.println("\nThis item already exists in this potluck -- maybe bring something different?");
            }
        }
        if (repeatDish) {
            System.out.println("\nPlease give your dish a name:");
            dishName = input.nextLine().trim();
        }

        return dishName;
    }

    // EFFECTS: gets potlucker from user input, returns error message if not found
    private Potlucker getPotluckerForDish() {
        System.out.println("\nPlease enter the name of the potlucker who is bringing this dish:");
        String potluckerName = this.input.nextLine();

        Potlucker potlucker = this.potluck.findPotlucker(potluckerName);
        if (potlucker == null) {
            System.out.println("\nPotlucker not found. Please create the potlucker first.");
        }
        return potlucker;
    }

    // EFFECTS: gets category from user, creates if doesn't exist
    private CategoryName getCategoryForDish() {
        System.out.println("\nPlease enter the name of the category this dish belongs to:");
        System.out.println("\nChoose from:");
        System.out.println("\nAPPETIZER, MAIN_COURSE, DESSERT, DRINK, SNACK, TABLEWARE, OTHER");
        String categoryInput = this.input.nextLine().trim().toUpperCase();
        CategoryName categoryName = CategoryName.valueOf(categoryInput);

        boolean categoryExists = false;
        for (Category category : this.potluck.getCategories()) {
            if (category.getCategory() == categoryName) {
                categoryExists = true;
            }
        }

        if (!categoryExists) {
            Category category = new Category(categoryName);
            this.potluck.addCategory(category);
        }
        return categoryName;
    }

    // EFFECTS: gets serving size from user
    private int getServingSize() {
        System.out.println("\nPlease enter the serving size (integer) for this dish:");
        return Integer.parseInt(this.input.nextLine().trim());
    }

    // EFFECTS: saves the potluck to file
    // Referenced from the JsonSerealization Demo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
    public void savePotluck() {
        try {
            jsonWriter.open();
            jsonWriter.write(potluck);
            jsonWriter.close();
            System.out.println("Saved " + potluck.getPotluckName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS loads the potluck from file
    // Referenced from the JsonSerealization Demo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
    private void loadPotluck() {
        if (potluck == null) {
            System.out.println("No previous potluck has been created.");
        }
        try {
            potluck = jsonReader.read();
            System.out.println("Loaded " + potluck.getPotluckName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // EFFECTS: prints out a line of dashes to act as a divider
    private void printDivider() {
        System.out.println("------------------------------------------");
    }
}