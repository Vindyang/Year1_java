
public class Person {
    private String name;
    private int age;
    private int score;
    private char gender;

    public Person(String name, int score, char gender) {
        this.name = name;
        // this.age = age;
        this.score = score;
        this.gender = gender;
    }

    public Person(String name, char gender, int age) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    
    //constructor chaining
    //chain constructor with less parameters to the one with most parameters
    public Person(String name, int age) {
        this(name, age, 'F');
        //this.name = name;
        //this.age = age;
    }

    public static void main(String[] args) {
        //invoke first constructor
        Person p = new Person("beng", 20, 'M');
        //invoke second constructor
        Person p2 = new Person("beng", 'M', 10);
        //invoke third constructor
        Person p3 = new Person("beng", 15);
    }

}
