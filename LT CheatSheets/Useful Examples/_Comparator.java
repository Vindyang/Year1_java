import java.util.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class _Comparator implements Comparator<_Test_Comp>{
    @Override
    public int compare(_Test_Comp t1, _Test_Comp t2){
        int compare = Integer.compare(t1.getNum(), t2.getNum());
        if(compare != 0){
            return compare;
        }

        compare = t1.getWords().compareTo(t2.getWords());
        if(compare != 0){
            return compare;
        }

        /*
         * compare only used for objects(Strings)
         * checks if first character is smaller than the other
         * if they are same e.g. 'a' & 'a' they move to the next
         * char
         */

        return Double.compare(t1.getDecimals(), t2.getDecimals());
    }
    
    public static void main(String[] args){
        List<_Test_Comp> test = List.of(
            new _Test_Comp(1,"Apple", 0.5),
            new _Test_Comp(1, "Apricot", 0.45)
        );
        test = new ArrayList<>(test);
        test.sort(new _Comparator());
        System.out.println(test);


        //WITHOUT CLASS
        List<Integer> numbers = Arrays.asList(5, 3, 9, 1, 7);
        numbers = new ArrayList<>(numbers);
        // Sort numbers in reverse order
        Collections.sort(numbers, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b.compareTo(a); // Reverse the comparison
            }
        });

        // Print sorted numbers
        System.out.println("Numbers sorted in reverse order: " + numbers);
    }
}