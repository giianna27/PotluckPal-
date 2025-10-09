package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import model.Dishes.Category;
import model.Dishes.CategoryName;
import model.Dishes.Potluck;
import model.Dishes.Potlucker;

public class PotluckerTest {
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
        assertEquals("Jenise", testPotlucker1.getPotluckerName());
        assertFalse(testPotlucker1.attendance());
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