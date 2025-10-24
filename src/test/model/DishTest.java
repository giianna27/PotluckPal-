package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Potluck.CategoryName;
import model.Potluck.Dish;
import model.Potluck.Potlucker;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class DishTest {
    private Dish testDish1;
    private Dish testDish2;
    private Potlucker testPotlucker1;
    private Potlucker testPotlucker2;
    private CategoryName categoryName;

    @BeforeEach
    void runBefore() {
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");
        testDish1 = new Dish("Fries", testPotlucker2, CategoryName.APPETIZER, 2);
        testDish2 = new Dish("Vodka", testPotlucker1, CategoryName.DRINK, 4);
    }

    @Test
    void testConstructorWithAllFields() {
        testDish1.setCategory(categoryName.APPETIZER);
        testDish1.setDishName("Fries");
        testDish1.setPotlucker(testPotlucker2);
        assertEquals("Fries", testDish1.getDishName());
        assertEquals(testPotlucker2, testDish1.getPotlucker());
        assertEquals(CategoryName.APPETIZER, testDish1.getCategory());
        assertEquals(2, testDish1.getServingSize());
    }

    @Test
    void testConstructorWithNameOnly() {
        Dish dish = new Dish("Dumplings");
        assertEquals("Dumplings", dish.getDishName());
        assertNull(dish.getPotlucker());
        assertNull(dish.getCategory());
        assertEquals(0, dish.getServingSize());
    }

    @Test
    void testSetServingSize() {
        testDish1.setServingSize(9);
        assertEquals(9, testDish1.getServingSize());
        testDish1.setServingSize(0);
        assertEquals(9, testDish1.getServingSize());
    }

    @Test
    void testCreateLabel() {
        assertEquals("Fries (APPETIZER) - 2 serving(s). Brought by Abby.", testDish1.createLabel());
        assertEquals("Vodka (DRINK) - 4 serving(s). Brought by Jenise.", testDish2.createLabel());
    }
}
