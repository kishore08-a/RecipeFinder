import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Recipe {


    //used encapsulation to make the variables private and provide public methods for accessing them
    private String name;
    private ArrayList<String> ingredients;
    private ArrayList<String> steps;


    //constructor to initialize the recipe object with name, ingredients and steps
    public Recipe(String name, String[] ingredients, String[] steps) {
        this.name = name;
        this.ingredients = new ArrayList<>(Arrays.asList(ingredients));
        this.steps = new ArrayList<>(Arrays.asList(steps));
    }

    // The dishes (class objects) available in the finder
    public static ArrayList<Recipe> getAllRecipes() {
        ArrayList<Recipe> recipes = new ArrayList<>();
        //Recipe 1



        
        recipes.add(new Recipe("Biriyani",
                //ingredients for Biriyani
                new String[]{"rice", "chicken", "onion", "tomato", "curd", "spices", "ghee"},
                // Steps for making Biriyani
                new String[]{"Wash and soak the rice for 30 minutes.",
                        "Marinate the chicken with curd and spices for 1 hour.",
                        "Fry the onions in ghee until golden brown.",
                        "Add tomato and the marinated chicken; cook for 15 minutes.",
                        "Layer the half-cooked rice over the chicken.",
                        "Cover and cook on low heat (dum) for 20 minutes."}));
        //Recipe 2
        recipes.add(new Recipe("Butter Chicken",
                //ingredients for Butter Chicken
                new String[]{"chicken", "butter", "tomato", "cream", "onion", "spices", "curd"},
                // Steps for making Butter Chicken
                new String[]{"Marinate the chicken with curd and spices.",
                        "Grill or pan-fry the chicken pieces.",
                        "Melt butter and saute the onion and tomato.",
                        "Blend into a smooth gravy.",
                        "Add the chicken and simmer for 10 minutes.",
                        "Stir in the cream and serve hot."}));
        //Recipe 3
        recipes.add(new Recipe("Noodles",
                //ingredients for Noodles
                new String[]{"noodles", "onion", "cabbage", "carrot", "soy sauce", "oil", "garlic"},
                // Steps for making Noodles


                new String[]{"Boil the noodles, drain and toss with a little oil.",
                        "Heat oil and fry the chopped garlic.",
                        "Add onion, cabbage and carrot; stir-fry on high heat.",
                        "Add the noodles and soy sauce.",
                        "Toss well for 2 minutes and serve."}));
        return recipes;
    }

    // Reads the user's ingredients; handles the case where no input is available
    public static ArrayList<String> readIngredients(Scanner sc) {
        ArrayList<String> have = new ArrayList<>();
        try {
            System.out.print("Enter the ingredients you have (comma separated): ");
            for (String item : sc.nextLine().split(",")) {
                if (!item.trim().isEmpty()) have.add(item.trim().toLowerCase());
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nNo input received.");
        }
        return have;
    }

    // Number of the user's ingredients that this recipe uses
    public int countMatches(ArrayList<String> have) {
        int count = 0;
        for (String ing : ingredients) {
            if (have.contains(ing)) count++;
        }
        return count;
    }

    public void display(ArrayList<String> have) {
        System.out.println("\n=== " + name + " (" + countMatches(have) + "/" + ingredients.size()
                + " ingredients matched) ===");
        ArrayList<String> missing = new ArrayList<>();
        for (String ing : ingredients) {
            if (!have.contains(ing)) missing.add(ing);
        }
        System.out.println("Ingredients: " + String.join(", ", ingredients));
        System.out.println("Missing    : " + (missing.isEmpty() ? "none" : String.join(", ", missing)));
        System.out.println("Steps:");
        for (int i = 0; i < steps.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + steps.get(i));
        }
    }

    // Sorts the recipes by number of matching ingredients (highest first) and prints them
    public static void showMatches(ArrayList<String> have) {
        try {
            if (have.isEmpty()) {
                throw new IllegalArgumentException("You must enter at least one ingredient.");
            }
            ArrayList<Recipe> recipes = getAllRecipes();
            recipes.sort((a, b) -> b.countMatches(have) - a.countMatches(have));
            for (Recipe r : recipes) {
                r.display(have);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
