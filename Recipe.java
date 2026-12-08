import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashSet;
public class Recipe {
    private String title;
    private String detail;
    private Scanner scanner;
    private static Scanner staticScannerforNene;
    private ArrayList<User>users;
    private int servings;
    private ArrayList<Double>amounts;
    private ArrayList<String>measurements;
    private ArrayList<String>tags;
    private ArrayList<String>ingredients;

    //Recipe Initiate All attribute from RecipeBookWeb with an addition of users<>
    public Recipe(String title, String detail, int servings){
        this.title = title;
        this.detail = detail;
        this.servings = servings;
        ingredients = new ArrayList();
        tags = new ArrayList();
        users = new ArrayList();
        amounts = new ArrayList();
        measurements = new ArrayList();
        scanner = new Scanner(System.in);
        staticScannerforNene = new Scanner(System.in);
    }
    //getter Title
    public String getTitle(){
        return title;
    }
    //Calculation Average of a Recipe rating (Total of User Rating / Number of User)
    public double getAverageRating(){
        int total = 0;
        if(users.size()==0){
            return 0;
        }
        for(User user: users){
            total+= user.getRating();
        }
        return (double) total / users.size();
    }
    //getter for User Object in Recipe
    public ArrayList<User> getUsers(){
        return users;
    }
    //Adding ingredient object in Recipe
    public ArrayList<String>addIngredient (String ingredient){
        ingredients.add(ingredient);
        return ingredients;
    }
    //Adding Tag object in Recipe
    public ArrayList<String>addTag(String tag){
        tags.add(tag);
        return tags;
    }
    //Adding User object in Recipe
    public ArrayList<User>addUser(User user){
        users.add(user);
        return users;
    }
    //Adding amounts in Recipe
    public ArrayList<Double>addAmount(Double amount){
        amounts.add(amount);
        return amounts;
    }
    //Adding measurement in Recipe
    public ArrayList<String>addMeasurement(String measurement){
        measurements.add(measurement);
        return measurements;
    }
    //Recipe's detail
    public String getRecipeAttribute(){
        return "Title: " + title +
        "\nAverage Rating: " + getAverageRating() +
        "\nTags: " + tags +
        "\nServings: " + servings +
        "\nIngredient:\n" + getIngredientList() +
        "\nDetail: " + detail;
    }
    //A Recipe Ingredient detail like Amount, Ingredient and Measurement (Measurement if it is empty change space)
    public String getIngredientList(){
        String ingredientList = "";

        for(int i = 0; i < ingredients.size(); i++){

            if(measurements.get(i).equals("")){
                ingredientList += amounts.get(i) + " "
                + ingredients.get(i)
                + "\n";
            }
            else{
                ingredientList += amounts.get(i) + " "
                + measurements.get(i) + " "
                + ingredients.get(i)
                + "\n";
            }
        }

        return ingredientList;
    }
    //A Recipe Ingredient detail like Amount, Ingredient and Modify Measurement (Measurement if it is empty change space)
    public String modGetIngredientList(double newServing){
        String ingredientList = "";

        for(int i = 0; i < ingredients.size(); i++){
            double modifiedAmount =
                amounts.get(i) * newServing / servings;

            if(measurements.get(i).equals("")){
                ingredientList += modifiedAmount + " "
                + ingredients.get(i)
                + "\n";
            }
            else{
                ingredientList += modifiedAmount + " "
                + measurements.get(i) + " "
                + ingredients.get(i)
                + "\n";
            }
        }

        return ingredientList;
    }
    //Modify Serving Recipe Temporary and show Recipe detail
    public String getRecipeAttributeModified(double newServing){
        return "Title: " + title +
        "\nAverage Rating: " + getAverageRating() +
        "\nTags: " + tags +
        "\nServings: " + newServing +
        "\nIngredient:\n" + modGetIngredientList(newServing) +
        "\nDetail: " + detail;
    }

    public void setServings(int servings){
        this.servings = servings;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setDetail(String detail){
        this.detail = detail;
    }

    public ArrayList<Double> getAmounts(){
        return amounts;
    }

    public ArrayList<String> getMeasurements(){
        return measurements;
    }

    public ArrayList<String> getTags(){
        return tags;
    }

    public ArrayList<String> getIngredients(){
        return ingredients;
    }

    @Override
    public String toString()
    {
        return getRecipeAttribute();
    }

    public static void nenePractice1(){
        System.out.println("He~He~ Let's understand equals()! by using A Hashset name recipeSet storing Recipe!");
        System.out.println("Oh ho~ ho~ we created a new Recipe(String Cake");
        System.out.println("And new Recipe(String Ramen)");
        System.out.println("Objectif: Found existing name");
        HashSet<Recipe> recipeSet =
            new HashSet<Recipe>();

        Recipe recipe1 = new Recipe( "Cake", "Sweet Dessert", 4);
        Recipe recipe2 = new Recipe("Ramen","Delicious Texture", 1);

        recipeSet.add(recipe1);
        recipeSet.add(recipe2);
        System.out.println("Please enter a title to search:");
        boolean found = false;
        String title = staticScannerforNene.nextLine();
        for(Recipe recipe: recipeSet){
            if(recipe.getTitle().equals(title)){
                found = true;
                System.out.println("Mhm~! " + title + " is found! by using getTitle() -> equals() method!");
                break;
            }
        }
        if(!found){
            System.out.println("Mmmph~! " + title + " is not found! by using getTitle() -> equals() method!");
        }
        System.out.println("Hehe~ We searched by comparing recipe titles with String.equals().");

        System.out.println("Notice that we compared Strings returned by getTitle(), not Recipe objects directly.");

        System.out.println("This allows us to find matching recipe names regardless of which Recipe object stores them.");

        System.out.println("Mhm~ HashSet can prevent duplicate objects when equals() and hashCode() are properly overridden.");
    }
}
