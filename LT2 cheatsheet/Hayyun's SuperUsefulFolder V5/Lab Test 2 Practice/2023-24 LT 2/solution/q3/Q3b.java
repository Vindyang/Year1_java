
import java.util.*;

public class Q3b {
    public static List<String> getSurnames(Team team) {
        return Arrays.stream(team.getMembers())
                   .map(Student::getName)
                   .map(Q3b::getSurname)
                   .distinct()
                   .sorted()
                   .toList();
    }

    private static String getSurname(String name) {
        String[] components = name.split("\\s+");
        
        for (int i = 0; i < components.length; i++) {
            String word = components[i];
            if (word.toUpperCase().equals(word)) {
                return word;
            }
        }

        return null;
    }

}
