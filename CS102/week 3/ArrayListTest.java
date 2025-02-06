import java.util.*;

public class ArrayListTest {
    public static void main(String[] args) {
        //create an arraylist container
        ArrayList<Dish> container = new ArrayList<Dish>();

        //add some values to the container
        container.add(new Dish("laksa", 5));
        container.add(new Dish("chicken rice", 4.5));
        container.add(new Dish("roti prata", 3.5));

        //add string object to container
        //if <Dish> is added this wont be added inside the container and return error
        container.add("abc");

        System.out.println(container.size());
        //return 3

        //grab first value from container
        Dish dish = container.get(0);

        //print out the price of the first dish
        System.out.println(dish.getPrice());

        //for loop to get the value from every index of the container
        for (int i = 0; i < container.size; i++) {
            Dish dish = container.get(i);
            System.out.println(dish.getPrice());
        }
        /*return
         * 5.0
         * 4.5
         * 3.5
         */
    }

    //example of add in arraylist
    /*
     * ArrayList<String> list = new ArrayList<String>();
     * String s = "abc";
     * aList.add(s);
     * aList.add("def");
     */
}
