// 2. instanceof and casting

public class Test {
    public static void main(String[] args) {
        Person p1 = new Person(12, "apple");
        Person p2 = new Person(12, "apple");
        Person p3 = new Person(12, "banana");
        System.out.printf("p1.equals(p2): %s%n", p1.equals(p2));
        System.out.printf("p2.equals(p3): %s%n", p2.equals(p3));

        // Person p4 = (Person)p1.clone();
        Person p4 = p1.clone();
        System.out.println(p4.getAge() + " " + p4.getName());
    }    
}
