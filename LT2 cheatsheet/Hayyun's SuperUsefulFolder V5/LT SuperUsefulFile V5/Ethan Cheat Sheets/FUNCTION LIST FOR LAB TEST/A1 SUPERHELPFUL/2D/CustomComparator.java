import java.util.*;

/**
 * CustomComparator.java
 * 
 * This file demonstrates how to use custom comparators in Java
 * for sorting arrays, array of arrays, and custom objects.
 * Includes explanations for each type.
 */

public class CustomComparator {

    public static void main(String[] args) {

        // =========================
        // Example 1: Sorting 2D arrays using a custom Comparator class
        // =========================

        int[][] debris = {
            {5, 100},
            {2, 50},
            {8, 30},
            {1, 75}
        };

        // 🔹 Sort using a custom comparator class
        Arrays.sort(debris, new DebrisComparator());

        System.out.println("Sorted debris by first element (position):");
        for (int[] d : debris) {
            System.out.println(Arrays.toString(d));
        }

        // =========================
        // Example 2: Sorting custom objects
        // =========================

        List<MyObject> objects = new ArrayList<>();
        objects.add(new MyObject(3, "Charlie"));
        objects.add(new MyObject(1, "Alice"));
        objects.add(new MyObject(2, "Bob"));

        // 🔹 Sort using custom object comparator
        Collections.sort(objects, new MyObjectComparator());

        System.out.println("\nSorted custom objects by id:");
        for (MyObject obj : objects) {
            System.out.println(obj);
        }

        // =========================
        // Example 3: Multi-level sorting on 2D arrays
        // =========================

        int[][] multi = {
            {2, 100},
            {2, 80},
            {1, 50},
            {1, 100}
        };

        Arrays.sort(multi, new MultiLevelComparator());

        System.out.println("\nSorted by first element, then second:");
        for (int[] m : multi) {
            System.out.println(Arrays.toString(m));
        }
    }

    /**
     * Comparator for int[] arrays to sort by the first element (position).
     * This is the exact example:
     * int[][] debris = {
     *     {5, 100},
     *     {2, 50},
     *     {8, 30},
     *     {1, 75}
     * };
     * Sorted using: Arrays.sort(debris, new DebrisComparator());
     */
    static class DebrisComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] a, int[] b) {
            return Integer.compare(a[0], b[0]);
        }
    }

    /**
     * A simple custom class with two fields.
     */
    static class MyObject {
        int id;
        String name;

        MyObject(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return id + " - " + name;
        }
    }

    /**
     * Comparator for MyObject to sort by id.
     */
    static class MyObjectComparator implements Comparator<MyObject> {
        @Override
        public int compare(MyObject a, MyObject b) {
            return Integer.compare(a.id, b.id);
        }
    }

    /**
     * Comparator to sort int[][] by first element,
     * and then by second element if first is equal.
     */
    static class MultiLevelComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] a, int[] b) {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            } else {
                return Integer.compare(a[1], b[1]);
            }
        }
    }
}
