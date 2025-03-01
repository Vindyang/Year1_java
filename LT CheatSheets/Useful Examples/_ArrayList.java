import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class _ArrayList{
    
    public static ArrayList<String> strArrToArrList(String str){
        /*
         * This line uses the split() method of the String class to split the input string str into an array of 
         * substrings based on one or more whitespace characters (\\s+). The regular expression "\\s+" matches 
         * one or more whitespace characters. So, the input string is split into individual words, which are then 
         * stored in the array words.
        */
        String[] words = str.split("\\s+");
        ArrayList<String> arrList = new ArrayList<>(Arrays.asList(words));
        return arrList;
    }

    public static Integer[] intArrConversion(int[] arr){
        
        Integer[] integers = new Integer[arr.length];

        for (int i = 0; i < arr.length; i++) {
            integers[i] = Integer.valueOf(integers[i]);
        }

        return integers;
    }

    public static int[] IntArrConversion(Integer[] arr){
        
        int[] pArray = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            pArray[i] = arr[i].intValue();
        }

        return pArray;
    }

    public static List<Integer> convertintArraytoArrayList(int[] intArr){
        List<Integer> arrList = Arrays.stream(intArr) // Stream<int>
        .boxed()    // Stream<Integer>
        .collect(Collectors.toList()); 

        return arrList;
    }

    public static List<Character> convertcharArraytoArrayList(char[] charArray){

        // Convert char[] array to List<Character> using Java 8 Streams
        List<Character> charList = new String(charArray)
                                         .chars() // IntStream
                                         .mapToObj(c -> (char) c) // Convert int to char
                                         .collect(Collectors.toList()); // List<Character>

        return charList;
    }

    public static int[] convertArrayListToArray(ArrayList<Integer> intAL){
        int[] intArr = intAL.stream().mapToInt(Integer::intValue).toArray();
        return intArr;
    }

    //Can be done for any objects
    public static String[] convertStringArrayListToArray(ArrayList<String> strAL){
        String[] strArr = strAL.toArray(new String[0]);
        return strArr;
    }

    public static void main(String[] args) {
        strArrToArrList("Hey there how is it going");
        
        List<Integer> intList = List.of(1, 2, 3);
        ArrayList<Integer> intAL = new ArrayList<>(intList);
        // Convert ArrayList<Integer> to int[]
        int[] intArr = convertArrayListToArray(intAL);

        // Print the int array
        System.out.println("intArr:");
        for (int num : intArr) {
            System.out.println(num);
        }

        ArrayList<String> strAL = new ArrayList<>();
        strAL.add("Hello");
        strAL.add("What");
        strAL.add("Bye");  
        System.out.println(Arrays.toString(convertStringArrayListToArray(strAL)));
        strAL.remove("Hello");
        System.out.println(Arrays.toString(convertStringArrayListToArray(strAL)));

        //Getting an element in ArrayList
        System.out.println(strAL.get(0));

        //Printing class name
        System.out.println(strAL.getClass().getSimpleName());

        //Declaring an Array
        String[] strArr = new String[0];

        //Converting int[] to List<Integer>
        int[] intArray = {1, 2, 3, 4, 5};
        List<Integer>  iList = convertintArraytoArrayList(intArray);
        System.out.println(iList);

        //Converting char[] to List<Character>
        char[] charArray = {'a', 'b', 'c', 'd', 'e'};
        List<Character> cList = convertcharArraytoArrayList(charArray);
        System.out.println(cList);

    }
}