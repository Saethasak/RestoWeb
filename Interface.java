import java.util.Scanner;

public class Interface
{
    private Scanner scanner; 
    private RecipeBookWeb book = new RecipeBookWeb();
    
    public Interface()
    {
        
    }
    
    private static void main(String[] args){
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
                    searchRecipe();
                    break;
                
                case 2:
                    book.printAllRecipeWAttribute();
                    break;
                
                case 3:
                    book.modifyServingRecipePreview();
                    break;
                
                case 4:
                    book.createRecipe();
                    break;
                
                case 5:
                    book.overrideRecipe();
                    break;
                
                case 6:
                    book.viewAllIngredientOrTag();
                    break;
                
                case 7:
                    book.deleteRecipe();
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
                    System.out.println("Invalid choice, plus try again and use the numbers displayed above.");
                    break; 
            }
        }
    }
    
    private void printBook(){
        System.out.println();
        System.out.println("Recipe Book Interface");
        System.out.println("1. Search bar");
        System.out.println("2. View all recipes");
        System.out.println("3. View custom servings");
        System.out.println("4. Create a recipe");
        System.out.println("5. Modify a recipe");
        System.out.println("6. view all ingredient/tag");
        System.out.println("7. Delete Recipe");
        System.out.println("8. Add a review");
        System.out.println("9. Support");
        System.out.println("0. Close the book");
    }
    
    private void searchRecipe()
    {
        int choice = -1;
        scanner = new Scanner(System.in);
        
        while(choice != 0){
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
                    book.findRecipe();
                    break;
                
                case 2:
                    book.findComment();
                    break;
                    
                case 3:
                    System.out.println("Goodbye");
                    run();
                    break;
                    
                default:
                    System.out.println("Invalid choice, plus try again and use the numbers displayed above.");
                    break;
            }
            
        }
    }
}