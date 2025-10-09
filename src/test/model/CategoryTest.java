package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import model.Dishes.Category;
import model.Dishes.CategoryName;
import model.Dishes.Dish;
import model.Dishes.Potlucker;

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
        testDish1 = new Dish("Fries", testPotlucker2, CategoryName.APPETIZER, 2);
        testDish2 = new Dish("Vodka", testPotlucker1, CategoryName.DRINK, 4);
        testDish3 = new Dish("Redbull", testPotlucker1, CategoryName.DRINK, 8);
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");
        dishesAppetizers = new Category(CategoryName.APPETIZER);
        dishesDrinks = new Category(CategoryName.DRINK);
    }

    @Test
    void testConstructor() {
        assertEquals(CategoryName.APPETIZER, dishesAppetizers.getCategory());
        assertTrue(dishesDrinks.getDishes().isEmpty());
        
    }
    @Test
    void testAddDish(Dish dish) {
        dishesAppetizers.addDish(testDish1);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));
        dishesAppetizers.addDish(testDish2);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));
        assertEquals(null, dishesAppetizers.getDishes().get(1));
        dishesDrinks.addDish(testDish2);
        assertEquals(testDish2, dishesDrinks.getDishes().get(0));
    }

    @Test
    void testRemoveDish() {
        dishesAppetizers.addDish(testDish1);
        assertEquals(testDish1, dishesAppetizers.getDishes().get(0));
        dishesAppetizers.removeDish(testDish1);
        assertEquals(null, dishesAppetizers.getDishes().get(0));

        dishesDrinks.addDish(testDish2);
        dishesDrinks.addDish(testDish3);
        assertEquals(testDish2, dishesDrinks.getDishes().get(0));
        dishesDrinks.removeDish(testDish2);
        assertEquals(testDish3, dishesDrinks.getDishes().get(0));
        assertEquals(null, dishesDrinks.getDishes().get(1));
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
    void testFindDish(String dishName) {
        dishesAppetizers.addDish(testDish1);
        assertEquals("Fries (APPETIZER) - 2 servings. Brought by Abby.", dishesAppetizers.findDish("Fries"));
        assertEquals(null, dishesAppetizers.findDish("Vodka"));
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
