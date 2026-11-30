import java.util.Scanner;

public class Interface
{
    private Scanner scanner; 
    private RecipeBookWeb book = new RecipeBookWeb();
    private Recipe food;
    
    public Interface()
    {
        
    }
    
    public static void main(String[] args){
        Interface app = new Interface();
        app.run();
    }

    public void run()
    {
        int choice = -1;
        scanner = new Scanner(System.in);
        
        while(choice != 0){
            printBook();
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch(choice){
                case 1:
                    book.searchRecipe();
                    break;
                
                case 2:
                    book.printAllRecipeWAttribute();
                    break;
                
                case 3:
                    food.getRecipeAttributeModified();
                    break;
                
                case 4:
                    book.createRecipe();
                    break;
                
                case 5:
                    book.modifyServingRecipePreview();
                    break;
                
                case 6:
                    book.createIngredient();
                    break;
                
                case 7:
                    book.createTag();
                    break;
                
                case 8:
                    book.addUserCommentInRecipe();
                    break;
                
                case 9:
                    book.IWANTSUPPORTFROMNENE();
                    break;
                    
                case 0:
                    System.out.println("Goodbye.");
                    break;
                
                default:
                    System.out.println("Invalid choice.");
                    break; 
            }
        }
    }
    
    public void printBook(){
        System.out.println();
        System.out.println("Recipe Book Interface");
        System.out.println("1. Search bar");
        System.out.println("2. View all recipes");
        System.out.println("3. View servings");
        System.out.println("4. Create a recipe");
        System.out.println("5. Modify a recipe");
        System.out.println("6. Create ingredient");
        System.out.println("7. Create tags");
        System.out.println("8. Add a review");
        System.out.println("9. Support");
        System.out.println("0. Close the book");
    }
}