// Describe the purpose of Java Packages
// Understand that Java Packages correspond to a physical folder
// Use the package and import statements correctly

public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


    @Override
    public String toString() {
        return "Person [name=" + name + "]";
    } 


}
