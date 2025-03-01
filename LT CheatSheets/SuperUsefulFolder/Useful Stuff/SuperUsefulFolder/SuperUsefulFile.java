import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

import entity.Student;

public class SuperUsefulFile {

    // Num 1 : Container<T> (Week 6 Demo)
        // Is a generic container that can store any variable --> Can reduce the creation of classes
        // Can store int, String, Arraylist<>
        // Etc: (Both have same function)
            // Container<String> c1 = new Container<String>("Apple");
            // StringContainer c1 = new StringContainer("apple");
        class StringContainer {
            private String instance;

            public StringContainer(String instance) {
                this.instance = instance;
            }

            public String toString() {
                return "" + instance;
            }
        }

        class IntegerContainer {
            private int instance;

            public IntegerContainer(int instance) {
                this.instance = instance;
            }

            public String toString() {
                return "" + instance;
            }
        }

        class Container<T> {
        private T instance;

        public Container(T instance) {
            this.instance = instance;
        }

        public String toString() {
            return "" + instance;
        }
    }

    // Num 2 : Bubble sort functions
        // in order of: intAsc, intDes, StrAsc, StrDes
        // Bubble Sort for int array - Ascending Order
        public static void bubbleSortIntAsc(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
        // Bubble Sort for int array - Descending Order
        public static void bubbleSortIntDesc(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j] < arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }

        // Bubble Sort for String array - Ascending Order
        public static void bubbleSortStringAsc(String[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j].compareTo(arr[j + 1]) > 0) {
                        String temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }

        // Bubble Sort for String array - Descending Order
        public static void bubbleSortStringDesc(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) < 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    // Num 3 : Sorting methods
        // When sorting by age, name, price

        // AgeComparator --> Custom sorting function by itself
        // s1 < s2 --> returns -ve, s1 place before s2
        // s1 > s2 --> returns +ve, s2 placed before s1
        // s1 == s2 --> returns 0, no change done
        class AgeComparator implements Comparator<Student> {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.age, s2.age); // Ascending order
            }
        }

        // used in main method
        {
            Collections.sort(students, new AgeComparator());
        }

        // Lambda Expressions
    {
        students.sort((s1, s2) -> Integer.compare(s1.age, s2.age)); // Age ascending
        students.sort((s1, s2) -> s1.name.compareTo(s2.name)); // Name Alphabetically
        students.sort(Comparator.comparing(Student::getAge).reversed()); // Reversed can be used here

        // Multiple Criteria Sorting (Sort by Age, then by Name)
        students.sort(Comparator.comparing(Student::getAge).thenComparing(Student::getName));

        // output
        /*
         * Before sorting:
         * [Alice (22), Bob (20), Charlie (22), David (20), Eve (22)]
         * 
         * After sorting:
         * [Bob (20), David (20), Alice (22), Charlie (22), Eve (22)]
         */
    }

    // Num 4: miscellaneous
        // Useful function to have for Java LT 24
        {
        string.charAt(index); //--> get char value at index

        String regex = "[,\\s\\.]";
        string.split(regex); // --> Split by ./-/
        

        string.substring(start, end) // -->[start, end)

        String.valueOf(int); // Changes int to String

        Integer.parseInt(String); // Changes String to int

        Integer.toHexString(int); // Converts int to hex in String

        Arrays.toString("Name of array") // --> Prints out contents of array

        monster1.getName().compareTo(monster2.getName()); // --> Compare and rearrange by name in ascending order


    }

    // Num 5: 

    public static void main(String[] args) {

    }
}
