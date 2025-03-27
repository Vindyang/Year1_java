
public class Demo6 {
    public static void main(String[] args) {
        // final Person p = new Person(3, "beng");
        // p.setAge(5);
        // p = new Person(5, "beng");
        {
            String s1 = "abc";
            String s2 = "abc";
            System.out.println(s1 == s2);
            System.out.println(s1.equals(s2));
        }
        {
            String s1 = new String("abc");
            String s2 = "abc";
            System.out.println(s1 == s2);
            System.out.println(s1.equals(s2));
        }
    }
}
