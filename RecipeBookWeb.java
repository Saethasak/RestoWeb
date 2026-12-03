import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Random;
import java.util.Iterator;
public class RecipeBookWeb{
    private String title;
    private String detail;
    private Scanner scanner;

    private ArrayList<String>tags;
    private ArrayList<String>ingredients;

    private ArrayList<Recipe>recipeBook;
    public static boolean welcomeTab = false;

    private static Scanner reader;
    private static HashMap<String, String> responseMap;
    private static ArrayList<String> defaultResponses;
    private static Random randomGenerator;
    private static ArrayList<String> exitResponses;

    // RecipeBookWeb Initiate Title, Detail, RecipeBook<>, Ingredients<>, Tags<>
    public RecipeBookWeb(){
        scanner = new Scanner(System.in);
        this.title = title;
        this.detail = detail;
        recipeBook = new ArrayList();
        ingredients = new ArrayList();
        tags = new ArrayList();
        howToPlayAndWelcome();
        responseMap = new HashMap<>();
        defaultResponses = new ArrayList<>();
        randomGenerator = new Random();
        exitResponses = new ArrayList<>();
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

        // Add Ingredients
        String choice = "y";

        while(choice.equalsIgnoreCase("y")){
            System.out.println("Would you like to add an ingredient? (y/n)");
            choice = scanner.nextLine();

            if(choice.equalsIgnoreCase("y")){
                System.out.println("Enter ingredient name");
                String ingredient = scanner.nextLine();

                System.out.println("Enter amount");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                System.out.println("Enter measurement or press Enter to ignore");
                String measurement = scanner.nextLine();

                recipe.addIngredient(ingredient);
                recipe.addAmount(amount);
                recipe.addMeasurement(measurement);

                // Optional: add to global ingredient list
                if(!ingredients.contains(ingredient)){
                    ingredients.add(ingredient);
                }
            }
        }

        // Add Tags
        choice = "y";

        while(choice.equalsIgnoreCase("y")){
            System.out.println("Would you like to add a tag? (y/n)");
            choice = scanner.nextLine();

            if(choice.equalsIgnoreCase("y")){
                System.out.println("Enter tag");
                String tag = scanner.nextLine();

                recipe.addTag(tag);

                // Optional: add to global tag list
                if(!tags.contains(tag)){
                    tags.add(tag);
                }
            }
        }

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

        tags.clear();

        for(Recipe recipe : recipeBook){

            for(String tag :
            recipe.getTags()){

                if(!tags.contains(tag)){
                    tags.add(tag);
                }
            }
        }

        for(String tag : tags){
            System.out.println(tag);
        }
    }

