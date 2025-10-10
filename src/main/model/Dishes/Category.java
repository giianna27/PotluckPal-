package model.Dishes;

import java.util.ArrayList;
import java.util.List;
import model.Dishes.CategoryName;
import model.Dishes.Dish;

import javax.print.attribute.standard.RequestingUserName;

//Represents a list of dishes that belong to a category  
public class Category {
    private CategoryName categoryName;
    private List<Dish> dishes;

    // EFFECTS: categories are one of the seven defined in the CategoryName class
    // with a list of dishes that belong to it, initialized with empty list
    public Category(CategoryName categoryName) {
        this.categoryName = categoryName;
        this.dishes = new ArrayList<Dish>();
    }

    // REQUIERES: the category of the dish must be equivalent to the
    // category it is being added to
    // MODIFIES: this
    // EFFECTS: adds a dish to the category
    public void addDish(Dish dish) {
        if(dish.getCategory() == this.categoryName) {
            dishes.add(dish);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a dish from the category
    public void removeDish(Dish dish) {
        if(dishes.contains(dish)) {
            dishes.remove(dish);
        }
    }

    // REQUIRES: dishName must match the string of the dish name exactly
    // EFFECTS: returns the label of the dish that summarizes the information about
    // it
    public String findDish(String dishName) {
        for (Dish dish : dishes) {
            if (dish.getDishName() == dishName) {
                return dish.createLabel();
            }
        }

        return "Dish not found in this category.";
        
    }

    // EFFECTS: checks if there are any dishes logged into a category, helps to
    // identify
    // empty categories
    public boolean hasDishes() {
        if (!dishes.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public CategoryName getCategory() {
        return categoryName;
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    // EFFECTS:
    public int getNumDishes() {
        return dishes.size();
    }
}
