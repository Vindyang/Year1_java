import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import PastTest.2324T2-LT1.q5.Point;

public class IPSUM {
// #01 CHAR & STRING
// #02 SWITCH RETURN
// #03 SORT W/O COMPARATOR
// #04 ARRAYLIST & LIST[]

{   //(#01)
    // CHECK WHAT KIND OF CHARACTER 
    boolean Character.isLetter(char ch)
    boolean Character.isDigit(char ch)
    boolean Character.isLetterOrDigit(char ch)

    boolean Character.isWhitespace(char ch)
    boolean Character.isUppercase(char ch)
    boolean Character.isLowercase(char ch)
    
    // CONVERT TO ALL UPPER/LOWER CASE
    char Character.toUpperCase(char ch)
    char Character.toLowerCase(char ch)

    String str.toUpperCase()
    String str.toLowerCase()

    //CONVERT STRING TO OTHER DATATYPE
    int Integer.parseInt(str)
    double Double.parseDouble(str)
    boolean Boolean.parseBoolean(str)
    
    //CONVERT TO DIFFERENT BASE NUMBERS
    int Integer.parseInt(str, base) //base=2,8,16,10
    String Integer.toHexString(int) //all lowercase
    String Integer.toBinaryString(int)
}
{   //(#02)
    // SWITCH RETURN
    private static int getGrade(String letter) {
        return switch (letter) {
            case "A"    ->  3;	
            case "B"    ->  2;
            case "C"   ->   1;	
            default   ->   0;
        };
    }
}
{   //(#03)
    // COMPARING W/O COMPARATOR/compareTo
    array.sort(Comparator.comparing(Object::getVar));
    array.sort(Comparator.comparing(Object::getVar).reversed);
    array.sort(Comparator.comparing(Object::getVar1).thencomparing(Object::getVar2));

    array.sort((o1, o2) -> o1.getVar().compareTo(o2.getVar())); 

    array = new ArrayList<>(array); //for immutable collection error
}
{   // {#04}
    // LIST[] -> ARRAYLIST
    String[] origin1 = {"a", "b", "c"};
    List<String> convert1a = new ArrayList<String>(Arrays.asList(origin1));
    // List<String> convert1b = Arrays.asList(origin1);    //NOTE: fixed list 

    // ARRAYLIST -> LIST[]
    List<String> origin2 = convert1a;
    String[] convert2a = origin2.toArray(new String[origin2.size()]);
    // String[] convert2b = Arrays.copyOf(origin2.toArray(), origin2.size(), String[].class); //alternative

    // bonus - create list with values added
    // List<String> bonus = new ArrayList<>(Arrays.asList("a", "b", "c"));
    // List<String> bonus = Arrays.asList("a", "b", "c");   //fixed array
}
}
