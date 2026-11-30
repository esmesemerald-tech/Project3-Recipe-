public class Notes {
    //Notes for organizingRecipes method:

    // //Converting the reponse from all together into a list
        // JSONArray recipesList = new JSONArray(recipeResponse);

        // //Creating a new Array list to add the names of the recipes into one list:
        // ArrayList<String> recipeNames = new ArrayList<>();
        // ArrayList<String> recipeIds = new ArrayList<>();

        // //Adding the names of the recipe into the list
        // for (int i = 0; i < recipesList.length(); i++){
        //     JSONObject recipe = (JSONObject) recipesList.get(i);
        //     String title = recipe.getString("title");
        //     recipeNames.add(title);
        // }

        // //Adding the Id of the recipe into the list
        // //CHANGE THIS TO WHERE ITS A LIST OF ASKING IT TO GET MULTIPLE STUFF THATS NEEDED RATHER THAN THE ID
        // for (int i = 0; i < recipesList.length(); i++){
        //     JSONObject recipe = (JSONObject) recipesList.get(i);
        //     String ids = Integer.toString(recipe.getInt("id"));
        //     recipeIds.add(ids);
        // }

        // //Displaying the number of recipes found
        // System.out.println("Number of recipes found: " + recipeNames.size());
        // //Printing out each recipe
        // int i = 1;
        // for (String name : recipeNames){
        //     System.out.println(i + "." + name);
        //     i ++;
        // }
        // //Returning the ids of the recipes
        // return recipeIds;
}
