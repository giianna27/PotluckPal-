package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Potluck.Category;
import model.Potluck.CategoryName;
import model.Potluck.Dish;
import model.Potluck.Potluck;
import model.Potluck.Potlucker;

import java.time.LocalDate;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class PotluckTest {
    private Potlucker testPotlucker1;
    private Potlucker testPotlucker2;
    private Category dishesAppetizers;
    private Category dishesDrinks;
    private Potluck potluck1;
    private Dish testDish1;
    private Dish testDish2;

    @BeforeEach
    void runBefore() {
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");
        testDish1 = new Dish("Fries", testPotlucker2, CategoryName.APPETIZER, 2);
        testDish2 = new Dish("Vodka", testPotlucker1, CategoryName.DRINK, 4);
        dishesAppetizers = new Category(CategoryName.APPETIZER);
        dishesDrinks = new Category(CategoryName.DRINK);
        potluck1 = new Potluck("Halloween Potluck", LocalDate.of(2025, 10, 31));
    }

    @Test
    void testConstructor() {
        assertEquals("Halloween Potluck", potluck1.getPotluckName());
        assertEquals(LocalDate.of(2025, 10, 31), potluck1.getDate());
        assertTrue(potluck1.getCategories().isEmpty());
        assertTrue(potluck1.getPotluckers().isEmpty());
        assertEquals(0, potluck1.getNumDishesTotal());
    }

    @Test
    void testFindPotlucker() {
        assertTrue(potluck1.getPotluckers().isEmpty());
        potluck1.addPotlucker(testPotlucker1);
        assertFalse(potluck1.getPotluckers().isEmpty());
        assertEquals(1, potluck1.getPotluckers().size());
        assertEquals(testPotlucker1, potluck1.findPotlucker("Jenise"));
        assertEquals(null, potluck1.findPotlucker("Abby"));
        potluck1.addPotlucker(testPotlucker2);
        assertEquals(2, potluck1.getPotluckers().size());
        assertEquals(testPotlucker2, potluck1.findPotlucker("Abby"));
        assertEquals(null, potluck1.findPotlucker("Gianna"));
    }

    @Test
    void testSetPotluckName() {
        potluck1.setPotluckName("Potluck");
        assertEquals("Potluck", potluck1.getPotluckName());
        potluck1.setPotluckName("");
        assertEquals("Potluck", potluck1.getPotluckName());
    }

    @Test
    void testSetDate() {
        potluck1.setDate(LocalDate.of(2030, 10, 31));
        assertEquals(LocalDate.of(2030, 10, 31), potluck1.getDate());
        potluck1.setDate(LocalDate.of(2000, 10, 31));
        assertEquals(LocalDate.of(2030, 10, 31), potluck1.getDate());
    }

    @Test
    void testAddCategory() {
        assertTrue(potluck1.getCategories().isEmpty());
        potluck1.addCategory(dishesAppetizers);
        assertEquals(dishesAppetizers, potluck1.getCategories().get(0));
        potluck1.addCategory(dishesAppetizers);
        assertEquals(1, potluck1.getCategories().size());
        potluck1.addCategory(dishesDrinks);
        assertEquals(dishesDrinks, potluck1.getCategories().get(1));
    }

    @Test
    void testAddDish() {
        assertTrue(potluck1.getDishes().isEmpty());
        potluck1.addDish(testDish1);
        assertEquals(testDish1, potluck1.getDishes().get(0));
        potluck1.addDish(testDish2);
        assertEquals(testDish2, potluck1.getDishes().get(1));
    }

    @Test
    void testAddPotlucker() {
        assertTrue(potluck1.getPotluckers().isEmpty());
        potluck1.addPotlucker(testPotlucker1);
        assertEquals(testPotlucker1, potluck1.getPotluckers().get(0));
    }

    @Test
    void testRemovePotlucker() {
        assertTrue(potluck1.getPotluckers().isEmpty());
        potluck1.addPotlucker(testPotlucker1);
        assertEquals(testPotlucker1, potluck1.getPotluckers().get(0));
        potluck1.removePotlucker(testPotlucker1);
        assertFalse(potluck1.getPotluckers().contains(testPotlucker1));
        assertTrue(potluck1.getPotluckers().isEmpty());
        potluck1.addPotlucker(testPotlucker1);
        potluck1.addPotlucker(testPotlucker2);
        potluck1.removePotlucker(testPotlucker1);
        assertFalse(potluck1.getPotluckers().contains(testPotlucker1));
        assertEquals(testPotlucker2, potluck1.getPotluckers().get(0));
    }

}
