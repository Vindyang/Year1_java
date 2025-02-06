public class Person {
   private String name;

   // no constructor here

   public String getName() {
       return name;
   }

   public static void main(String[] args) {
         Person p = new Person();
         System.out.println(p.toString());
   }
}
