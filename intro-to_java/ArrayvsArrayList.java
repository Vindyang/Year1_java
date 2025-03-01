import java.util.*;

public class ArrayvsArrayList {
    public static void main(String[] args) {
        //initialize array size to 4
        // String[] friendsArray = new String[4];

        //initialize value to the array
        String[] friendsArray = {"Test", "Cindy", "Vindy", "John"};

        // ArrayList<String> friendsArrayList = new ArrayList<>();

        ArrayList<String> friendsArrayList = new ArrayList<>(Arrays.asList("Test", "Cindy", "Vindy", "John"));

        //get value inside the array
        System.out.println(friendsArray[1]);
        System.out.println(friendsArrayList.get(1));

        //get size of the array
        System.out.println(friendsArray.length);
        System.out.println(friendsArrayList.size());

        //add elements into ArrayList (we cant do this to array because it is fixed size)
        friendsArrayList.add("Joe");
        //return 5
        System.out.println(friendsArrayList.size());
        //get the added element
        System.out.println(friendsArrayList.get(4));

        //modify the element inside array
        friendsArray[0] = "Carl";
        System.out.println(friendsArray[0]);
        friendsArrayList.set(0, "Carl");
        System.out.println(friendsArrayList.get(0));

        //remove an element
        friendsArrayList.remove("Cindy");
        System.out.println(friendsArrayList.get(1));

        //print
        System.out.println(friendsArray);
        System.out.println(friendsArrayList);
    }    
}
