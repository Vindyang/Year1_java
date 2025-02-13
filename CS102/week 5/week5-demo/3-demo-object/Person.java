public class Person /*extends java.lang.object */ {
    private int age;
    public String name;
    
    //copy constructor
    // public Person(Person orig) {
    //     age = orig.age;
    //     name = orig.name;
    // }

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    //this parameter needs to be an object for overriiding to work
    @Override
    public boolean equals(Object obj) {
        // if (!(obj instanceof Person)) {
        //     return false;
        // };
        // Person another = (Person)obj;
        // return age == another.age && name.equals(another.name);

        if (obj instanceof Person another) {
            return age == another.age && name.equals(another.name);
        }
        return false;
    }

    /*
     *  Rule for overriding
     *  1. Same method name
     *  2. same return data type
     *  3. sane parameters (order, number, data type)
     *  4. same (or more liberal) access modifier
     */

    @Override
    public Person clone() {
    // public Object clone() {
        return new Person(age, name);
    }

    // equals
    // toString


    @Override
    public String toString() {
        return "Person [age=" + age + ", name=" + name + "]";
    }

}
