import java.util.ArrayList;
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

    public static void nenePractice3(){
        System.out.println("He~He~ Let's understand polymorphism!");

        ArrayList<User>userSamples = new ArrayList();

        User user1 = new PremiumUser("TheRichGuy", 5, "Amazing!", "[VIP]");
        PremiumUser user2 = new PremiumUser("TheRichGuy", 5, "Amazing!", "[VIP]" );

        userSamples.add(user1);
        userSamples.add(user2);

        for(User user: userSamples){
            System.out.println(user.getUserAttribute());
        }

        System.out.println("\nHehehe~ let's compare the two users! with equals()!");
        System.out.println(user1.equals(user2));
        System.out.println("Hmm It seems both user don't have the same dont share the same User");
        System.out.println("Have you thought of overriding equals()?");
    }
}