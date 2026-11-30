import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;

public class RecipeApp {
    public static void main(String[] args) throws Exception {
        //Asking the user to search and ingredient
        System.out.println("Please enter an ingredient to search for recipes: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        String response = recipeSearch(userInput(scanner));

        HashMap<String, String> recipes = organizingRecipes(response);

        String selected = selectingRecipe(recipes, scanner);

        recipeDetails(selected);

        scanner.close();
    }

    public static String userInput(Scanner scanner){
        String ingredient = scanner.nextLine();
        //Returning userinput
        return ingredient.trim().toLowerCase();
    }

    //checking if the user's input can be searched
    public static String recipeSearch(String ingredient) throws IOException, InterruptedException {
        //Importing the API 
        //Fix this where it's not hardcoded if possible.
        String apiKey = "b411b9d9ed3c41dc83046d3f4cc0db24";
        
        String apiUrl = "https://api.spoonacular.com/recipes/findByIngredients?" + "ingredients=" + ingredient + "&apiKey=" + apiKey;
        HttpClient client  = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(apiUrl)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        //System.out.println("Response testing: " + response.body());

        //Checking if the response is successful
        if (response.statusCode() == 200) {
            System.out.println("API request successful!");
            return response.body();
            // Process the response data here
        } else {
            System.out.println("API request failed with status code: " + response.statusCode());
            return "";
        }
    }

    //Using a hashmap to keep the title and description together
    public static HashMap<String, String> organizingRecipes(String recipeResponse) throws Exception {
        //Creating a new HashMap to add the names and description
        HashMap<String, String> recipeDetails = new HashMap<>();

        //Check if the response from recipeSearch method is empty
        if (recipeResponse == null || recipeResponse.isEmpty()){
            System.out.println("No recipe data available.");
            return recipeDetails; 
        }

        //Converting the response from recipeSearch into a list
        JSONArray recipesList = new JSONArray(recipeResponse);

        //Using a for loop to go though the recipe and putting it into the HashMap
        for (int i = 0; i < recipesList.length(); i++){
            JSONObject recipe = (JSONObject) recipesList.get(i);
            recipeDetails.put(recipe.getString("title"), Integer.toString(recipe.getInt("id")));
        }

        //Printing out what was found
        System.out.println("Number of recipes found: " + recipeDetails.size());
        for (String details : recipeDetails.keySet()){
            System.out.println(details);
        }
        return recipeDetails;
    }

    //Having the user pick the recipe
    public static String selectingRecipe(HashMap<String, String> recipes, Scanner scanner){
        //Check if the HashMap is empty first 
        if (recipes.isEmpty()){
            System.out.println("No recipes are available to select");
            return "";
        } else {
            System.out.println("Enter title to see recipe: ");

            String userPicked = scanner.nextLine().trim();

            while(!recipes.containsKey(userPicked)){
                System.out.println("Uh oh. Seems like that's not on the list. Please enter a valid title: ");
                userPicked = scanner.nextLine().trim();
            }

            return recipes.get(userPicked);
        }
    }

    //A method where it displays all the details of the recipe
    public static void recipeDetails(String recipeID) throws IOException, InterruptedException{
        //Checking if recipeID has something first
        if (recipeID == null || recipeID.isEmpty()){
            System.out.println("Nothing was selected.");
            return;
        }

        //Getting the information from spoonacular again this time from new url
        String apiKey = "b411b9d9ed3c41dc83046d3f4cc0db24";
        String apiUrl = "https://api.spoonacular.com/recipes/" + recipeID + "/information?apiKey=" + apiKey;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(apiUrl)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        //Checking if response is successful
        if (response.statusCode() == 200){
            //Having a JSONObject to get recipe details
            JSONObject recipe = new JSONObject(response.body());

            //Printing out the details
            //Printing title
            System.out.println("\n --- " + recipe.getString("title") + "---");
            //Printing time in minutes
            System.out.println("Time amount: " + recipe.optInt("readyInMinutes") + " minutes");
            //Getting the ingredients
            JSONArray ingredients = recipe.getJSONArray("extendedIngredients");
            //Printing the ingredients
            System.out.println("\nIngredients: ");

            for (int i = 0; i < ingredients.length(); i++){
                JSONObject ingredient = ingredients.getJSONObject(i);
                System.out.println("- " + ingredient.getString("original"));
            }

            //printing out the instructions for the recipe
            System.out.println("\nInstructions:");
            System.out.println(recipe.optString("instructions", ""));

        } else {
            System.out.println("Failed to retrieve recipe details");
            System.out.println("Status code: " + response.statusCode());
        }
    }
}