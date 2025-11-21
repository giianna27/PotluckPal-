package persistence;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.potluck.Category;
import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Potluck;
import model.potluck.Potlucker;
import model.potluck.Potluck.*;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Referenced from the JsonSerealization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Potluck potluck = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyPotluck() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyPotluck.json");
        try {
            Potluck potluck = reader.read();
            assertEquals("Empty Potluck", potluck.getPotluckName());
            assertEquals("2025-11-11", potluck.getDate().toString());
            assertEquals(0, potluck.getCategories().size());
            assertEquals(0, potluck.getPotluckers().size());
            assertEquals(0, potluck.getDishes().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralPotluck() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralPotluck.json");
        try {
            Potluck potluck = reader.read();
            assertEquals("My Potluck", potluck.getPotluckName());
            assertEquals("2025-11-11", potluck.getDate().toString());

            List<Category> categories = potluck.getCategories();
            assertEquals(2, categories.size());

            Category appetizer = categories.get(0);
            assertEquals(CategoryName.APPETIZER, appetizer.getCategory());
            List<Dish> appetizerDishes = appetizer.getDishes();
            assertEquals(2, appetizerDishes.size());
            assertEquals("Dumplings", appetizerDishes.get(0).getDishName());
            assertEquals("Noodles", appetizerDishes.get(1).getDishName());

            Category dessert = categories.get(1);
            assertEquals(CategoryName.DESSERT, dessert.getCategory());
            List<Dish> dessertDishes = dessert.getDishes();
            assertEquals(2, dessertDishes.size());
            assertEquals("Ice Cream", dessertDishes.get(0).getDishName());
            assertEquals("Cookies", dessertDishes.get(1).getDishName());

            List<Potlucker> potluckers = potluck.getPotluckers();
            assertEquals(2, potluckers.size());
            assertEquals("Gianna", potluckers.get(0).getPotluckerName());
            assertEquals("Emily", potluckers.get(1).getPotluckerName());

            List<Dish> dishes = potluck.getDishes();
            assertEquals(4, dishes.size());

            Dish dumplings = dishes.get(0);
            assertEquals("Dumplings", dumplings.getDishName());
            assertEquals("Gianna", dumplings.getPotlucker().getPotluckerName());
            assertEquals(CategoryName.APPETIZER, dumplings.getCategory());
            assertEquals(4, dumplings.getServingSize());

            Dish noodles = dishes.get(1);
            assertEquals("Noodles", noodles.getDishName());
            assertEquals("Emily", noodles.getPotlucker().getPotluckerName());
            assertEquals(CategoryName.APPETIZER, noodles.getCategory());
            assertEquals(4, noodles.getServingSize());

            Dish iceCream = dishes.get(2);
            assertEquals("Ice Cream", iceCream.getDishName());
            assertEquals("Gianna", iceCream.getPotlucker().getPotluckerName());
            assertEquals(CategoryName.DESSERT, iceCream.getCategory());
            assertEquals(2, iceCream.getServingSize());

            Dish cookies = dishes.get(3);
            assertEquals("Cookies", cookies.getDishName());
            assertEquals("Emily", cookies.getPotlucker().getPotluckerName());
            assertEquals(CategoryName.DESSERT, cookies.getCategory());
            assertEquals(2, cookies.getServingSize());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderDishWithInvalidCategory() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderInvalidCategory.json");
            Potluck potluck = reader.read();

            assertTrue(potluck.getDishes().size() < 4);
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
