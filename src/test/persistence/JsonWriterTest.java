package persistence;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.potluck.Category;
import model.potluck.CategoryName;
import model.potluck.Dish;
import model.potluck.Potluck;
import model.potluck.Potlucker;
import model.potluck.Potluck.*;

// Referenced from the JsonSerealization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPotluck() {
        try {
            Potluck potluck = new Potluck("Empty Potluck", LocalDate.parse("2025-11-11"));
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPotluck.json");
            writer.open();
            writer.write(potluck);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPotluck.json");
            potluck = reader.read();
            assertEquals("Empty Potluck", potluck.getPotluckName());
            assertEquals(LocalDate.parse("2025-11-11"), potluck.getDate());
            assertEquals(0, potluck.getCategories().size());
            assertEquals(0, potluck.getDishes().size());
            assertEquals(0, potluck.getPotluckers().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPotluck() {
        try {
            Potluck potluck = new Potluck("My Potluck", LocalDate.parse("2025-11-11"));

            Category appetizer = new Category(CategoryName.APPETIZER);
            Category dessert = new Category(CategoryName.DESSERT);
            potluck.addCategory(appetizer);
            potluck.addCategory(dessert);

            Potlucker gianna = new Potlucker("Gianna");
            Potlucker emily = new Potlucker("Emily");
            potluck.addPotlucker(gianna);
            potluck.addPotlucker(emily);

            Dish dumplings = new Dish("Dumplings", gianna, CategoryName.APPETIZER, 4);
            Dish noodles = new Dish("Noodles", emily, CategoryName.APPETIZER, 4);
            Dish iceCream = new Dish("Ice Cream", gianna, CategoryName.DESSERT, 2);
            Dish cookies = new Dish("Cookies", emily, CategoryName.DESSERT, 2);

            appetizer.addDish(dumplings);
            appetizer.addDish(noodles);
            dessert.addDish(iceCream);
            dessert.addDish(cookies);

            potluck.addDish(dumplings);
            potluck.addDish(noodles);
            potluck.addDish(iceCream);
            potluck.addDish(cookies);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPotluck.json");
            writer.open();
            writer.write(potluck);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPotluck.json");
            potluck = reader.read();

            assertEquals("My Potluck", potluck.getPotluckName());
            assertEquals(LocalDate.parse("2025-11-11"), potluck.getDate());
            assertEquals(2, potluck.getCategories().size());
            assertEquals(2, potluck.getPotluckers().size());
            assertEquals(4, potluck.getDishes().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
