package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Potluck.Category;
import model.Potluck.CategoryName;
import model.Potluck.Dish;
import model.Potluck.Potlucker;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CategoryTest {
    private Dish testDish1;
    private Dish testDish2;
    private Dish testDish3;
    private Potlucker testPotlucker1;
    private Potlucker testPotlucker2;
    private Category dishesAppetizers;
    private Category dishesDrinks;

    @BeforeEach
    void runBefore() {
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");
        testDish1 = new Dish("Fries", testPotlucker2, CategoryName.APPETIZER, 2);
        testDish2 = new Dish("Vodka", testPotlucker1, CategoryName.DRINK, 4);
        testDish3 = new Dish("Redbull", testPotlucker1, CategoryName.DRINK, 8);
        dishesAppetizers = new Category(CategoryName.APPETIZER);
        dishesDrinks = new Category(CategoryName.DRINK);
    }

    @Test
    void testConstructor() {
        assertEquals(CategoryName.APPETIZER, dishesAppetizers.getCategory());
        assertTrue(dishesDrinks.getDishes().isEmpty());
        assertEquals(0, dishesAppetizers.getNumDishes());
        assertEquals(0, dishesDrinks.getNumDishes());

    }

    @Test
    void testAddDish() {
        dishesAppetizers.addDish(testDish1);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));

        dishesAppetizers.addDish(testDish2);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));
        assertFalse(dishesAppetizers.getDishes().contains(testDish2));
        dishesDrinks.addDish(testDish2);
        assertEquals(testDish2, dishesDrinks.getDishes().get(0));
    }

    @Test
    void testRemoveDish() {
        dishesAppetizers.addDish(testDish1);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));
        dishesAppetizers.removeDish(testDish1);
        assertFalse(dishesAppetizers.getDishes().contains(testDish1));
        dishesAppetizers.removeDish(testDish2);

        dishesDrinks.addDish(testDish2);
        dishesDrinks.addDish(testDish3);
        assertEquals(testDish2, dishesDrinks.getDishes().get(0));
        dishesDrinks.removeDish(testDish2);
        assertEquals(testDish3, dishesDrinks.getDishes().get(0));
        assertFalse(dishesDrinks.getDishes().contains(testDish2));
    }

    @Test
    void testGetNumDishes() {
        assertEquals(0, dishesDrinks.getDishes().size());
        dishesDrinks.addDish(testDish2);
        assertEquals(1, dishesDrinks.getDishes().size());
        dishesDrinks.addDish(testDish3);
        assertEquals(2, dishesDrinks.getDishes().size());
    }

    @Test
    void testFindDish() {
        dishesAppetizers.addDish(testDish1);
        assertEquals("Fries (APPETIZER) - 2 serving(s). Brought by Abby.", dishesAppetizers.findDish("Fries"));
        assertEquals("Dish not found in this category.", dishesAppetizers.findDish("Vodka"));
    }

    @Test
    void testHasDishes() {
        assertFalse(dishesAppetizers.hasDishes());
        dishesAppetizers.addDish(testDish1);
        assertTrue(dishesAppetizers.hasDishes());
        dishesAppetizers.removeDish(testDish1);
        assertFalse(dishesAppetizers.hasDishes());
    }

}
