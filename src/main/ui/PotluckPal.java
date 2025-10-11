package ui;

import model.Dishes.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// A potluck application that allows users to plan potlucks 
public class PotluckPal {
    private Potluck potluck;
    private boolean keepGoing;
    private Scanner input;
    private Potlucker potlucker;
    private Dish dish;
    private List<Dish> dishes;

    public PotluckPal() {
        runPotluckPal();

    }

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

    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ni -> View Potluck Info");
        System.out.println("\np -> View Potluckers");
        System.out.println("\nc -> View Categories");
        System.out.println("\nd -> View Dishes");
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
        String command = this.input.nextLine();
        processLandingPageCommand(command);
    }

    // MODIFIES: this
    // EFFECTS: processes user command from landing page
    public void processLandingPageCommand(String command) {
        if (command.equals("p")) {
            createNewPotluck();
        }
    }

    // EFFECTS: creates a new potluck
    public void createNewPotluck() {

        
        System.out.println("Please give your potluck a name:");
        String potluckName = input.nextLine().trim();
        //this.potluck.setPotluckName(potluckName);

        System.out.println("\nPlease enter the date of your potluck (YYYY-MM-DD):");
        String dateInput = input.nextLine().trim();
        LocalDate date = LocalDate.parse(dateInput);
       // this.potluck.setDate(date);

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
        } else if(command.equals("c")) {
            displayCategories();
        } else if(command.equals("d")) {
            displayDishes();
        } else {
            System.out.println("Selection not valid...");
        }
    }
    // EFFECTS: displays the details of the potluck including name and date 
    private void displayPotluckInfo(){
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
                System.out.println("- " + category.getCategory());
            }
            
            System.out.println("\n-----------------------------");
    }
}

    //EFFECTS: displays the dishes in the potliuck 
    public void displayDishes() {
        if (this.potluck != null) {
            System.out.println("\n--- Dishes ---");
            System.out.println("\nPress s to create a new dish.");
            
            for (Dish dish : this.potluck.getDishes()) {
                System.out.println("- " + dish.getDishName());
            }
            
            System.out.println("\n-----------------------------");

            String command = this.input.nextLine();
            processCreateDishCommand(command);
        }
    }

    public void processCreateDishCommand(String command) {
        if (command.equals("s")) {
            createNewDish();
        }
    }

    public void createNewDish() {
        System.out.println("Please give your dish a name:");
        String dishName = input.nextLine().trim();

        System.out.println("\nPlease enter the name of the potlucker who is bringing this dish:");
        String potluckerName = this.input.nextLine();

        System.out.println("\nPlease enter the name of the category this dish belongs to:");
        System.out.println("\nChoose from:");
        System.out.println("\nAPPETIZER, MAIN_COURSE, DESSERT, DRINK, SNACK, TABLEWARE, OTHER");
        String categoryInput = this.input.nextLine().trim().toUpperCase();
        CategoryName category = CategoryName.valueOf(categoryInput);

        System.out.println("\nPlease enter the serving size (integer) for this dish:");
        int servingSize = Integer.parseInt(this.input.nextLine().trim());

        Potlucker potlucker = new Potlucker(potluckerName);
        CategoryName categoryName = category;

        Dish dish = new Dish(dishName, potlucker, categoryName, servingSize);
        this.potluck.addDish(dish);

        System.out.println("\n" + dishName + " has been added to the potluck!");

    }











    // EFFECTS: prints out a line of dashes to act as a divider
    private void printDivider() {
        System.out.println("------------------------------------------");
    }
}