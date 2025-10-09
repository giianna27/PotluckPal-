package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import model.Dishes.Category;
import model.Dishes.CategoryName;
import model.Dishes.Dish;
import model.Dishes.Potluck;
import model.Dishes.Potlucker;

public class PotluckTest {
    private Potlucker testPotlucker1;
    private Potlucker testPotlucker2;
    private Category dishesAppetizers;
    private Category dishesDrinks;
    private Potluck potluck1;

    @BeforeEach
    void runBefore() {
        testPotlucker1 = new Potlucker("Jenise");
        testPotlucker2 = new Potlucker("Abby");
        dishesAppetizers = new Category(CategoryName.APPETIZER);
        dishesDrinks = new Category(CategoryName.DRINK);
        potluck1 = new Potluck("Halloween Potluck", LocalDate.of(2025,10,31));
    }

    @Test
    void testConstructor() {
        assertEquals("Halloween Potluck", potluck1.getPotluckName());
        assertEquals(LocalDate.of(2025,10,31), potluck1.getDate());
        assertTrue(potluck1.getCategories().isEmpty());
        assertTrue(potluck1.getPotluckers().isEmpty());
    }

    @Test
    void testSetPotluckName(String potluckName) {
        potluck1.setPotluckName("Potluck");
        assertEquals("Potluck", potluck1.getPotluckName());
        potluck1.setPotluckName("");
        assertEquals("Potluck", potluck1.getPotluckName());
    }

    @Test
    void testSetDate() {
        potluck1.setDate(LocalDate.of(2030,10,31));
        assertEquals(LocalDate.of(2030,10,31), potluck1.getDate());
        potluck1.setDate(LocalDate.of(2000, 10, 31));
        assertEquals(LocalDate.of(2030,10,31), potluck1.getDate());
    }

    @Test
    void testAddCategory() {
        assertEquals(null, potluck1.getCategories().get(0));
        potluck1.addCategory(dishesAppetizers);
        assertEquals(dishesAppetizers, potluck1.getCategories().get(1));
        potluck1.addCategory(dishesDrinks);
        assertEquals(dishesDrinks, potluck1.getCategories().get(2));
    }

    @Test
    void testAddPotlucker() {
        assertEquals(null, potluck1.getPotluckers().get(0));
        potluck1.addPotlucker(testPotlucker1);
        assertEquals(testPotlucker1, potluck1.getPotluckers().get(0));
    }

    @Test
    void testRemovePotlucker() {
        assertEquals(null, potluck1.getPotluckers().get(0));
        potluck1.addPotlucker(testPotlucker1);
        assertEquals(testPotlucker1, potluck1.getPotluckers().get(0));
        potluck1.removePotlucker(testPotlucker1);   
        assertEquals(null, potluck1.getPotluckers().get(0));
        potluck1.addPotlucker(testPotlucker1);
        potluck1.addPotlucker(testPotlucker2);
        potluck1.removePotlucker(testPotlucker1);  
        assertEquals(testPotlucker2, potluck1.getPotluckers().get(0));
    }

}
