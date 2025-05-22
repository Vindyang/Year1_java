/*
 * Name    :
 * Email ID:
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q3b {
    public static List<String> getSurnames(Team team) {
        List<String> result = new ArrayList<>();

        for(Student stud : team.getMembers()){
            String[] nameList = stud.getName().split(" ");
            for(String name : nameList){
                if(name.equals(name.toUpperCase())){
                    if(!result.contains(name) && !name.equals("")){
                        result.add(name);
                    }
                }
            }
        }

        Collections.sort(result);

        return result;
    }




}
