// A Student is also a Person.
public class Student extends Person {
    private double cgpa;


    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.getName());
    }
}
