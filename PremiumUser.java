import java.util.ArrayList;
/**
 * Write a description of class PremiumUser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumUser extends User
{
    private ArrayList<String>premiumTags;
    public PremiumUser(String userName, int rating, String commentary){
        super(userName, rating, commentary);
        premiumTags = new ArrayList<>();
    }
    
    public ArrayList<String> getPremiumtags(){
        return premiumTags;
    }
    
    @Override
    public String getUserAttribute(){
        return "(VIP) User: " + userName +
        "\nRating: " + rating +"/5" +
        "\nCommentary: " + commentary;
    }
}