import java.util.Scanner;

public class Interface
{
    private Scanner scanner; 
    
    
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
                
                
            }
        }
    }
    
    public void printBook(){
        
    }
}