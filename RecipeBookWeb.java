import java.util.ArrayList;
import java.util.Scanner;
public class RecipeBookWeb{
    protected String title;
    protected String detail;
    protected Scanner scanner;

    protected ArrayList<Tag>tags;
    protected ArrayList<Ingredient>ingredients;

    protected static ArrayList<Recipe>recipeBook;

    // RecipeBookWeb Initiate Title, Detail, RecipeBook<>, Ingredients<>, Tags<>
    public RecipeBookWeb(String title, String detail){
        scanner = new Scanner(System.in);
        this.title = title;
        this.detail = detail;
        recipeBook = new ArrayList();
        ingredients = new ArrayList();
        tags = new ArrayList();

    }
    // Getter Title
    public String getTitle(){
        return title;
    }
    // Getter Detail
    public String getDetail(){
        return detail;
    }
    // Getter for Tag Object
    public ArrayList<Tag> getTags(){
        return tags;
    }
    //Getter for Ingredient Object
    public ArrayList<Ingredient> getIngredients(){
        return ingredients;
    }
    //Getter for Recipe Object
    public static ArrayList<Recipe> getRecipes(){
        return recipeBook;
    }
    //Create Recipe directly in RecipeBookWeb
    public void createRecipe(){
        System.out.println("Please name your Recipe Title");
        String title = scanner.nextLine();
        System.out.println("Please describe the Recipe");
        String detail = scanner.nextLine();

        Recipe recipe = new Recipe(title, detail);
        recipeBook.add(recipe);
        System.out.println("Recipe has been added to the Recipe Book");
    }
    //Create Ingredient directly in RecipeBookWeb
    public void createIngredient(){
        System.out.println("Please Create the ingredient");
        String nameIngredient = scanner.nextLine();
        Ingredient ingredient = new Ingredient(nameIngredient);
        ingredients.add(ingredient);
        System.out.println("Ingredient has been added to the Recipe Book");
    }
    //Create Tag directly in RecipeBookWeb
    public void createTag(){
        System.out.println("Please Create the ingredient");
        String nameTag = scanner.nextLine();
        Tag tag = new Tag(nameTag);
        tags.add(tag);
        System.out.println("Tag has been added to the Recipe Book");
    }
    // Print all existing Tag in RecipeBookWeb
    public void printAllTag(){
        for(Tag tag: tags){
            System.out.println(tag);
        }
    }
    // Print all existing Ingredient in RecipeBookWeb
    public void printAllIngredient(){
        for(Ingredient ingredient: ingredients){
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

        Ingredient foundIngredient = null;

        for(Ingredient ingredient : ingredients) {
            if(ingredient.getNameIngredient().equals(nameIngredient)) {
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

        foundRecipe.addIngredient(foundIngredient);

        System.out.println("Ingredient added successfully");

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

        Tag foundTag = null;

        for(Tag tag : tags) {
            if(tag.getNameTag().equals(nameTag)) {
                foundTag = tag;
                break;
            }
        }

        if(foundTag == null) {
            System.out.println("Tag  not found");
            return;
        }

        if(foundRecipe.getIngredients().contains(foundTag)) {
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
        System.out.println("Please Enter your Rating between 1 and 5");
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

    
}