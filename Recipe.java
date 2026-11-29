import java.util.ArrayList;
import java.util.Scanner;
public class Recipe extends Book{
    
    public Recipe(String title, String detail){
        super(title, detail);
    }
    public String getTitle(){
        return title;
    }
    public ArrayList<Ingredient>addIngredient (Ingredient Ingredient){
    ingredients.add(Ingredient);
    return ingredients;
    }
}