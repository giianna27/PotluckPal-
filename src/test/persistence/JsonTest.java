package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.potluck.Category;
import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Potlucker;
import model.potluck.Potluck.*;

// Referenced from the JsonSerealization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    protected void checkDish(String name, Potlucker potlucker, CategoryName categoryName, int servingSize, Dish dish) {
        assertEquals(name, dish.getDishName());
        assertEquals(potlucker.getPotluckerName(), dish.getPotlucker().getPotluckerName());
        assertEquals(categoryName, dish.getCategory());
        assertEquals(servingSize, dish.getServingSize());
    }

    protected void checkCategory(CategoryName name, int numDishes, Category category) {
        assertEquals(name, category.getCategory());
        assertEquals(numDishes, category.getDishes().size());
    }

    protected void checkPotlucker(String name, Potlucker potlucker) {
        assertEquals(name, potlucker.getPotluckerName());
    }
}
