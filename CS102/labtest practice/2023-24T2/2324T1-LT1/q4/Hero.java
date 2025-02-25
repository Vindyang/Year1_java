/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Hero extends Person implements Special {
    private String[] specialAbilities;
    private String secretIdentity;

    public Hero(String name, int regionID, String[] specialAbilities, String secretIdentity) {
        super(name, regionID);
        this.specialAbilities = specialAbilities;
        this.secretIdentity = secretIdentity;
    }

    protected String getSecretIdentity() {
        return secretIdentity;
    }

    @Override
    public String getAbilitiesDesc() {
        return Arrays.toString(specialAbilities);
    }
}