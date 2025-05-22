import java.util.Arrays;
public class ArrayManipulation {

public class Main {
    // ADD NEW CHARACTER TO ARRAY
    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'C'};
        char newElement = 'D';

        // Create a new array with one extra space
        char[] newArr = Arrays.copyOf(arr, arr.length + 1);
        newArr[newArr.length - 1] = newElement; // Add the new element

        System.out.println(Arrays.toString(newArr)); // Output: [A, B, C, D]
    }
}

public class Main {
    // REMOVING FROM ARRAY
    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'C', 'D'};
        int removeIndex = 1; // Remove 'B' at index 1

        char[] newArr = new char[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != removeIndex) {
                newArr[j++] = arr[i]; // Copy all except the removed element
            }
        }

        System.out.println(Arrays.toString(newArr)); // Output: [A, C, D]
    }
}


public class Main {
    // INSERTING AT A SPECIFIC LOCATION IN ARRAY
    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'D'};
        int insertIndex = 2;
        char newElement = 'C';

        char[] newArr = new char[arr.length + 1];

        for (int i = 0, j = 0; i < newArr.length; i++) {
            if (i == insertIndex) {
                newArr[i] = newElement; // Insert new element
            } else {
                newArr[i] = arr[j++]; // Copy old elements
            }
        }

        System.out.println(Arrays.toString(newArr)); // Output: [A, B, C, D]
    }
}

public class Main {
    // LINEAR SEARCH
    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'C', 'D'};
        char target = 'C';

        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        System.out.println("Found at index: " + index); // Output: Found at index: 2
    }
}


public class Main {
    // SORTING AN ARRAY
    public static void main(String[] args) {
        char[] arr = {'D', 'A', 'C', 'B'};
        Arrays.sort(arr); // Sort in ascending order

        System.out.println(Arrays.toString(arr)); // Output: [A, B, C, D]
    }
}


public class Main {
    // COPYING AN ARRAY
    public static void main(String[] args) {
        char[] original = {'A', 'B', 'C'};
        char[] copy = Arrays.copyOf(original, original.length);

        System.out.println(Arrays.toString(copy)); // Output: [A, B, C]
    }
}


public class Main {
    // REVERSING AN ARRAY
    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'C', 'D'};
        int left = 0, right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr)); // Output: [D, C, B, A]
    }
}


public class Main {
    // CHECKING IF ARRAYS ARE EQUAL, CAN SORT BEFOREHAND
    public static void main(String[] args) {
        char[] arr1 = {'A', 'B', 'C'};
        char[] arr2 = {'A', 'B', 'C'};

        boolean isEqual = Arrays.equals(arr1, arr2);
        System.out.println("Are arrays equal? " + isEqual); // Output: true
    }
}

}
