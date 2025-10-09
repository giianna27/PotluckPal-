package model.Dishes;

import java.util.ArrayList;
import java.util.List;
import model.Dishes.CategoryName;

import javax.print.attribute.standard.RequestingUserName;

//Represents a list of dishes that belong to a category  
public class Category {
    private CategoryName categoryName;
    private List<Dish> dishes;

    // EFFECTS: categories are one of the seven defined in the CategoryName class
    public Category(CategoryName categoryName) {
        this.categoryName = categoryName;
        this.dishes = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a dish to the category
    public void addDish(Dish dish) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: removes a dish from the category
    public void removeDish(Dish dish) {
        // stub
    }

    public List<Dish> getDishes() {
        return null;
    }

    public int getNumDishes() {
        return 0;
    }

    // EFFECTS: returns the label of the dish that summarizes the information about
    // it
    public String findDish(String dishName) {
        return null;
    }

    // EFFECTS: checks if there are any dishes logged into a category, helps to
    // identify
    // empty categories
    public boolean hasDishes() {
        return false;
    }

    // REQUIRES: string input must match existing potlucker name exactly
    // EFFECTS: checks if a potlucker has any dishes to their name logged in a category
    public boolean hasDishByPotlucker(String potlucker) {
        return false;
    }

}
