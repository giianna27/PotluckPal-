package persistence;

import model.Potluck.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.json.*;

// Referenced from the JsonSerealization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads potluck from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs a reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads potluck from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Potluck read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePotluck(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses workroom from JSON object and returns it
    private Potluck parsePotluck(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String dateString = jsonObject.getString("date");
        LocalDate date = LocalDate.parse(dateString);
        Potluck potluck = new Potluck(name, date);

        addCategories(potluck, jsonObject);
        addPotluckers(potluck, jsonObject);
        addDishes(potluck, jsonObject);

        return potluck;
    }

    // MODIFIES: potluck
    // EFFECTS: parses categories from JSON object and adds them to potluck
    private void addCategories(Potluck potluck, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("categories");
        for (Object json : jsonArray) {
            JSONObject nextCategory = (JSONObject) json;
            addCategory(potluck, nextCategory);
        }
    }

    // MODIFIES: potluck
    // EFFECTS: parses a category from JSON object and adds them to potluck
    private void addCategory(Potluck potluck, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        CategoryName categoryName = CategoryName.valueOf(name);
        Category category = new Category(categoryName);

        // JSONArray dishesArray = jsonObject.getJSONArray("dishes");
        // for (Object json : dishesArray) {
        //     JSONObject nextDish = (JSONObject) json;
        //     String dishName = nextDish.getString("name");
        //     Dish dish = new Dish(dishName);
        //     category.addDish(dish);
        // }

        potluck.addCategory(category);
    }

    // MODIFIES: category
    // EFFECTS: parses dishes from JSON object and adds them to category
    // private void addDishesToCategory(Category category, JSONObject jsonObject) {
    //     JSONArray jsonArray = jsonObject.getJSONArray("dishes");
    //     for (Object json : jsonArray) {
    //         JSONObject nextDish = (JSONObject) json;
    //         addDishToCategory(category, nextDish);
    //     }
    // }

    // MODIFIES: category
    // EFFECTS: parses a dish from JSON object and adds them to category
    // private void addDishToCategory(Category category, JSONObject jsonObject) {
    //     String dishName = jsonObject.getString("name");
    //     String potluckerName = jsonObject.getString("potlucker");
    //     String catName = jsonObject.getString("categoryName");
    //     int servingSize = jsonobject.getInt("servingSize");

    //     Potlucker potlucker = new Potlucker(potluckerName);
    //     CategoryName categoryName = CategoryName.valueOf(catName);

    //     Dish dish = new Dish(name, potlucker);
    //     category.addDish(dish);
    // }

    // MODIFIES: potluck
    // EFFECTS: parses top-level "dishes" array and assigns to categories
    private void addDishes(Potluck potluck, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("dishes");
        for (Object json : jsonArray) {
            JSONObject nextDish = (JSONObject) json;
            addDish(potluck, nextDish);
        }
    }

    // MODIFIES: potluck
    // EFFECTS: parses one top-level dish, ensures cateogry exists, links it
    private void addDish(Potluck potluck, JSONObject dishJson) {
        String name = dishJson.getString("name");
        String potluckerName = dishJson.getString("potlucker");
        String catName = dishJson.getString("categoryName");
        int servingSize = dishJson.getInt("servingSize");

        Potlucker potlucker = new Potlucker(potluckerName);
        CategoryName categoryName = CategoryName.valueOf(catName);

        Dish dish = new Dish(name, potlucker, categoryName, servingSize);

        Category category = findCategory(potluck, categoryName);
        if (category != null) {
            linkDish(potluck, category, dish);
        } else {
            System.out.println("\nPlease pick a valid category.");
        }
    }

    // MODIFIES: potluck
    // EFFECTS: parses "potluckers" array and adds them
    private void addPotluckers(Potluck potluck, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("potluckers");
        for (Object json : jsonArray) {
            JSONObject nextPotlucker = (JSONObject) json;
            addPotlucker(potluck, nextPotlucker);
        }
    }

    // MODIFIES: potluck
    // EFFECTS: parses one potlucker and adds them
    private void addPotlucker(Potluck potluck, JSONObject potluckerJson) {
        String name = potluckerJson.getString("name");
        Potlucker potlucker = new Potlucker(name);
        potluck.addPotlucker(potlucker);
    }

    // EFFECTS: return category with given name if present, else null
    private Category findCategory(Potluck potluck, CategoryName name) {
        for (Category category : potluck.getCategories()) {
            if (category.getCategory().equals(name)) {
                return category;
            }
        }
        return null;
    }

    // EFFECTS: put dish into BOTH the cateogry and potluck-wide list
    private void linkDish(Potluck potluck, Category category, Dish dish) {
        category.addDish(dish);
        potluck.addDish(dish);
    }

}
