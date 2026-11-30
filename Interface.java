import java.util.Scanner;

public class Interface
{
    private Scanner scanner; 
    public RecipeBookWeb book;
    
    public Interface()
    {
        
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
                
                    break;
                
                case 2:
                    
                    break;
                
                case 3:
                    
                    break;
                
                case 4:
                    
                    break;
                
                case 5:
                    
                    break;
                
                case 6:
                    
                    break;
                
                case 7:
                    
                    break;
                
                case 8:
                    
                    break;
                
                case 9:
                    
                    break;
                
                case 0:
                
                    break;
                
                default:
                    
            }
        }
    }
    
    public void printBook(){
        System.out.println();
        System.out.println("Recipe Book Interface");
        System.out.println("1. View all recipes");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
    }
}