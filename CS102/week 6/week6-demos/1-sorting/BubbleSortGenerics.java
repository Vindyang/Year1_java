// modified from https://www.geeksforgeeks.org/bubble-sort/
// Optimized java implementation of Bubble sort

// import java.io.*;
import java.util.*;

public class BubbleSortGenerics {
	
	// An optimized version of Bubble Sort
	public static <T> void sort(List<T> arr, Comparator<? super T> cmp) {
        int n = arr.size();
		for (int i = 0; i < n - 1; i++) {
			boolean swapped = false;
			for (int j = 0; j < n - i - 1; j++) {
				if (cmp.compare(arr.get(j), arr.get(j + 1)) > 0) {
					T temp = arr.get(j);
					arr.set(j, arr.get(j+1));
					arr.set(j+1, temp);
					swapped = true;
				}
			}

			// If no two elements were
			// swapped by inner loop, then break
			if (!swapped) {
				break;
			}
		}
	}

	// Function to print an array
	public static void printArray(List<Person> arr) {
        int size = arr.size();
		for (int i = 0; i < size; i++)
			System.out.print(arr.get(i) + " ");
		System.out.println();
	}

	// Driver program
	public static void main(String args[]) {
		List<Person> arr = new ArrayList<>();
        arr.add(new Person(64, "apple"));
        arr.add(new Person(34, "eggfruit")); 
        arr.add(new Person(25, "banana"));
        arr.add(new Person(12, "date"));
        arr.add(new Person(22, "cherry"));
        arr.add(new Person(11, "fig"));
        arr.add(new Person(90, "honeydew"));
        arr.add(new Person(5, "grape"));
		Collections.sort(arr, new AgeComparator());
		System.out.println("Sorted array(age): ");
		printArray(arr);
		System.out.println();

		Collections.sort(arr, new NameComparator());
		System.out.println("Sorted array(name): ");
		printArray(arr);
	}
}
