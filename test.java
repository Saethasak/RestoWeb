
/**
 * public void searchRecipeAdvance(){
        boolean foundIngredient = false;
        boolean foundTag = false;
        
        
        System.out.println("Please enter a filter ingredient or press enter to skip");
        String filterIngredient = scanner.nextLine();
        if(filterIngredient.contains(recipeBook.getTags())|| filterIngredient == ""){
            foundIngredient = true;
        }
        System.out.println("Please enter a filter tag or press enter to skip");
        String filterTag = scanner.nextLine();
        if(filterTags.contains(getIngredients())|| filterTags == ""){
            foundIngredient = true;
        }
        
        for(Recipe recipe: recipeBook){
            if(foundRecipe&&foundIngredient&&foundTag){
                printAllRecipeWAttribute();
            }
        
        }
    }
 */
public class test
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class test
     */
    public test()
    {
        // initialise instance variables
        x = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
}