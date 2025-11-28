# My Personal Project: Potluck Planner 

## General Overview and Rationale 
My Potluck Planner will be an application that helps large groups of friends efficiently and successfully plan 
a potluck with a diverse range and abundant amount of food. Users will be able to add the items they plan to 
bring into the Java program and organize the dishes in categories such as appetizers, vegetarian, carbohydrate-heavy, 
meat, drinks, alcoholic-drinks, desserts, cutlery, games, snacks, etc. Once items are stored in the data base, 
users will be able to access the information to see what their friends plan to bring, which categories are lacking
in dishes, and who is bringing a certain dish. This will help people plan what dishes they want to bring and ensure 
there is a diversity of items so the meal is enjoyable and complete. This application will help friend groups save 
time and miscommunication issues and make the overall potluck experience more optimal! 

## Anticipated Features 
- logging the dish you are bringing, serving size, and category it belongs to
- changing the details of the dish 
- labelling which person is bringing which dish
- retrieve a list of foods in each category
- returning the person who is bringing a certain dish 
- checking if a dish is already in a category 

## Personal Interest 
This project is of interest to me because I planned two potlucks with a rather large group of friends over the 
summer and it was definitely tricky trying to coordinate the different types of dishes we wanted to bring. It was an organizational hassle to make sure we had a good variety of food, that there would be no duplicates, and that we had 
enough supplies (cutlery, plates, games, etc.) to make everything work. Potlucks are one of my favourite things to do 
with friends and they come in so many different forms that I know a lot of people would benefit from such an application! 

## User Stories
- As a User, I want to be able to add a dish to a certain category 
- As a User, I want to be able to add a dish to the list of dishes in the whole potluck. 
- As a User, I want to be able to view a list of dishes that are part of a certain category. 
- As a User, I want to check if a dish is already in the list of all dishes. 
- As a User, I want to check if a category has any dishes
- As a User, I want to create a Potluck event where people can add themselves as an attendee and add the dishes they 
  plan to bring
- As a User, I want to be have the option to save the data I stored in a Potluck to file
- As a User, I want to be have the option to reload and resume the Potluck that I created earlier  

# Instructions for End User

- You can view the panel that displays the Dishes that have already been added to the Potluck Categories by navigating to the "Categories" tab and selecting which category you would like to view the dishes for, each one will display a different list of dishes depending on the category that was assigned to the dish upon creation 
- You can add multiple potluckers to the potluck by navigating to the "Potluckers" tab and clicking the "Create Poltucker" button, which will then prompt you to create a potlucker by inputting their name, which will then add then to the list of potluckers on the tab 
- You can generate add multiple dishes to the potluck by navigating to the "Dishes" tab and clicking the "Create Dish" button, which will generate a series of prompts for the dish that you want to create, and it will add that dish to the table in the tab that displays the details the user just inputted about the dish 
- You can locate my visual component by running the application to see the splash screen and navigating to the main screen to see the icons on the tabs and option panes when creating new Potluckers and new Dishes
- You can save the state of my application by clicking the "Save Potluck" button at the bottom of the screen in the "Potluck Info" tab 
- You can reload the state of my application by clicking the "Load Potluck" button on the welcome page that appears after the splash screen upon opening the app

# Phase 4: Task 2
This potluck has been named: Gianna's Potluck on Wed Nov 26 22:52:11 PST 2025
The date of this potluck has been set as:2026-01-27 on Wed Nov 26 22:52:11 PST 2025
Emily has been added as a potlucker to the potluck. on Wed Nov 26 22:52:17 PST 2025
Jeremy has been added as a potlucker to the potluck. on Wed Nov 26 22:52:20 PST 2025
Grace has been added as a potlucker to the potluck. on Wed Nov 26 22:52:24 PST 2025
Sonya has been added as a potlucker to the potluck. on Wed Nov 26 22:52:26 PST 2025
Beef curry udon has been added as a dish to the potluck. on Wed Nov 26 22:53:09 PST 2025
Cupcakes has been added as a dish to the potluck. on Wed Nov 26 22:53:28 PST 2025
Sweet potato fries has been added as a dish to the potluck. on Wed Nov 26 22:54:09 PST 2025
Potluck has been saved. on Wed Nov 26 22:54:12 PST 2025

# Phase 4: Task 3
Given more time, I would improve the design of PotluckPal by refactoring the duplicate code in my UI classes. PotluckPal and PotluckGUI share many of the same functionalities that are used when users build their potlucks. The error messages would be a good component to abstract, as they are the same for both the terminal UI and the GUI, and it would make the implementation of these error messages more convinient and consistent. The duplication manifests in both structure and logic, as there are multiple instances where the methods implement the function of adding dishes to the potluck, adding potluckers to the potluck, and adding dishes to categories. Another part to refactor would be adding the iterator pattern to to Potluck to iterate over dishes. Currently, Potluck accesses Dishes through getDishes(), which exposes the internal list, so adding the iterator pattern would allow for-each loops without accessing internal state directly. 
