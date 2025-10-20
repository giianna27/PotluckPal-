package model.Dishes;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Represents a potluck event with a name, date, guest list of Potluckers, and list of Categories  
public class Potluck {
    private String potluckName;
    private LocalDate date;
    private List<Category> categories;
    private List<Potlucker> potluckers;
    private List<Dish> dishes;

    // Creates a new potluck event with a name, date, list of Categories in the
    // Potluck, and guest list
    // of attendees (potluckers)
    public Potluck(String potluckName, LocalDate date) {
        this.potluckName = potluckName;
        this.date = date;
        this.categories = new ArrayList<Category>();
        this.potluckers = new ArrayList<Potlucker>();
        this.dishes = new ArrayList<Dish>();
    }

    // MODIFIES: this, categories
    // EFFECTS: adds a category to the list of categories in the potluck
    public void addCategory(Category category) {
        if (!this.categories.contains(category)) {
            this.categories.add(category);
        }
    }

    // MODIFIES: this, dishes
    // EFFECTS adds a dish to the list of dishes in the potluck
    public void addDish(Dish dish) {
        dishes.add(dish);
    }

    // MODIFIES: this, potluckers
    // EFFECTS: adds a potlucker to the list of potluckers attending the potluck
    public void addPotlucker(Potlucker potlucker) {
        potluckers.add(potlucker);
    }

    // MODIFIES: this, potluckers
    // EFFECTS: removes a potlucker to the list of potluckers attending the potluck
    public void removePotlucker(Potlucker potlucker) {
        potluckers.remove(potlucker);
    }

    public Potlucker findPotlucker(String potluckerName) {
        for (Potlucker potlucker : this.getPotluckers()) {
            if (potlucker.getPotluckerName().equalsIgnoreCase(potluckerName)) {
                return potlucker;
            }
        }
        return null;
    }

    public String getPotluckName() {
        return this.potluckName;
    }

    // REQUIRES: potluck name must be a non-zero string length
    // MODIFIES: this
    public void setPotluckName(String potluckName) {
        if (potluckName != "") {
            this.potluckName = potluckName;
        }
    }

    public LocalDate getDate() {
        return this.date;
    }

    // MODIFIES: this
    // REQUIRES: date must be a date in the future
    public void setDate(LocalDate date) {
        if (!date.isBefore(LocalDate.now())) {
            this.date = date;
        }
    }

    public List<Category> getCategories() {
        return this.categories;
    }

    public List<Potlucker> getPotluckers() {
        return this.potluckers;
    }

    public List<Dish> getDishes() {
        return this.dishes;
    }

    public int getNumDishesTotal() {
        return dishes.size();
    }
}
