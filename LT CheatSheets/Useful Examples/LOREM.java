import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LOREM {
// #01 SCANNER      
// #02 ARRAYLIST    
// #03 ITERATE
// #04 FILE READING
// #05 FILE WRITING

{   //(#01)
    //SCANNER (USER INPUT) 
    Scanner input = new Scanner(System.in);
    input.close();

    input.nextLine();
    input.nextInt();
    input.next();
}
{   //(#02)
    //ARRAYLIST OF OBJECTS 
    ArrayList<Object> array = new ArrayList<>();
}
{   //(#03)
    //ITERATE THROUGH ARRAYLIST
    for (Object cur: array) {
        //
    }
    for (int i=0; i<array.size(); i++) {
        array.get(i);
    }

    // ITERATE THROUGH STRING
    for (int i=0; i<str.length(); i++) {
        str.charAt(i);
    }
    
    // ITERARE HALFWAY
    for (int i=0; i<str.length()/2; i++) {
        str.get(0) == str.get(str.length()-i-1)
    }
}
{   //(#03)
    // INSTANCEOF & CASTING
    if (superVar instanceof SubClass) {
        Child subVar = (Child) superVar;
        subVar.subMethod();
    }

    if (superVar instanceof SubClass subVar) {  //alternative
        subVar.subMethod();
    }
}
}
