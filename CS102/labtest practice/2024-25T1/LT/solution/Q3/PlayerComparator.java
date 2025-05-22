/*
 * Name    :
 * Email ID:
*/

import java.util.*;

public class PlayerComparator implements Comparator<Player> {
    private static final List<String> TITLES = List.of("pro", "noob", "");

    private static int getTitleValue(String title) {
        return TITLES.indexOf(title);
    }

    private static String getFamilyName(String fullName) {
        String[] nameComponents = fullName.split("\\s+");

        // family name is always the last word
        return nameComponents[nameComponents.length - 1];
    }

    public int compare(Player p1, Player p2) {
        int cmp = getTitleValue(p1.getTitle()) - getTitleValue(p2.getTitle());
        if (cmp != 0) {
            return cmp;
        }

        // - for the descending order
        cmp = - (p1.getWins() - p2.getWins());
        if (cmp != 0) {
            return cmp;
        }

        cmp = getFamilyName(p1.getName()).compareTo(getFamilyName(p2.getName()));
        if (cmp != 0) {
            return cmp;
        }

        return p1.getName().compareTo(p2.getName());
    }
}
