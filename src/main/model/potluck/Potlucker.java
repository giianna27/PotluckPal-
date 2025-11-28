package model.potluck;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import model.potluck.Dish;
import persistence.Writable;

//Represents a potlucker who is an attendee at the potluck. Potluckers have a name. 
public class Potlucker implements Writable {
    private String potluckerName;
    private boolean attendance;
    private List<Dish> potluckerDishes;

    // Creates a potlucker with a name, a list of dishes they are bringing,
    // and boolean to whether or not they are attending the potluck
    public Potlucker(String potluckerName) {
        this.potluckerName = potluckerName;
        this.attendance = false;
        potluckerDishes = new ArrayList<>();
    }

    // MODIFIES: this, potluckerDishes
    // EFFECTS: adds a dish to the list of dishes a potlucker is bringing if it is
    // not already
    // in the list
    public void addDishToPotlucker(Dish dish) {
        if (!potluckerDishes.contains(dish)) {
            potluckerDishes.add(dish);
        }
    }

    // EFFECTS: returns the attendee's attendance status; false = not coming, true =
    // coming
    public boolean attendance() {
        return attendance;
    }

    // MODIFIES: this
    // EFFECTS: changes the status of a potluckers to true, indicating that they are
    // coming
    // to the potluck
    public void confirmAttendance() {
        attendance = true;
    }

    // MODIFIES: this
    // EFFECTS: changes the status of a potluckers to false, indicating that they
    // are not coming
    // to the potluck
    public void cancelAttendance() {
        attendance = false;
    }

    public String getPotluckerName() {
        return potluckerName;
    }

    public List<Dish> getPotluckerDishes() {
        return potluckerDishes;
    }

    @Override
    public String toString() {
        return potluckerName;
    }

    // EFFECTS: returns this potlucker as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", potluckerName);
        return json;
    }
}
