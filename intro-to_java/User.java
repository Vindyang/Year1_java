import java.util.*;

public class User {
    private String _name;
    private String _membership = "Bronze";

    public static List<User> admins;

    public User(String name) {
        set_name(name);
    }

    public String toString() {
        return get_name() + " " + get_membership();
    }

    public boolean equals(User u2) {
        if (get_name() == u2.get_name() && get_membership() == u2.get_membership()) {
            return true;
        } else {
            return false;
        }
    }
}
