package model.Dishes;


// Represents a dish having a category, a potlucker (string) who is bringing the dish 
public class Dish {
    private String dishName;
    private Potlucker potlucker;
    private CategoryName categoryName;
    private String dishLabel;
    private int servingSize;

    // REQUIRES: potlucker has a non-zero string length
    // EFFECTS: creates a dish with a name, an assigned potlucker, a category, and
    // the number of people
    // it serves
    public Dish(String dishName, Potlucker potlucker, CategoryName categoryName, int servingSize) {
        this.dishName = dishName;
        this.potlucker = potlucker;
        this.categoryName = categoryName;
        this.servingSize = servingSize;

    }

    // EFFECTS: creates a label for a dish that summarizes its information in one
    // string
    public String label() {
        return null;
    }

     public String getDishName() {
        return null;
    }

    //MODIFIES: this
    public void setDishName(String dishName) {
        // stub
    }

    public String getPotlucker() {
        return null;
    }

    //MODIFIES: this
    public void setPotlucker(Potlucker potlucker) {
        // stub
    }

    public CategoryName getCategory() {
        return null;
    }

    //MODIFIES: this
    public void setCategory(CategoryName categoryName) {
        // stub
    }

    public int getServingSize() {
        return 0;
    }

    //MODIFIES: this
    //REQUIRES: servingSize > 0
    public void setServingSize(int servingSize) {
        // stub
    }

}
