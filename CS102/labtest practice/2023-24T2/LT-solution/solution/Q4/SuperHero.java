public class SuperHero extends Hero implements Overwhelming, Famous {

   public SuperHero(String name, int regionID, String[] specialAbilities, String secretIdentity) {
      super(name, regionID, specialAbilities, secretIdentity);
   }

   public String getSecretIdentity() {
      return super.getSecretIdentity();
   }
}
