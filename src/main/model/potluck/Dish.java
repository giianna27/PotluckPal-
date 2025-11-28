package model.potluck;

import org.json.JSONObject;

import persistence.Writable;

// Represents a dish having a category, a potlucker (string) who is bringing the dish 
public class Dish implements Writable {
    private String dishName;
    private Potlucker potlucker;
    private CategoryName categoryName;
    private int servingSize;

    // REQUIRES: potlucker has a non-zero string length
    // EFFECTS: creates a dish with a name, an assigned potlucker, a category, and
    // the number of people it serves; made to be added to potluck
    public Dish(String dishName, Potlucker potlucker, CategoryName categoryName, int servingSize) {
        this.dishName = dishName;
        this.potlucker = potlucker;
        this.categoryName = categoryName;
        this.servingSize = servingSize;

    }

    // EFFECTS: creates a dish with given name;
    // potlucker and categoryName are set to null, servingSize is set to 0
    // made to be displayed/added to categories
    public Dish(String dishName) {
        this.dishName = dishName;
        this.potlucker = null;
        this.categoryName = null;
        this.servingSize = 0;
    }

    // EFFECTS: creates a label for a dish that summarizes its information in one
    // string
    public String createLabel() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(dishName)
                .append(" (")
                .append(categoryName.toString())
                .append(")")
                .append(" - ")
                .append(servingSize)
                .append(" serving(s). ")
                .append("Brought by ")
                .append(potlucker.getPotluckerName())
                .append(".");

        return stringBuilder.toString();
    }

    public String getDishName() {
        return this.dishName;
    }

    // MODIFIES: this
    public void setDishName(String dishName) {
        this.dishName = dishName;

        EventLog.getInstance().logEvent(new Event("Dish has been named:" + dishName));
    }

    public Potlucker getPotlucker() {
        return this.potlucker;
    }

    // REQUIRES: must be associated with the name of a potlucker that already exists
    // MODIFIES: this
    public void setPotlucker(Potlucker potlucker) {
        this.potlucker = potlucker;

        EventLog.getInstance().logEvent(new Event("Potlucker for this dish has been set as:" + potlucker));
    }

    public CategoryName getCategory() {
        return this.categoryName;
    }

    // MODIFIES: this
    public void setCategory(CategoryName categoryName) {
        this.categoryName = categoryName;

        EventLog.getInstance().logEvent(new Event("Category for this dish has been set as:" + categoryName));
    }

    public int getServingSize() {
        return this.servingSize;
    }

    // REQUIRES: servingSize > 0
    // MODIFIES: this
    public void setServingSize(int servingSize) {
        if (servingSize > 0) {
            this.servingSize = servingSize;
        }

        EventLog.getInstance().logEvent(new Event("Serving size for this dish has been set as:" + servingSize));
    }

    // EFFECTS: returns this dish as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", dishName);
        json.put("potlucker", potlucker.getPotluckerName());
        json.put("categoryName", categoryName.toString());
        json.put("servingSize", servingSize);
        return json;
    }

}
