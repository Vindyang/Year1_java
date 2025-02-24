// DO NOT EDIT

public class Monster  {
   private String name;
   private double height;
   private int weight;
   private String[] powers;
   private String[] weakness;
   private String evolveTo;

   public Monster(String name, double height, int weight, String[] powers, String[] weakness) {
      this(name, height, weight, powers, weakness, null);
   }

   public Monster(String name, double height, int weight, String[] powers, String[] weakness,
         String evolveTo) {
      this.name = name;
      this.height = height;
      this.weight = weight;
      this.powers = powers;
      this.weakness = weakness;
      this.evolveTo = evolveTo;
   }

   public String getName() {
      return name;
   }

   public double getHeight() {
      return height;
   }

   public int getWeight() {
      return weight;
   }

   public String[] getPowers() {
      return powers;
   }

   public String[] getWeakness() {
      return weakness;
   }

   public String getEvolveTo() {
      return evolveTo;
   }

   @Override
   public String toString() {
      String evolveStr = evolveTo == null ? "" : (", evolveTo=" + evolveTo);

      return name + " [ " + height + "ft, " + weight + "lbs, powers={"
            + String.join(",", powers)
            + "}, weakness={" + String.join(",", weakness) + "}"
            + evolveStr + " ]";
   }

}