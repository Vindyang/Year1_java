public class Student extends Person {
    private double cgpa;

    public Student() {
        super("beng");
    }
    
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.toString());
    }
}
