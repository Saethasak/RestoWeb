import java.util.ArrayList;
import java.util.Scanner;
public class Recipe extends RecipeBookWeb{
    private ArrayList<User>users;
    //Recipe Initiate All attribute from RecipeBookWeb with an addition of users<>
    public Recipe(String title, String detail){
        super(title, detail);
        users = new ArrayList();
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
    public ArrayList<Ingredient>addIngredient (Ingredient ingredient){
        ingredients.add(ingredient);
        return ingredients;
    }
    //Adding Tag object in Recipe
    public ArrayList<Tag>addTag(Tag tag){
        tags.add(tag);
        return tags;
    }
    //Adding User object in Recipe
    public ArrayList<User>addUser(User user){
        users.add(user);
        return users;
    }
    //Recipe's detail
    public String getRecipeAttribute(){
        return "Title: " + title +
        "\nAverage Rating: " + getAverageRating() +
        "\nTags: " + tags +
        "\nIngredients: " + ingredients +
        "\nDetail: " + detail;
    }

}
