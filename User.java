
/**
 * Write a description of class User here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class User
{
    protected String userName;
    protected String commentary;
    protected int rating;    
    //User Initiate with Their Username, rating and their comment
    public User(String userName, int rating, String commentary){
        this.userName = userName;
        this.rating = rating;
        this.commentary = commentary;
    }
    //getter for UserName
    public String getUserName(){
        return userName;
    }
    //getter for commentary
    public String getCommentary(){
        return commentary;
    }
    //getter for rating
    public int getRating(){
        return rating;
    }
    //The User's comment detail
    public String getUserAttribute(){
    return "User: " + userName +
    "\nRating: " + rating +"/5" +
    "\nCommentary: " + commentary;
    }
    
    @Override
    public String toString()
    {
        return getUserAttribute();
    }
    public static void nenePractice2(){
        System.out.println("He~He~ Let's understand equals()! by using An Array of userDataSample storing User!");
        System.out.println("Here are the Name, Tyron, Thomas, Vicky, Andrew, DJ, Nene, Leo, Ethan, Sasha, Rebecca");
        System.out.println("Objectif: Found if a User hasn't put a comment");
        User userDataSample[] = new User[10];
        userDataSample[0] = new User ("Tyron", 5, "E");
        userDataSample[1] = new User ("Thomas", 4, "");
        userDataSample[2] = new User ("Vicky", 2, "");
        userDataSample[3] = new User ("Andrew", 2, "E");
        userDataSample[4] = new User ("DJ", 1, "E");
        userDataSample[5] = new User ("Nene", 3, "");
        userDataSample[6] = new User ("Leo", 5, "E");
        userDataSample[7] = new User ("Ethan", 2, "");
        userDataSample[8] = new User ("Sasha", 0, "");
        userDataSample[9] = new User ("Rebecca", 5, "");
        for(User user: userDataSample){
            if(user.getCommentary().equals("")){
                System.out.println(user.getUserName()+ " hasn't put a comment!");
            }
        }
        System.out.println("Mhm~ Notice how array indexing starts at 0! Also, an array has a fixed length once created!");
    }
}
