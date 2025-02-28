import java.util.*;

public class OOP {
    public static void main(String[] args) {
        User.admins = new ArrayList<User>();
        User.admins.add(new User("Caleb"));
        User.admins.add(new User("You"));
        User.admins.add(new User("Test"));

        // System.out.println(users.get(0).get_name());
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i).get_name());
        }

        for (User u : users) {
            System.out.println(u.get_name());
        }
    }
}