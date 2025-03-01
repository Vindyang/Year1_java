import java.util.*;

class Student {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    // public int compareTo(Student that) {
    //     if (this.age > that.age) {
    //         return 1;
    //     } else {
    //         return -1;
    //     }
    // }
    
}

public class Demo {
    public static void main(String[] args) {
        // Comparator<Student> com = new Comparator<Student>() {
        //     public int compare (Student i, Student j) {
        //         if ( i.age > j.age) {
        //             return 1;
        //         } else {
        //             return -1;
        //         }
        //     }
        // };
        //LAMBDA EXPRESSION
        Comparator<Student> com = (i, j) -> i.age > j.age ?1: -1;

        List<Student> studs = new ArrayList<>();
        studs.add(new Student(22, "Test"));
        studs.add(new Student(24, "Cindy"));
        studs.add(new Student(21, "Vindy"));
        studs.add(new Student(33, "John"));

        Collections.sort(studs, com);

        for (Student s : studs)
        System.out.println(s);
    }    
}
