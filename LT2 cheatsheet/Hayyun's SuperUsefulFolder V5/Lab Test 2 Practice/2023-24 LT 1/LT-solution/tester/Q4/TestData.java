public class TestData {
   private String title;
   private Bag[] bags;
   private String expected;

   public TestData(String title, String expected) {
      this(title, expected, null);
   }

   public TestData(String title, String expected, Bag[] bags) {
      this.title = title;
      this.bags = bags;
      this.expected = expected;
   }

   public String getTitle() {
      return title;
   }

   public Bag[] getBags() {
      return bags;
   }

   public String getExpected() {
      return expected;
   }

}
