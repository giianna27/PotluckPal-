package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Dishes.Dish;
import model.Dishes.Potlucker;
import model.Dishes.CategoryName;

public class DishTest {
    private Dish testDish1; 
    private Dish testDish2;
    private Potlucker testPotlucker1;
    private Potlucker testPotlucker2;
    
    @BeforeEach
    void runBefore() {
        testDish1 = new Dish("Fries", testPotlucker2, CategoryName.APPETIZER, 2);
        testDish2 = new Dish("Vodka", testPotlucker1, CategoryName.DRINK, 4);
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");

    }

    @Test 
    void testConstructor() {
        assertEquals("Fries", testDish1.getDishName());
        assertEquals(testPotlucker2, testDish1.getPotlucker());
        assertEquals(CategoryName.APPETIZER, testDish1.getCategory());
        assertEquals(2, testDish1.getServingSize());
    }

    @Test
    void testSetServingSize(int servingSize) {
        testDish1.setServingSize(9);
        assertEquals(9, testDish1.getServingSize());
        testDish1.setServingSize(0);
        assertEquals(9, testDish1.getServingSize());
    }

    @Test 
    void testCreateLabel() {
        assertEquals("Fries (APPETIZER) - 2 servings. Brought by Abby.", testDish1.createLabel());
        assertEquals("Vodka (DRINK) - 4 servings. Brought by Jenise.", testDish2.createLabel());
    }
}
