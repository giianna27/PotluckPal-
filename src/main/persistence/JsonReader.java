package persistence;

import model.Potluck.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Referenced from the JsonSerealization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads potluck from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs a reader to read from source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads potluck from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Potluck read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null;
    }

    // EFFECTS: parses workroom from JSON object and returns it
    private Potluck parsePotluck(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: potluck
    // EFFECTS: parses categories from JSON object and adds them to potluck
    private void addCategories(Potluck potluck, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: potluck
    // EFFECTS: parses a category from JSON object and adds them to potluck
    private void addCategory(Potluck potluck, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: category
    // EFFECTS: parses dishes from JSON object and adds them to category
    private void addDishesToCategory(Category category, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: category
    // EFFECTS: parses a dish from JSON object and adds them to category
    private void addDishToCategory(Category category, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: potluck
    // EFFECTS: parses top-level "dishes" array and assigns to categories
    private void addDishesToPotluck(Potluck potluck, JSONObject root) {
        // stub
    }

    // MODIFIES: potluck
    // EFFECTS: parses one top-level dish, ensures cateogry exists, links it
    private void addDishToPotluck(Potluck potluck, JSONObject dishJson) {
        // stub
    }

    // MODIFIES: potluck
    // EFFECTS: parses "potluckers" array and adds them
    private void addPotluckers(Potluck potluck, JSONObject root) {
        // stub
    }

    // MODIFIES: potluck
    // EFFECTS: parses one potlucker and adds them
    private void addPotlucker(Potluck potluck, JSONObject potluckerJson) {
        // stub
    }

    // EFFECTS: return category with given name if present, else null
    private Category findCategory(Potluck potluck, CategoryName name) {
        return null;
    }

    // EFFECTS: put dish into BOTH the cateogry and potluck-wide list
    private void linkDish(Potluck potluck, Category cateogry, Dish dish) {
        // stub
    }

}
