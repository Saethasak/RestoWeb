import java.util.ArrayList;
import java.util.Scanner;
public class RecipeBookWeb{
    protected String title;
    protected String detail;
    protected Scanner scanner;

    protected ArrayList<String>tags;
    protected ArrayList<String>ingredients;

    protected ArrayList<Recipe>recipeBook;
    public static boolean welcomeTab = false;

    // RecipeBookWeb Initiate Title, Detail, RecipeBook<>, Ingredients<>, Tags<>
    public RecipeBookWeb(){
        scanner = new Scanner(System.in);
        this.title = title;
        this.detail = detail;
        recipeBook = new ArrayList();
        ingredients = new ArrayList();
        tags = new ArrayList();
        howToPlayAndWelcome();
    }
    // Getter Title
    public String getTitle(){
        return title;
    }
    // Getter Detail
    public String getDetail(){
        return detail;
    }
    // Getter for Tag ArrayList
    public ArrayList<String> getTags(){
        return tags;
    }
    //Getter for Ingredient ArrayList
    public ArrayList<String> getIngredients(){
        return ingredients;
    }
    //Getter for Recipe Object
    public ArrayList<Recipe> getRecipes(){
        return recipeBook;
    }
    //Create Recipe directly in RecipeBookWeb
    public void createRecipe(){
        System.out.println("Please name your Recipe Title");
        String title = scanner.nextLine();
        System.out.println("Please describe the Recipe");
        String detail = scanner.nextLine();
        System.out.println("Please enter the number of servings");
        int servings = scanner.nextInt();
        scanner.nextLine();
        Recipe recipe = new Recipe(title, detail, servings);
        recipeBook.add(recipe);
        System.out.println("Recipe has been added to the Recipe Book");
    }
    //Create Ingredient directly in RecipeBookWeb
    public void createIngredient(){
        System.out.println("Please Create the ingredient");
        String ingredient = scanner.nextLine();
        ingredients.add(ingredient);
        System.out.println("Ingredient has been added to the Recipe Book");
    }
    //Create Tag directly in RecipeBookWeb
    public void createTag(){
        System.out.println("Please Create the tag");
        String tag = scanner.nextLine();
        tags.add(tag);
        System.out.println("Tag has been added to the Recipe Book");
    }
    // Print all existing Tag in RecipeBookWeb
    public void printAllTag(){
        for(String tag: tags){
            System.out.println(tag);
        }
    }
    // Print all existing Ingredient in RecipeBookWeb
    public void printAllIngredient(){
        for(String ingredient: ingredients){
            System.out.println(ingredient);
        }
    }
    //Print all existing Recipe and their details
    public void printAllRecipeWAttribute(){
        for(Recipe recipe: recipeBook){
            System.out.println(recipe.getRecipeAttribute());
            System.out.println("----------------------------");
        }
    }
    //Print all Comment from a Recipe Title
    public void printAllCommentFromRecipe(){
        System.out.println("Please enter an existing Recipe Title");

        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Recipe not found");
            return;
        }

        for(User user : foundRecipe.getUsers()){
            System.out.println(user.getUserAttribute());
            System.out.println("-------------------");
        }

    }
    // Bring existing Ingredient in Recipe
    public void addIngredientInRecipe() {

        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Recipe not found");
            return;
        }

        System.out.println("Please enter an existing Ingredient");
        String nameIngredient = scanner.nextLine();

        String foundIngredient = null;

        for(String ingredient : ingredients) {
            if(ingredient.equals(nameIngredient)) {
                foundIngredient = ingredient;
                break;
            }
        }

        if(foundIngredient == null) {
            System.out.println("Ingredient not found");
            return;
        }

        if(foundRecipe.getIngredients().contains(foundIngredient)) {
            System.out.println("Ingredient already exists in recipe.");
            return;
        }
        System.out.println("Please enter the amount of ingredient");
        Double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Please enter the measurement of amount or press Enter to ignore");
        String measurement = scanner.nextLine();

        foundRecipe.addIngredient(foundIngredient);
        foundRecipe.addAmount(amount);
        foundRecipe.addMeasurement(measurement);

        System.out.println("Ingredient, Amount and Measurement added successfully");
    }
    //Bring existing Tag in Recipe
    public void addTagInRecipe() {
        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Recipe not found");
            return;
        }

        System.out.println("Please enter an existing Tag");
        String nameTag = scanner.nextLine();

        String foundTag = null;

        for(String tag : tags) {
            if(tag.equals(nameTag)) {
                foundTag = tag;
                break;
            }
        }

        if(foundTag == null) {
            System.out.println("Tag  not found");
            return;
        }

        if(foundRecipe.getTags().contains(foundTag)) {
            System.out.println("Tag already exists in recipe.");
            return;
        }

        foundRecipe.addTag(foundTag);

        System.out.println("Tag added successfully");

    }
    //Bring Comment to a Recipe
    public void addUserCommentInRecipe(){
        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Recipe not found");
            return;
        }
        System.out.println("Please Enter your User Name UvU");
        String userName = scanner.nextLine();
        System.out.println("Please Enter your Rating between 0 and 5");
        int rating = scanner.nextInt();
        if(rating < 0 || rating > 5){
            System.out.println("Invalid Rating Score 0,0");
            return;
        }
        scanner.nextLine();
        System.out.println("Please Enter your Commentary UvU");
        String commentary = scanner.nextLine();

        User user = new User(userName, rating, commentary);
        foundRecipe.addUser(user);
        System.out.println("User's Comment added sucessfully");
    }
    //Search a Recipe by its Tag, Serving and/or Ingredient
    public void searchRecipe(){}
    //Print a Existing Recipe and Modify their Serving
    public void modifyServingRecipePreview(){
        System.out.println("Please enter an existing Recipe Title");

        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Recipe not found");
            return;
        }
        String x = foundRecipe.getRecipeAttributeModified();
        System.out.println(x); 
    }
    //How to Play once the System Launch
    public void howToPlayAndWelcome(){
        if(welcomeTab == false){
            System.out.println("Welcome Internet Traveler :3 \n\n");

            String author = "Author: Tyron, Thomas and Vicky";
            String date = "Date: November 24, 2026";
            String desc = "Desc: This virtual recipe book will allow you to discover new delicacies to discover and enjoy!";

            System.out.println(author + "\n" + date + "\n" + desc);
            welcomeTab = true;
        }
    }
    //Just Extra
    public void IWANTSUPPORTFROMNENE(){}
}