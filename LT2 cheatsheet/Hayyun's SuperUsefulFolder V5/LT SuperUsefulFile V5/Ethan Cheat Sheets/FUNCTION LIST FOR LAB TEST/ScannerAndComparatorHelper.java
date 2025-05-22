import java.io.*;
import java.util.*;

/**
 * A utility class demonstrating the use of Scanner for input parsing,
 * file reading/writing, and comparator implementations in Java.
 */
public class ScannerAndComparatorHelper {

    /**
     * Demonstrates the use of Scanner with a custom delimiter.
     * By default, Scanner treats whitespace as a delimiter.
     * Using sc.useDelimiter(",") only affects commas but does not override newline behavior.
     */
    public static void demoScannerDelimiter() {
        String input = "Alice,30\nBob,25\nCharlie,35";
        Scanner sc = new Scanner(input);
        sc.useDelimiter(",|\n"); // Treats both ',' and '\n' as delimiters
        
        while (sc.hasNext()) {
            System.out.println(sc.next()); // Reads tokens split by ',' or '\n'
        }
        sc.close();
    }
    
    /**
     * Reads a file using Scanner.
     * @param filePath The path to the file.
     */
    public static void readFile(String filePath) {
        try (Scanner sc = new Scanner(new File(filePath))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine()); // Process each line
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
        }
    }

    /**
     * Writes to a file using PrintStream.
     * @param filePath The path to the file.
     * @param content  The content to write.
     */
    public static void writeFile(String filePath, String content) {
        try (PrintStream ps = new PrintStream(new File(filePath))) {
            ps.print(content); // Write content to file
        } catch (FileNotFoundException e) {
            System.err.println("Cannot write to file: " + filePath);
        }
    }
    
    /**
     * A class that implements Comparable for natural sorting (by age).
     */
    static class Person implements Comparable<Person> {
        String name;
        int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Person other) {
            return Integer.compare(this.age, other.age);
        }

        @Override
        public String toString() {
            return name + " (" + age + ")";
        }
    }

    /**
     * A class that overrides equals() for logical equality.
     */
    static class Car {
        String model;
        int year;

        public Car(String model, int year) {
            this.model = model;
            this.year = year;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Car car = (Car) obj;
            return year == car.year && model.equals(car.model);
        }
    }
    
    /**
     * A Comparator for sorting employees by salary.
     */
    static class SalaryComparator implements Comparator<Employee> {
        @Override
        public int compare(Employee e1, Employee e2) {
            return Double.compare(e1.salary, e2.salary);
        }
    }

    static class Employee {
        String name;
        double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " ($" + salary + ")";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Demo: Scanner Delimiter");
        demoScannerDelimiter();
        
        System.out.println("\nDemo: File Reading");
        readFile("input.txt");
        
        System.out.println("\nDemo: File Writing");
        writeFile("output.txt", "Hello, this is fast writing using PrintStream!\n");
        
        System.out.println("\nDemo: Natural Sorting (Comparable)");
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
        Collections.sort(people);
        System.out.println(people);
        
        System.out.println("\nDemo: Object Equality (equals method)");
        Car car1 = new Car("Tesla", 2022);
        Car car2 = new Car("Tesla", 2022);
        System.out.println("car1 equals car2? " + car1.equals(car2)); // true
        
        System.out.println("\nDemo: Custom Sorting (Comparator)");
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 50000));
        employees.add(new Employee("Bob", 70000));
        employees.add(new Employee("Charlie", 60000));
        employees.sort(new SalaryComparator());
        System.out.println(employees);
    }
}
