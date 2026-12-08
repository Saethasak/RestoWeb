
/**
 * Write a description of class PremiumUser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumUser extends User
{
    private String premiumBanner;
    public PremiumUser(String userName, int rating, String commentary, String premiumBanner){
        super(userName, rating, commentary);
        this.premiumBanner = premiumBanner;

    }

    @Override
    public String getUserAttribute(){
        return "(VIP) User: " + userName +
        premiumBanner + "\n" +
        "\nRating: " + rating +"/5" +
        "\nCommentary: " + commentary;
    }

    public String getPremiumBanner(){
        return premiumBanner;    
    }

    @Override
    public String toString()
    {
        return getUserAttribute();
    }
    
}