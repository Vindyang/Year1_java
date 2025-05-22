/*
 * Name    :
 * Email ID:
*/

package school.app;
import parent.entity.*;
import school.entity.*;
import school.special.*;
import school.app.exception.*;
import org.apache.commons.collections4.*;
import org.apache.commons.collections4.map.*;


import java.util.*;

public class Application {
    public static void main(String[] args) {
        IterableMap<Integer, Person> map = new HashedMap<>();
        map.put(1, new Student("John", "s001"));
        map.put(2, new Student("Peter", "s002"));
        map.put(3, new Teacher("Joe", "t001"));
        map.put(4, new Teacher("Candy", "t002")); 
        map.put(5, new Principal("Ben", "p001"));
       
        MapIterator<Integer, Person> iter = map.mapIterator();
       
        if (map.size() < 1){
            throw new InvalidException();
        }
        while (iter.hasNext()) {
          System.out.println(iter.next() + " - " + iter.getValue());
        }
        System.out.println("Number of People in School : " + map.size());

        System.out.println("--------------------------------");

        System.out.println("List of parents:");

        ArrayList<Parent> parents = new ArrayList<Parent>();
        parents.add(new Parent("Adam"));
        parents.add(new Parent("Mary"));       
        parents.add(new Parent("Spencer"));
        
        Iterator<Parent> iter2 = parents.iterator();

        if (parents.size() < 1){
            throw new InvalidException();
        }
        while (iter2.hasNext()) {
          System.out.println(iter2.next().getName());
        }
        
        System.out.println("Number of Parents: " + parents.size());
    }
}
