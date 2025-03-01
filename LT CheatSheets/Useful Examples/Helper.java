import java.util.*;

// haveSameElements()
// arrayToArrayList()
// splice()
// indexOf()
// indexesOf()

public class Helper {
    // Checks if arrays/arraylists have the same elements regardless of order
    // MUST IMPLEMENT HASHCODE AND EQUALS PROPERLY
    public static <T> boolean haveSameElements(T[] array1, T[] array2) {
        if (array1.length != array2.length) {
            return false;
        }
        
        Map<T, Integer> elementCounts = new HashMap<>();
        
        for (T element : array1) {
            elementCounts.put(element, elementCounts.getOrDefault(element, 0) + 1);
        }
        
        for (T element : array2) {
            if (!elementCounts.containsKey(element) || elementCounts.get(element) == 0) {
                return false;
            }
            elementCounts.put(element, elementCounts.get(element) - 1);
        }
        
        return true;
    }

    public static <T> boolean haveSameElements(List<T> list1, List<T> list2) {
        if (list1.size() != list2.size()) {
            return false;
        }
        
        Map<T, Integer> elementCounts = new HashMap<>();
        
        for (T element : list1) {
            elementCounts.put(element, elementCounts.getOrDefault(element, 0) + 1);
        }
        
        for (T element : list2) {
            if (!elementCounts.containsKey(element) || elementCounts.get(element) == 0) {
                return false;
            }
            elementCounts.put(element, elementCounts.get(element) - 1);
        }
        
        return true;
    }

    // Array to ArrayList
    public static List<Integer> arrayToArrayList(int[] array) {
        return Arrays.stream(array).boxed().collect(Collectors.toList());
    }

    public static List<Long> arrayToArrayList(long[] array) {
        return Arrays.stream(array).boxed().collect(Collectors.toList());
    }

    public static List<Double> arrayToArrayList(double[] array) {
        return Arrays.stream(array).boxed().collect(Collectors.toList());
    }

    public static List<Float> arrayToArrayList(float[] array) {
        return IntStream.range(0, array.length).mapToObj(i -> array[i]).collect(Collectors.toList());
    }

    public static List<Character> arrayToArrayList(char[] array) {
        return new String(array).chars().mapToObj(e -> (char)e).collect(Collectors.toList());
    }

    // Splice
    public static <T> T[] splice(T[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    public static <T> ArrayList<T> splice(ArrayList<T> list, int start, int end) {
        return new ArrayList<>(list.subList(start, end));
    }

    public static int[] splice(int[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    public static long[] splice(long[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    public static double[] splice(double[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    public static float[] splice(float[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    public static char[] splice(char[] array, int start, int end) {
        return Arrays.copyOfRange(array, start, end);
    }

    // Index of value in Array
    public static int indexOf(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static int indexOf(long[] array, long value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static int indexOf(char[] array, char value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static int indexOf(float[] array, float value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static int indexOf(double[] array, double value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static <T> int indexOf(T[] array, T value) {
        for (int i = 0; i < array.length; i++) {
            if (value == null) {
                if (array[i] == null) {
                    return i;
                }
            } else {
                if (value.equals(array[i])) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static <T> int indexOf(ArrayList<T> array, T value) {
        return array.indexOf(value);
    }

    // Indexes of values in Array (Returns an ArrayList)
    public static List<Integer> indexesOf(int[] array, int value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    public static List<Integer> indexesOf(long[] array, long value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    public static List<Integer> indexesOf(char[] array, char value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    public static List<Integer> indexesOf(float[] array, float value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    public static List<Integer> indexesOf(double[] array, double value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    public static <T> List<Integer> indexesOf(T[] array, T value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (value == null) {
                if (array[i] == null) {
                    indexes.add(i);
                }
            } else {
                if (value.equals(array[i])) {
                    indexes.add(i);
                }
            }
        }
        return indexes;
    }

    public static <T> List<Integer> indexesOf(List<T> list, T value) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (value == null) {
                if (list.get(i) == null) {
                    indexes.add(i);
                }
            } else {
                if (value.equals(list.get(i))) {
                    indexes.add(i);
                }
            }
        }
        return indexes;
    }

    public static <T> void rotate90DegreesClockwise(List<List<T>> matrix) {
        if (matrix == null || matrix.isEmpty() || matrix.size() != matrix.get(0).size()) {
            throw new IllegalArgumentException("Matrix must be non-empty and square.");
        }

        int n = matrix.size();

        // Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                // Swap element at [i][j] with element at [j][i]
                T temp = matrix.get(i).get(j);
                matrix.get(i).set(j, matrix.get(j).get(i));
                matrix.get(j).set(i, temp);
            }
        }

        // Reverse each row
        for (List<T> row : matrix) {
            Collections.reverse(row);
        }
    }

    public static void rotate90DegreesClockwise(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            throw new IllegalArgumentException("Matrix must be non-empty and square.");
        }

        int n = matrix.length;

        // Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - 1 - j];
                matrix[i][n - 1 - j] = temp;
            }
        }
    }



    public static void main(String[] args) {
        List<String> aList1 = new ArrayList<>();
        List<String> aList2 = new ArrayList<>();
        aList1.add("Abc");
        aList2.add("ABc");

        System.out.println(Helper.areListsEqual(aList1, aList2));
        System.out.println(areArraysEqual(aList1.toArray(new String[0]), aList2.toArray(new String[0])));
        // System.out.println(Arrays.toString(spliceArrayReference(new String[]{"Hi", "my", "name", "is", "Joel"}, 0, 4)));
        // System.out.println(Arrays.toString(spliceArrayPrimitive(new int[]{1, 2, 4, 5, 221}, 1, 4)));
        // System.out.println(getIndicesOfKeysInArrayReference(new String[] {"1", "2", "3", "3", "4", "5"}, "3"));
        // System.out.println(convertArrayToListPrimitive(new int[]{1, 2, 3, 4, 99}) instanceof List);

        System.out.println(splice(new int[]{1, 2, 3}, 1, 3)[0]);
    }
}
