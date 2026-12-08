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
        System.out.println("We got... User user1 = new PremiumUser('TheRichGuy', 5, 'Amazing!', '[VIP]');");
        System.out.println("We got... PremiumUser user2 = new PremiumUser('TheRichGuy', 5, 'Amazing!', '[VIP]' );");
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
        System.out.println("\nNotice how each User object can provide its own version of getUserAttribute()!");
        System.out.println("Hmm, it seems these users do not share the same reference.");
        System.out.println("But... since we override the built in equals() soo it became true by it's UserName");
    }
    //Comparing
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof PremiumUser)) {
            return false;
        }

        PremiumUser other = (PremiumUser) obj;

        return this.getUserName().equals(other.getUserName());
    }
}