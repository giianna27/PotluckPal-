package model.Dishes;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

// Represents a potluck event with a name, date, guest list of Potluckers, and list of Categories  
public class Potluck {
    private String potluckName;
    private Date date;
    private List<Category> categories;
    private List<Potlucker> potluckers;

    // Creates a new potluck event with a name, date, list of Categories in the Potluck, and guest list
    // of attendees (potluckers)
    public Potluck(String potluckName, ) {
        this.potluckName = potluckName;
        this.date = date;
        this.categories = categories;
        this.potluckers = potluckers;
    }

    //MODIFIES: this
    //REQUIRES: potluck name must be a non-zero string length 
    public void setPotluckName(String potluckName) {
        //stub
    }

    //MODIFIES: this
    //REQUIRES: date must be a date in the future 
    public void setDate(Date date) {
        //stub
    }

    public List getCategories() {
        return null;
    }

    public List getPotluckers() {
        return null;
    }

    //MODIFIES: this, categories 
    //EFFECTS: adds a category to the list of categories in the potluck 
    public void addCategory(Category category) {
        //stub
    }

    //MODIFIES: this, potluckers 
    //EFFECTS: adds a potlucker to the list of potluckers attending the potluck 
    public void addPotlucker(Potlucker potlucker) {
        //stub
    }

    //MODIFIES: this, potluckers 
    //EFFECTS: removes a potlucker to the list of potluckers attending the potluck 
    public void removePotlucker(Potlucker potlucker) {
        //stub
    }






}
