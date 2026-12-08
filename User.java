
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
    
}
