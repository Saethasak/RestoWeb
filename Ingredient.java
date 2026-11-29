
/**
 * Write a description of class Ingredient here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredient
{
    private String nameIngredient;
    //Ingredient initiate ingredient Name
    public Ingredient(String nameIngredient){
        this.nameIngredient = nameIngredient;
    }
    //getter Ingredient
    public String getNameIngredient(){
        return nameIngredient;
    }
    //Reason why @Ingredient12121212 wont be inside on printAllingredient Method
    @Override
    public String toString(){
        return nameIngredient;
    }
}