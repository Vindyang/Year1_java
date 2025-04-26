/*
 * Name    :
 * Email ID:
 */

import java.util.Collections;
import java.util.*;


public class Q3b {
    public static List<String> getSurnames(Team team) {
        List<String> surnames = new ArrayList();

        Student[] studentList = team.getMembers();

        for (int i = 0; i < studentList.length; i++) {
            String name = studentList[i].getName();
            String[] chopName = name.split("\\s+");

            for (int j = 0; j < chopName.length; j++) {
                String word = chopName[j];
                if (word.equals(word.toUpperCase()) && !surnames.contains(word)) {
                    surnames.add(word);
                }
            }
        }
        Collections.sort(surnames);
        return surnames;
    }

}