    public void printAllIngredient(){

        ingredients.clear();

        for(Recipe recipe : recipeBook){

            for(String ingredient :
            recipe.getIngredients()){

                if(!ingredients.contains(
                    ingredient)){

                    ingredients.add(
                        ingredient
                    );
                }
            }
        }

        for(String ingredient : ingredients){
            System.out.println(ingredient);
        }
    }
    //Print all existing Recipe and their details
    public void printAllRecipeWAttribute(){
        for(Recipe recipe : recipeBook){
            System.out.println(recipe.getRecipeAttribute());

            System.out.println("\nReviews:");

            for(User user : recipe.getUsers()){
                System.out.println(user.getUserAttribute());
                System.out.println("-------------------");
            }

            System.out.println("----------------------------");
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
        //PlaceHolder for Premium User
        System.out.println("Please Enter your name");
        String userName = scanner.nextLine();
        System.out.println("Please Enter your Rating between 0 and 5");
        int rating = scanner.nextInt();
        if(rating < 0 || rating > 5){
            System.out.println("Invalid Rating Score 0,0");
            return;
        }
        scanner.nextLine();
        System.out.println("Please Enter your Commentary");
        String commentary = scanner.nextLine();

        User user = new User(userName, rating, commentary);
        foundRecipe.addUser(user);
        System.out.println("User's Comment added sucessfully");
    }

    public void addPremiumUserInRecipe(){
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
        //PlaceHolder for Premium User
        System.out.println("Please Enter your name");
        String userName = scanner.nextLine();
        System.out.println("Please Enter your Rating between 0 and 5");
        int rating = scanner.nextInt();
        if(rating < 0 || rating > 5){
            System.out.println("Invalid Rating Score 0,0");
            return;
        }
        scanner.nextLine();
        System.out.println("Please Enter your Commentary");
        String commentary = scanner.nextLine();

        System.out.println("Please Enter your Premium Banner B3");
        String premiumBanner = scanner.nextLine();

        PremiumUser user = new PremiumUser(userName, rating, commentary, premiumBanner);
        foundRecipe.addUser(user);
        System.out.println("Premium User's Comment added sucessfully");

    
    }

    public void addUserInterface(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice !=3){
            System.out.println("Welcome to the Creation User Message");
            System.out.println("Please enter the nae of the user you wish to create");
            System.out.println("1. Create Normal User");
            System.out.println("2. Create Premium User");
            System.out.println("3. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    addUserCommentInRecipe();
                    break;
                case 2:
                    addPremiumUserInRecipe();
                    break;
                case 3:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice, plus try again and use the numbers displayed above.");
                    break;

            
            
            }
        
        }
    }
    //Search a Recipe by its Tag, Serving and/or Ingredient
    private void searchRecipe()
    {
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 3){
            System.out.println();
            System.out.println("Welcome to the search bar");
            System.out.println("Please enter the name of the recipe you wish to search");
            System.out.println("1. Find a recipe");
            System.out.println("2. Search review of a recipe");
            System.out.println("3. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    findRecipe();
                    break;

                case 2:
                    findComment();
                    break;

                case 3:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice, plus try again and use the numbers displayed above.");
                    break;
            }

        }
    }

    //Print a Existing Recipe and Modify their Serving
    public void modifyServingRecipePreview(){
        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook){
            if(recipe.getTitle().equals(title)){
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null){
            System.out.println("Recipe not found");
            return;
        }

        System.out.println("What is the amount of servings you're looking for?");
        double newServing = scanner.nextDouble();
        scanner.nextLine();

        System.out.println(
            foundRecipe.getRecipeAttributeModified(newServing)
        );
    }
    //Create Tag or Ingredient :3
    public void viewAllIngredientOrTag(){

        System.out.println("1. View All Ingredients");
        System.out.println("2. View All Tags");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch(choice){

            case 1:
                printAllIngredient();
                break;

            case 2:
                printAllTag();
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    //Modified Existing Recipe //VuV// OVERRIDE TIME! 
    public void overrideRecipe(){
        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook){
            if(recipe.getTitle().equals(title)){
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null){
            System.out.println("Recipe not found");
            return;
        }

        int choice = -1;

        while(choice != 0){
            System.out.println();
            System.out.println("1. Override Title");
            System.out.println("2. Override Detail");
            System.out.println("3. Override Serving");
            System.out.println("4. Add Ingredient Entry");
            System.out.println("5. Add Tag");
            System.out.println("6. Remove Ingredient Entry");
            System.out.println("7. Remove Tag");
            System.out.println("0. Return");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){

                case 1:
                    System.out.println("Enter New Title");
                    foundRecipe.setTitle(scanner.nextLine());
                    System.out.println("Title Updated");
                    break;

                case 2:
                    System.out.println("Enter New Detail");
                    foundRecipe.setDetail(scanner.nextLine());
                    System.out.println("Detail Updated");
                    break;

                case 3:
                    System.out.println("Enter New Serving");
                    foundRecipe.setServings(scanner.nextInt());
                    scanner.nextLine();
                    System.out.println("Serving Updated");
                    break;

                case 4:
                    System.out.println("Enter Ingredient");
                    String ingredient = scanner.nextLine();

                    System.out.println("Enter Amount");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Enter Measurement or press Enter to ignore");
                    String measurement = scanner.nextLine();

                    foundRecipe.addIngredient(ingredient);
                    foundRecipe.addAmount(amount);
                    foundRecipe.addMeasurement(measurement);

                    if(!ingredients.contains(ingredient)){
                        ingredients.add(ingredient);
                    }

                    System.out.println("Ingredient Entry Added");
                    break;

                case 5:
                    System.out.println("Enter Tag");
                    String tag = scanner.nextLine();

                    foundRecipe.addTag(tag);

                    if(!tags.contains(tag)){
                        tags.add(tag);
                    }

                    System.out.println("Tag Added");
                    break;

                case 6:

                    for(int i = 0;
                    i < foundRecipe.getIngredients().size();
                    i++){

                        System.out.println(
                            (i + 1) + ". "
                            + foundRecipe.getIngredients().get(i)
                        );
                    }

                    System.out.println(
                        "Select Ingredient Number To Remove"
                    );

                    int index = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if(index >= 0 &&
                    index < foundRecipe.getIngredients().size()){

                        foundRecipe.getIngredients().remove(index);
                        foundRecipe.getAmounts().remove(index);
                        foundRecipe.getMeasurements().remove(index);

                        System.out.println(
                            "Ingredient Entry Removed"
                        );
                    }
                    else{
                        System.out.println(
                            "Invalid Selection"
                        );
                    }

                    break;

                case 7:

                    for(String existingTag :
                    foundRecipe.getTags()){

                        System.out.println(existingTag);
                    }

                    System.out.println(
                        "Enter Tag To Remove"
                    );

                    String tagToRemove =
                        scanner.nextLine();

                    if(foundRecipe.getTags()
                    .remove(tagToRemove)){

                        System.out.println(
                            "Tag Removed"
                        );
                    }
                    else{
                        System.out.println(
                            "Tag Not Found"
                        );
                    }

                    break;

                case 0:
                    System.out.println("Returning...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    //The actual search Recipe by filter tags, ingredient, servings
    public void searchRecipeAdvance(){

        System.out.println("Please enter a filter ingredient or press enter to skip");
        String filterIngredient = scanner.nextLine();

        System.out.println("Please enter a filter tag or press enter to skip");
        String filterTag = scanner.nextLine();

        boolean foundIngredient = (filterIngredient.isEmpty() ||
                getIngredients().contains(filterIngredient));

        boolean foundTag =  filterTag.isEmpty() ||
            getTags().contains(filterTag);

        for(Recipe recipe: recipeBook){
            if(foundIngredient && foundTag){
                System.out.println(recipe.getRecipeAttribute());

                System.out.println("\nReviews:");

                for(User user : recipe.getUsers()){
                    System.out.println(user.getUserAttribute());
                    System.out.println("-------------------");
                }

                System.out.println("----------------------------");

            }

        }                    

    }
    //The searchrecipe Interface UwU
    public void searchRecipeInterface()
    {
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 3){
            System.out.println();
            System.out.println("Welcome to the search bar");
            System.out.println("Please enter the name of the recipe you wish to search");
            System.out.println("1. Find a recipe");
            System.out.println("2. Search review of a recipe");
            System.out.println("3. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    searchRecipeAdvance();
                    break;

                case 2:
                    findComment();
                    break;

                case 3:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice, please try again and use the numbers displayed above.");
                    break;
            }

        }
    }
    //Used to find a recipe for the search bar.
    public void findRecipe(){
        System.out.println("Please enter an existing recipe title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook){
            System.out.println(recipe.getRecipeAttribute());

            System.out.println("----------------------------");
            if(foundRecipe == null){
                System.out.println("Recipe not found");
                return;
            }
        }

    }
    //Used to find a comment for the search bar.
    public void findComment(){
        System.out.println("Please enter an existing recipe title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook){
            if(recipe.getTitle().equals(title)){
                foundRecipe = recipe;
                break;
            }

            for(User user : recipe.getUsers()){
                System.out.println(user.getUserAttribute());
                System.out.println("-------------------");
            }

            if(foundRecipe == null){
                System.out.println("Recipe not found");
                return;
            }   
        }

    }
    //Delete Recipe By Elyms NTE >,<
    public void deleteRecipe(){
        System.out.println("Please enter an existing Recipe Title");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook){
            if(recipe.getTitle().equals(title)){
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null){
            System.out.println("Recipe not found");
            return;
        }

        System.out.println("Delete " +
            foundRecipe.getTitle() +
            "? (y/n)");

        String confirm = scanner.nextLine();

        if(confirm.equalsIgnoreCase("y")){
            recipeBook.remove(foundRecipe);
            System.out.println("Recipe deleted successfully");
        }
        else{
            System.out.println("Deletion cancelled");
        }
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
    public void IWANTSUPPORTFROMNENE(){
        boolean finished = false;
        Welcome();
        while(!finished){
            HashSet<String> input = getInput();
            if(input.contains("goodbye")){
                finished = true;
            }
            else {
                String response = generateResponse(input);
                System.out.println(response);
            }
        }
        Goodbye();
    }

    private static void Welcome(){
        System.out.println("Welcome to our support system, Nene!");
        System.out.println(" ");
        System.out.println("Please tell us what issue you are experiencing.");
        System.out.println("If you wish to exit, type goodbye");
    }

    private static String Goodbye(){
        return pickExitResponses();
    }

    private static void fillExitResponses(){
        exitResponses.add("Thank you for using our support system. Goodbye!");
        exitResponses.add("Feel free to use our support system anytime. Goodbye.");
        exitResponses.add("If you ever have issues, feel free to contact Nene again. Bye!");
    }

    private static HashSet<String> getInput(){
        String inputLine = reader.nextLine().trim().toLowerCase();
        Scanner splitter = new Scanner(inputLine);
        HashSet<String> words = new HashSet<>();
        while(splitter.hasNext()){
            words.add(splitter.next());
        }
        return words;
    }

    private static String generateResponse(HashSet<String> words){
        for (String word : words){
            String response = responseMap.get(word);
            if(response != null){
                return response;
            }
        }
        return pickDefaultResponse();
    }

    private static void fillResponseMap(){
        responseMap.put("crash","The crash may have been a problem on your side. Try refreshing the page.");
        responseMap.put("slow","It may be due to your hardware. Make sure to close background apps that may be the cause of the program running slowly.");
        responseMap.put("bug","We are actively trying to solve any potential bugs. Thank you for lettign us know.");
        responseMap.put("crashes","The crashes may have been a problem on your side. Try refreshing the page. If crashes continue, close the website and reopen it.");
        responseMap.put("start","There are instructions on how to use this website in the README. Please read it if you are having trouble with entering the website.");
        responseMap.put("use","Using the website should be fairly easy. Input the number of the function you'd like to use and follow the instruction(s).");
    }

    private static void fillDefaultResponses(){
        defaultResponses.add("We've never heard of that problem, we will look into it.");
        defaultResponses.add("Unfortunately, we're unsure on how to solve this problem. We are working on it.");
        defaultResponses.add("Our system was unaware of this issue. We will take it into consideration for future updates.");
        defaultResponses.add("I'm unsure on how to help you. We will try to fix the problem you are having.");
        defaultResponses.add("Currently, I cannot help you with that. If you have any other issues, feel free to ask us a question.");
    }

    private static String pickDefaultResponse(){
        int index = randomGenerator.nextInt(defaultResponses.size());
        return defaultResponses.get(index);
    }

    private static String pickExitResponses(){
        int index = randomGenerator.nextInt(exitResponses.size());
        return exitResponses.get(index);
    }
}