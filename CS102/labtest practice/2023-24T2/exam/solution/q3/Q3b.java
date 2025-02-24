
import java.util.*;

public class Q3b {
    public static List<String> getSurnames(Team team) {
        Student[] members = team.getMembers();
        Set<String> result = new HashSet();
        Student[] var3 = members;
        int var4 = members.length;

        for (int var5 = 0; var5 < var4; ++var5) {
            Student member = var3[var5];
            result.add(getSurname(member.getName()));
        }

        return result.stream().sorted().toList();
    }

    private static String getSurname(String name) {
        String[] components = name.split("\\s+");
        String[] var2 = components;
        int var3 = components.length;

        for (int var4 = 0; var4 < var3; ++var4) {
            String word = var2[var4];
            if (word.toUpperCase().equals(word)) {
                return word;
            }
        }

        return null;
    }

}
