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
import java.util.ArrayList;
import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class PotluckerTest {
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
        dishesAppetizers = new Category(CategoryName.APPETIZER);
        dishesDrinks = new Category(CategoryName.DRINK);
        potluck1 = new Potluck("Halloween Potluck", LocalDate.of(2025,10,31));
        testDish1 = new Dish("Dumplings", testPotlucker1, CategoryName.APPETIZER, 5);
        testDish2 = new Dish("Nestea", testPotlucker2, CategoryName.DRINK, 4);
    }

    @Test
    void testConstructor() {
        assertEquals("Jenise", testPotlucker1.getPotluckerName());
        assertFalse(testPotlucker1.attendance());
    }

    @Test
    void testAddDishToPotlucker() {
        assertTrue(testPotlucker1.getPotluckerDishes().isEmpty());
        testPotlucker1.addDishToPotlucker(testDish1);
        assertEquals(1, testPotlucker1.getPotluckerDishes().size());
        assertTrue(testPotlucker1.getPotluckerDishes().contains(testDish1));
        testPotlucker1.addDishToPotlucker(testDish1);
        assertEquals(1, testPotlucker1.getPotluckerDishes().size());
        assertEquals(testDish1, testPotlucker1.getPotluckerDishes().get(0));
        testPotlucker1.addDishToPotlucker(testDish2);
        assertEquals(2, testPotlucker1.getPotluckerDishes().size());
        assertEquals(testDish2, testPotlucker1.getPotluckerDishes().get(1));
    }

    @Test
    void testAttendance() {
        assertFalse(testPotlucker1.attendance());
    }

    @Test
    void testConfirmAttendance() {
        assertFalse(testPotlucker1.attendance());
        testPotlucker1.confirmAttendance();
        assertTrue(testPotlucker1.attendance());
    }

    @Test 
    void testCancelAttendance() {
        assertFalse(testPotlucker1.attendance());
        testPotlucker1.cancelAttendance();
        assertFalse(testPotlucker1.attendance());

        testPotlucker1.confirmAttendance();
        assertTrue(testPotlucker1.attendance());
        testPotlucker1.cancelAttendance();
        assertFalse(testPotlucker1.attendance());
    }

}