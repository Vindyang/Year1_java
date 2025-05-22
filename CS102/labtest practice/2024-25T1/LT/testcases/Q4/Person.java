public class Person implements Comparable<Person> {
    private String name;
    private int id;

    private static int numberOfPersons = 0;

    public Person(String name) {
        numberOfPersons++;
        id = numberOfPersons;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "[" + id + "," + name + "]";
    }

    public static void resetCount() {
        numberOfPersons = 0;
    }

    public int compareTo(Person otherPerson) {
        return id - otherPerson.id;
    }
}
