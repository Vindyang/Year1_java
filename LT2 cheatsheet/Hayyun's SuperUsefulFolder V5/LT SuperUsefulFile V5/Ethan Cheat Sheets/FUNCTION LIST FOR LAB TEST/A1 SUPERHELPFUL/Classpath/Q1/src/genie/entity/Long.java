package genie.entity;

public class Long {

    public static long parseLong(String s) {
        return java.lang.Long.parseLong(s.substring(2), 16);
    }
}
