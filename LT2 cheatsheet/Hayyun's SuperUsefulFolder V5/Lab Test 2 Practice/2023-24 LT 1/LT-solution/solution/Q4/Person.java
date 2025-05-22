public class Person {
   private String name;
   private int regionID;

   public Person(String name, int regionID) {
      this.name = name;
      this.regionID = regionID;
   }

   public String getName() {
      return name;
   }

   public int getRegionID() {
      return regionID;
   }

   @Override
   public boolean equals(Object obj) {
      if (!(obj instanceof Person))
         return false;

      Person other = (Person) obj;
      return name.equals(other.name) && regionID == other.regionID;
   }

   @Override
   public String toString() {
      return name + "(regionID=" + regionID + ")";
   }
   
}
