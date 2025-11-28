package model.potluck;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import model.potluck.Dish;
import persistence.Writable;

// Represents a potluck event with a name, date, guest list of Potluckers, and list of Categories  
public class Potluck implements Writable {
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

        String dishName = dish.getDishName();

        EventLog.getInstance().logEvent(new Event(dishName + " has been added as a dish to the potluck."));
    }

    // MODIFIES: this, potluckers
    // EFFECTS: adds a potlucker to the list of potluckers attending the potluck
    public void addPotlucker(Potlucker potlucker) {
        potluckers.add(potlucker);

        EventLog.getInstance().logEvent(new Event(potlucker + " has been added as a potlucker to the potluck."));
    }

    // MODIFIES: this, potluckers
    // EFFECTS: removes a potlucker to the list of potluckers attending the potluck
    public void removePotlucker(Potlucker potlucker) {
        potluckers.remove(potlucker);

        EventLog.getInstance().logEvent(new Event(potlucker + " has been removed as a potlucker from the potluck."));
    }

    public Potlucker findPotlucker(String potluckerName) {
        for (Potlucker potlucker : this.getPotluckers()) {
            if (potlucker.getPotluckerName().equalsIgnoreCase(potluckerName)) {
                return potlucker;
            }
        }
        return null;
    }

    // EFFECTS: returns this potluck as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", potluckName);
        json.put("date", date.toString());
        json.put("categories", categoriesToJson());
        json.put("potluckers", potluckersToJson());
        json.put("dishes", dishesToJson());
        return json;
    }

    // EFFECTS: returns categories in this potluck as a JSON array
    private JSONArray categoriesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Category category : categories) {
            jsonArray.put(category.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: returns categories in this potluck as a JSON array
    private JSONArray potluckersToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Potlucker potlucker : potluckers) {
            jsonArray.put(potlucker.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: returns dishes in this potluck as a JSON array
    private JSONArray dishesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Dish dish : dishes) {
            jsonArray.put(dish.toJson());
        }
        return jsonArray;
    }

    // REQUIRES: potluck name must be a non-zero string length
    // MODIFIES: this
    public void setPotluckName(String potluckName) {
        if (potluckName != "") {
            this.potluckName = potluckName;
        }

        EventLog.getInstance().logEvent(new Event("This potluck has been named: " + potluckName));
    }

    public String getPotluckName() {
        return this.potluckName;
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

        EventLog.getInstance().logEvent(new Event("The date of this potluck has been set as:" + date));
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
