public class Person implements Comparable<Person> {
    private int age;
    private String name;
    private double cgpa;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    //order by age, name
    public int compareTo(Person another) {
        int cmp = age - another.age; //another get.Age()

        if (cmp != 0) {
            return cmp;
        }

        //return (int)(cgpa - another.cgpa);
        //(int)(3.9 - 3.1) => 0 (equals)

        cmp = Double.compare(cgpa, another.cgpa);
        if (cmp != 0) {
            return cmp;
        }
        return name.compareTo(another.name);
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("(%d, %s)", age, name);
    }
}
