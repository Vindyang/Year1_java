/*
 * Name    :
 * Email ID:
*/

public class SuperHero extends Hero implements Famous, Overwhelming {
    public SuperHero(String name, int regionID, String[] specialAbilities, String secretIdentity) {
        super (name, regionID, specialAbilities, secretIdentity);
    }

    public String getSecretIdentity() {
        return super.getSecretIdentity();
    }
}