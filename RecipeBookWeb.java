import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Random;
public class RecipeBookWeb{
    private String title;
    private String detail;
    private Scanner scanner;

    private ArrayList<String>tags;
    private ArrayList<String>ingredients;

    private ArrayList<Recipe>recipeBook;
    public static boolean welcomeTab = false;

    // RecipeBookWeb Initiate Title, Detail, RecipeBook<>, Ingredients<>, Tags<>
    public RecipeBookWeb(){
        scanner = new Scanner(System.in);
        this.title = title;
        this.detail = detail;
        recipeBook = new ArrayList();
        ingredients = new ArrayList();
        tags = new ArrayList();

        
        Recipe hotpot = new Recipe(
                "Sichuan Hotpot",
                "Boil broth and cook ingredients together.",
                4
            );

        hotpot.addIngredient("Beef Slices");
        hotpot.addAmount(500.0);
        hotpot.addMeasurement("g");

        hotpot.addIngredient("Mushrooms");
        hotpot.addAmount(200.0);
        hotpot.addMeasurement("g");

        hotpot.addTag("Chinese-Cuisine");
        hotpot.addTag("Spicy");
        hotpot.addTag("Trending");

        recipeBook.add(hotpot);

        
        Recipe milkshake = new Recipe(
                "Vanilla Milkshake",
                "Blend all ingredients until smooth.",
                2
            );

        milkshake.addIngredient("Milk");
        milkshake.addAmount(2.0);
        milkshake.addMeasurement("cups");

        milkshake.addIngredient("Ice Cream");
        milkshake.addAmount(3.0);
        milkshake.addMeasurement("scoops");

        milkshake.addTag("Dessert");
        milkshake.addTag("Drink");

        recipeBook.add(milkshake);

        
        Recipe brisket = new Recipe(
                "Smoked Beef Brisket",
                "Season and slow cook for several hours.",
                6
            );

        brisket.addIngredient("Brisket");
        brisket.addAmount(2.0);
        brisket.addMeasurement("kg");

        brisket.addTag("BBQ");
        brisket.addTag("Dinner");
        brisket.addTag("Trending");

        recipeBook.add(brisket);

        
        Recipe pizza = new Recipe(
                "Pepperoni Pizza",
                "Bake until the dough hardens.",
                8
            );

        pizza.addIngredient("Pizza Dough");
        pizza.addAmount(1.0);
        pizza.addMeasurement("");

        pizza.addIngredient("Pepperoni");
        pizza.addAmount(20.0);
        pizza.addMeasurement("slices");

        pizza.addTag("Fast-Food");
        pizza.addTag("Italian");
        pizza.addTag("Popular");

        recipeBook.add(pizza);

        
        Recipe onion = new Recipe(
                "Fried Onion Rings",
                "Deep fry until golden brown.",
                4
            );

        onion.addIngredient("Onion");
        onion.addAmount(3.0);
        onion.addMeasurement("");

        onion.addIngredient("Flour");
        onion.addAmount(1.0);
        onion.addMeasurement("cup");

        onion.addTag("Fast-Food");
        onion.addTag("Side-Dish");
        onion.addTag("Crispy");

        recipeBook.add(onion);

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
    //AddPremiumUser to Recipe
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
    //Creating User Interface
    public void addUserInterface(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice !=0){
            System.out.println("Welcome to the Creation User Message");
            System.out.println("Please enter the nae of the user you wish to create");
            System.out.println("1. Create Normal User");
            System.out.println("2. Create Premium User");
            System.out.println("0. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    addUserCommentInRecipe();
                    break;
                case 2:
                    addPremiumUserInRecipe();
                    break;
                case 0:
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
                break;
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
    public void searchRecipeAdvance()
    {
        System.out.println("Please enter a filter ingredient or press enter to skip");
        String filterIngredient = scanner.nextLine();

        System.out.println("Please enter a filter tag or press enter to skip");
        String filterTag = scanner.nextLine();

        ArrayList<Recipe> results = new ArrayList<>();

        for(Recipe recipe : recipeBook)
        {
            boolean foundIngredient =
                filterIngredient.isEmpty() ||
                recipe.getIngredients().contains(filterIngredient);

            boolean foundTag =
                filterTag.isEmpty() ||
                recipe.getTags().contains(filterTag);

            if(foundIngredient && foundTag)
            {
                results.add(recipe);
            }
        }

        System.out.println();
        System.out.println("Sort by Rating?");
        System.out.println("1. Highest to Lowest");
        System.out.println("2. Lowest to Highest");
        System.out.println("3. No Sorting");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch(choice)
        {
            case 1:

                for(int i = 0; i < results.size() - 1; i++)
                {
                    for(int j = 0; j < results.size() - 1 - i; j++)
                    {
                        if(results.get(j).getAverageRating()
                        < results.get(j + 1).getAverageRating())
                        {
                            Recipe temp = results.get(j);
                            results.set(j, results.get(j + 1));
                            results.set(j + 1, temp);
                        }
                    }
                }
                break;

            case 2:

                for(int i = 0; i < results.size() - 1; i++)
                {
                    for(int j = 0; j < results.size() - 1 - i; j++)
                    {
                        if(results.get(j).getAverageRating()
                        > results.get(j + 1).getAverageRating())
                        {
                            Recipe temp = results.get(j);
                            results.set(j, results.get(j + 1));
                            results.set(j + 1, temp);
                        }
                    }
                }
                break;

            case 3:
                System.out.println("No sorting applied.");
                break;

            default:
                System.out.println("Invalid Choice");

        }
        if(results.isEmpty())
        {
            System.out.println("No recipes found.");
        }
        else
        {
            for(Recipe recipe : results)
            {
                System.out.println(recipe.getRecipeAttribute());

                System.out.println("\nReviews:");

                for(User user : recipe.getUsers())
                {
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

        while(choice != 0){
            System.out.println();
            System.out.println("Welcome to the search bar");
            System.out.println("Please enter the name of the recipe you wish to search");
            System.out.println("1. Search Recipe");
            System.out.println("2. Search review of a recipe");
            System.out.println("0. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    searchRecipeAdvance();
                    break;

                case 2:
                    findComment();
                    break;

                case 0:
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
    //Delete Recipe from the RecipeBook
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
            System.out.println("Hello Internet Traveler!");
            System.out.println();
            System.out.println();
            System.out.println("This project introduces new topic such as Inheritance , Case, switch, break and bonus such as do loop and random on the extra");
            System.out.println("The Project RestoWeb/RecipeBookWeb (November 24 2026) is introduced by the Vanier Students, Tyron, Thomas and Vicky. \nIt is a way to figure out the best cases on how to make a RecipeBook Website for the LIA");
            System.out.println("How to play is simple once running the run() method it will print out the interface and its number.");
            System.out.println("You can first type 4 to create a Recipe, the Terminal will ask you on how to proceed such as text, number and etc.");
            System.out.println("The rest of the project it is you to discover the unknowns of the website, are you ready?");
            welcomeTab = true;
        }
    }
    //Welcome screen ReAppear from NeneBug Interaction
    public String welcomeAppearAgain()
    {
        return "Hello Internet Traveler!\n\n"
        + "This project introduces new topics such as Inheritance, "
        + "case, switch, break and bonus topics such as do loops "
        + "and random on the extra.\n\n"
        + "The Project RestoWeb/RecipeBookWeb (November 24 2026) "
        + "was introduced by the Vanier students Tyron, Thomas "
        + "and Vicky.\n"
        + "It is a way to figure out the best cases on how to make "
        + "a RecipeBook website for the LIA.\n\n"
        + "How to play is simple. Once running the run() method "
        + "it will print out the interface and its number.\n"
        + "You can first type 4 to create a Recipe. The terminal "
        + "will ask you how to proceed such as text, number, etc.\n"
        + "The rest of the project is for you to discover. "
        + "Are you ready?";
    }

    //Just Extra

    public void neneInterface(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 0){
            System.out.println();
            Welcome();
            System.out.println("1: Tell me more about you Nene");
            System.out.println("2: Bluh Blah Blah Blaaaah!");
            System.out.println("3: I want to study more the RestoWeb project");
            System.out.println("4: Ding Dong Ding Dong Gamble Time!");
            System.out.println("5: CAT THERAPY");
            System.out.println("6: I have a Gift for u");
            System.out.println("7: Let's Play Rock Paper Scissor");
            System.out.println("0:  Bye Nene");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Well I'm Nene Lee a fellow assistant of the RecipeBookWeb");
                    break;

                case 2:
                    randomBlahBlah();
                    break;

                case 3:
                    System.out.println("PlaceHolder");
                    break;
                case 4:
                    dingDongDingDongGambleTime();
                    break;    
                case 5:
                    cat();
                    break;
                case 6:
                    gift();
                    break; 
                case 7:
                    rockPaperScissor();
                    break; 
                case 0:
                    randomGoodbye();
                    break; 
                default:
                    System.out.println("Ah Ah Ah! Invalid choice, please try again and use the numbers displayed above.");
                    break;
            }

        }

    }
    //The Bug Interface
    public void neneBug(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 0){
            System.out.println();
            System.out.println("Wait, an Issue!? How can I help you?");
            System.out.println("1: Ughh I add a Recipe but when I search the Web can't find the Recipe");
            System.out.println("2: Can you print me the Start menu, I can't find the Interface to show it?");
            System.out.println("3: The web has a Bug");
            System.out.println("4: The web is Glitching!");
            System.out.println("5: EVERYTHING!");
            System.out.println("6: What happens if Recipe has toString() through the Web?");
            System.out.println("0:  Bye Nene");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("My my~ you know the website is case sensitive, right?");
                    break;

                case 2:
                    System.out.println(" Heh Sure do! \n" + welcomeAppearAgain());
                    break;

                case 3:
                    System.out.println("We are actively trying to solve any potential bugs. Thank you for lettign us know");
                    break;
                case 4:
                    System.out.println("Try refreshing the page. If crashes continue, close the website and reopen it.");
                    break;    
                case 5:
                    System.out.println("eh EVERYTHING!? Be more specific so I can help you from your understanding");
                    break;
                case 6:
                    fetchRecipeToString();
                    break;
                case 0: 
                    randomGoodbye();
                    break;
                default:
                    System.out.println("Ah Ah Ah! Invalid choice, please try again and use the numbers displayed above.");
                    break;
            }

        }

    }

    //Randomnize Message of Nene to fill Blah Blah Blah
    public void randomBlahBlah()
    {
        int random = (int)(Math.random() * 5);

        switch(random)
        {
            case 0:
                System.out.println("We've never heard of that problem, we will look into it.");
                break;

            case 1:
                System.out.println("Unfortunately, we're unsure on how to solve this problem. We are working on it.");
                break;

            case 2:
                System.out.println("Our system was unaware of this issue. We will take it into consideration for future updates.");
                break;

            case 3:
                System.out.println("I'm unsure on how to help you. We will try to fix the problem you are having.");
                break;

            case 4:
                System.out.println("Currently, I cannot help you with that. If you have any other issues, feel free to ask us a question.");
                break;
        }
    }
    //When Nene interface do a Goodbye 
    public void randomGoodbye(){
        int random = (int)(Math.random() * 5);

        switch(random)
        {
            case 0:
                System.out.println("If you need more help, contact me anytime. Bye bye");
                break;

            case 1:
                System.out.println("It's been nice talking to you have a wonderful day byee");
                break;

            case 2:
                System.out.println("Feel free to use our support system anytime. Goodbye.");
                break;

            case 3:
                System.out.println("If you ever have more issues, feel free to contact me Nene Lee again. Bye!");
                break;

            case 4:
                System.out.println("Thank you for using our support system. Goodbye!");
                break;
        }

    }
    //Able to fetch Memory address from a Recipe or get ToString()
    public void fetchRecipeToString(){
        System.out.println("We will be looping through Recipe in recipeBook, until recipe.getTitle().equals(title);");
        String title = scanner.nextLine();

        Recipe foundRecipe = null;

        for(Recipe recipe : recipeBook) {
            if(recipe.getTitle().equals(title)) {
                foundRecipe = recipe;
                break;
            }
        }

        if(foundRecipe == null) {
            System.out.println("Oops~! Recipe not found, be sure to make a Recipe through the Interface and come back once you have it");
            return;
        }

        System.out.println("Now Recipe Object, activate the override toString()!");
        System.out.println(foundRecipe);
        System.out.println("You know... foundRecipe has already a toString attach to the print, so it's initial is showing the memory address like @Recipe12224");
    }
    //Gambling Mechanics to see Nene
    public void dingDongDingDongGambleTime()
    {
        Scanner scanner = new Scanner(System.in);
        String choice;

        int commonCount = 0;
        int rareCount = 0;
        int legendaryCount = 0;
        int secretCount = 0;
        int ultimateCount = 0;

        String[] common = {
                "YumYum Nene the Waitress",
                "YumYum Tyron the Cook",
                "FoodCrafter Thomas the Lightbringer",
                "YumYum Vicky the Apprentice",
                "YumYum Neko Nii the Mascot",
                "FoodCrafter Leo the Darkbringer",
                "YumYum YUMS!",
                "FoodCrafter Voyage"
            };

        String[] rare = {
                "FoodCrafter Rize the Shadow",
                "FoodCrafter Fusion",
                "FoodCrafter Choice's",
                "YumYum Confetti Surprise",
                "Azura the Light and Darkness FoodCrafter"
            };

        String[] legendary = {
                "YumYum Giant Welcome",
                "YumYum Super Krew",
                "FoodCrafter's Recipe",
                "StarStruck KaleidoSerpent the Knowledge of FoodCrafter"
            };

        String[] secret = {
                "Amagia the Scarlett FoodCrafter of the Divine Arms",
                "YumYum Omegastar the Oblivion CakeBomb Dragon"
            };

        String[] ultimate = {
                "ELYMS"
            };

        do
        {
            System.out.println("\n==== TIME TO GAMBLE ====");

            for(int i = 1; i <= 10; i++)
            {
                int roll = (int)(Math.random() * 1000) + 1;

                System.out.println("\nPull #" + i);

                if(roll == 1000)
                {
                    int random = (int)(Math.random() * ultimate.length);
                    ultimateCount++;
                    System.out.println("★★★★★ ULTIMATE ★★★★★");
                    System.out.println("You Pulled: " + ultimate[random]);
                }
                else if(roll >= 980)
                {
                    int random = (int)(Math.random() * secret.length);
                    secretCount++;
                    System.out.println("★★★★ SECRET RARE ★★★★");
                    System.out.println("You Pulled: " + secret[random]);
                }
                else if(roll >= 900)
                {
                    int random = (int)(Math.random() * legendary.length);
                    legendaryCount++;
                    System.out.println("★★★ LEGENDARY ★★★");
                    System.out.println("You Pulled: " + legendary[random]);
                }
                else if(roll >= 700)
                {
                    int random = (int)(Math.random() * rare.length);
                    rareCount++;
                    System.out.println("★★ RARE ★★");
                    System.out.println("You Pulled: " + rare[random]);
                }
                else
                {
                    int random = (int)(Math.random() * common.length);
                    commonCount++;
                    System.out.println("★ COMMON ★");
                    System.out.println("You Pulled: " + common[random]);
                }
            }

            System.out.println("\n===== TOTAL COLLECTION =====");
            System.out.println("Common: " + commonCount);
            System.out.println("Rare: " + rareCount);
            System.out.println("Legendary: " + legendaryCount);
            System.out.println("Secret Rare: " + secretCount);
            System.out.println("Ultimate: " + ultimateCount);

            System.out.print("\nRoll another 10-pull? (y/n): ");
            choice = scanner.nextLine();

        }
        while(choice.equalsIgnoreCase("Y"));

        System.out.println("\nThanks for playing!");
    }
    //Able to play Rock Paper Scissor With Nene
    public void rockPaperScissor()
    {
        String choice;

        do
        {
            System.out.println("Nene: Hehe~ There is No Way I'm Going to Lose");
            System.out.println();
            System.out.println("System: Choose your weapon");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissor");

            int player = scanner.nextInt();
            scanner.nextLine();

            int nene = (int)(Math.random() * 3) + 1;

            System.out.println();

            switch(nene)
            {
                case 1:
                    System.out.println("System: Nene chose Rock");
                    break;

                case 2:
                    System.out.println("System: Nene chose Paper");
                    break;

                case 3:
                    System.out.println("System: Nene chose Scissor");
                    break;
            }

            if(player == nene)
            {
                System.out.println("System: It's a Draw!");
                System.out.println("Nene: Pffff That's just luck");
            }
            else if(
            (player == 1 && nene == 3) ||
            (player == 2 && nene == 1) ||
            (player == 3 && nene == 2)
            )
            {
                System.out.println("System: You Win!");
                System.out.println("Nene: WHAT NO WAY!");
            }
            else
            {
                System.out.println("System: Nene Wins!");
                System.out.println("Nene: ふふふ、ねねの勝ちだね～ GG EZ!");
            }

            System.out.println();
            System.out.print("Play again? (y/n): ");
            choice = scanner.nextLine();

        } while(choice.equalsIgnoreCase("Y"));

        System.out.println("Nene: Aww~ Thanks for playing!");
    }
    //Able to welcome User from Nene Interface
    private static void Welcome(){
        System.out.println("Welcome to our support system, Nene!");
        System.out.println();
        System.out.println("Please tell us what issue you are experiencing.");
        System.out.println("If you wish to exit, type goodbye");
    }
    //Able to gift 
    public void gift(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 0){
            System.out.println();
            System.out.println("Oh wow a Gift for me?");
            System.out.println("1: Anime Action Figure");
            System.out.println("2: Crochet");
            System.out.println("3: Recipe");
            System.out.println("4: Cat Food");
            System.out.println("5: Debug Duck Plushie");
            System.out.println("0:  Bye Nene");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("OMG YES! this is EXACTLY what I need for my Action Figure Collection! Thank Youu~");
                    break;

                case 2:
                    System.out.println("A WHAT?! You made this crochet yourself?! I'm putting it right beside my desk. Thank you!");
                    break;

                case 3:
                    System.out.println("A recipe?! Hehe~ I'll add this to my secret collection of favorite dishes." );
                    break;
                case 4:
                    System.out.println("Mr. Whiskers is going to LOVE this. You're officially his favorite human now.");
                    break;    
                case 5:
                    System.out.println("Oh my god..... This might be the source to DEBUG ALL MY CODES!");
                    break;
                case 0: 
                    randomGoodbye();
                    break;
                default:
                    System.out.println("Ah Ah Ah! Invalid choice, please try again and use the numbers displayed above.");
                    break;
            }

        }

    }
    //Able to interact with the Cat
    public void cat(){
        int choice = -1;
        scanner = new Scanner(System.in);

        while(choice != 0){
            System.out.println();
            System.out.println("Nene: Look, it's Mr. Whiskers! What do you want to do with him?");
            System.out.println("1: Pat Mr. Whiskers");
            System.out.println("2: Feed Mr. Whiskers");
            System.out.println("3: Play with Mr. Whiskers");
            System.out.println("4: Hug Mr. Whiskers");
            System.out.println("5: Meow");
            System.out.println("0:  Bye Nene");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    int random1 = (int)(Math.random() * 3);

                    switch(random1){
                        case 0:
                            System.out.println("Mr. Whiskers: Purrrrrrrrrrrr~");
                            break;
                        case 1:
                            System.out.println("System: Mr. Whiskers attack your leg instead");
                            break;
                        case 2:
                            System.out.println("System: Mr. Whiskers doesn't want to be patted right now");
                            break;
                    }
                    break;

                case 2:
                    int random2 = (int)(Math.random() * 3);

                    switch(random2){
                        case 0:
                            System.out.println("Mr. Whiskers: Om nom nom");
                            break;
                        case 1:
                            System.out.println("System: Mr. Whiskers is not hungry right now");
                            break;
                        case 2:
                            System.out.println("Mr. Whiskers: NOM NOM NOM!");
                            break;
                    }
                    break;

                case 3:
                    int random3 = (int)(Math.random() * 3);

                    switch(random3){
                        case 0:
                            System.out.println("System: Mr. Whiskers catches the toy mouse!");
                            break;
                        case 1:
                            System.out.println("System: Mr. Whiskers ignores the toy completely");
                            break;
                        case 2:
                            System.out.println("System: Mr. Whiskers attacks your shoelaces instead");
                            break;
                    }
                    break;
                case 4:
                    int random4 = (int)(Math.random() * 3);

                    switch(random4){
                        case 0:
                            System.out.println("Mr. Whiskers: Purrrrrrrrrrrr~");
                            break;
                        case 1:
                            System.out.println("System: Mr. Whiskers attack your leg instead");
                            break;
                        case 2:
                            System.out.println("System: Mr. Whiskers doesn't want to be hug right now");
                            break;
                    }
                    break;    
                case 5:
                    int random5 = (int)(Math.random() * 4);

                    switch(random5){
                        case 0:
                            System.out.println("Mr. Whiskers: Meow :3");
                            break;
                        case 1:
                            System.out.println("Mr. Whiskers: Mrrrp?");
                            break;
                        case 2:
                            System.out.println("System: Mr. Whiskers stares into your soul.");
                            break;
                        case 3:
                            System.out.println("System: Mr. Whiskers ignores you completely.");
                            break;
                    }
                    break;
                case 0: 
                    System.out.println("System: Mr. Whiskers is taking a nap");
                    break;
                default:
                    System.out.println("Ah Ah Ah! Invalid choice, please try again and use the numbers displayed above.");
                    break;
            }

        }

    }
}