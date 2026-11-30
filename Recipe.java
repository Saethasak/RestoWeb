import java.util.ArrayList;
import java.util.Scanner;
public class Recipe extends RecipeBookWeb{
    private ArrayList<User>users;
    private int servings;
    private ArrayList<Double>amounts;
    private ArrayList<String>measurements;

    //Recipe Initiate All attribute from RecipeBookWeb with an addition of users<>
    public Recipe(String title, String detail, int servings){
        this.title = title;
        this.detail = detail;
        this.servings = servings;
        users = new ArrayList();
        amounts = new ArrayList();
        measurements = new ArrayList();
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
    public String modGetIngredientList(){
        System.out.println("What is the amount of serving you're looking for");
        double changeServingTemp = scanner.nextDouble();
        String ingredientList = "";

        for(int i = 0; i < ingredients.size(); i++){

            if(measurements.get(i).equals("")){
                ingredientList += amounts.get(i)*changeServingTemp/servings + " "
                + ingredients.get(i)
                + "\n";
            }
            else{
                ingredientList += amounts.get(i)*changeServingTemp/servings + " "
                + measurements.get(i) + " "
                + ingredients.get(i)
                + "\n";
            }
        }

        return ingredientList;   
        
    
    } 
    //Modify Serving Recipe Temporary and show Recipe detail
    public String getRecipeAttributeModified(){
        
        return "Title: " + title +
        "\nAverage Rating: " + getAverageRating() +
        "\nTags: " + tags +
        "\nServings: " + servings +
        "\nIngredient:\n" + modGetIngredientList() +
        "\nDetail: " + detail;
    
    
    
    
    }
}
