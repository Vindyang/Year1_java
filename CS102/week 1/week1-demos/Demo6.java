// Strings

// the package that string is in 
import java.lang.*;

public class Demo6 {
    public static void main(String[] args) {
        // charAt(int pos)
        // {
        //     String s = "abc";
        //     int idx = 1;
        //     char c = s.charAt(idx); // s[2]
        //     System.out.printf("s.charAt(%d) = %c\n", idx, c);
        // }

        // indexOf
        // lastIndexOf
        {
            String s1 = "abcdefcd";
            String needle = "cd"; //"cdf" will return -1 (cant find it)
            //print ->
            //println -> everything + end of line character
            //printf -> print formatted string
            System.out.printf("s1.indexOf(%s) = %s\n", needle, s1.indexOf(needle));
            System.out.printf("s1.lastIndexOf(%s) = %s\n", needle, s1.lastIndexOf(needle));
        }

        // substring(end)
        // substring(start, end)
        // {
        // // 0123456
        // // abcdefg
        // String str = "abcdefg";
        // System.out.println(str.substring(2));
        // System.out.println(str.substring(2, 5)); //inclusive, exclusive
        // }

        // split
        // {
        //     String str = "a,b,c,d";
        //     String delimiter = ",";
        //     String[] values = str.split(delimiter); // {"a", "b", "c", "d"}
        //     System.out.printf("\"%s\".split(%s)\n", str, delimiter);
        //     for (String token : values) {
        //         System.out.println(token);
        //     }
        //     for (int i = 0; i < values.length; i++) {
        //         System.out.println(values[i]);
        //     }
        // }

        // compareTo
        // {
        //     String s1 = "aac";
        //     String s2 = "abc";
        //     String s3 = "abc";
        //     System.out.printf("\"%s\".compareTo(\"%s\") = %d%n", s1, s2, s1.compareTo(s2));
        //     System.out.printf("\"%s\".compareTo(\"%s\") = %d%n", s2, s1, s2.compareTo(s1));
        //     System.out.printf("\"%s\".compareTo(\"%s\") = %d%n", s2, s3, s2.compareTo(s3));  
        // }

        // equals
        // equalsIgnoreCase
        // {
        //     String s1 = "abc";
        //     String s2 = "abc";
        //     String s3 = "ABC";
        //     System.out.printf("\"%s\".compareTo(\"%s\") = %d%n", s1, s2, s1.compareTo(s2));
        //     System.out.printf("\"%s\".compareTo(\"%s\") = %d%n", s2, s3, s2.compareTo(s3));
        //     System.out.printf("\"%s\".equals(\"%s\") = %b%n", s1, s2, s1.equals(s2));
        //     System.out.printf("\"%s\".equalsIgnoreCase(\"%s\") = %b%n", s2, s3, s2.equalsIgnoreCase(s3));   
        //     System.out.println();
        // }

        // strip
        // stripLeading
        // stripTrailing
        // StripIndent (for you to find out)
        // {
        //     System.out.println("Demo: strip(), stripLeading(), stripTrailing()");
        //     String str = "  apple orange pear    ";
        //     System.out.printf("\"%s\".strip()         = |%s|%n", str, str.strip());
        //     System.out.printf("\"%s\".stripLeading()  = |%s|%n", str, str.stripLeading());
        //     System.out.printf("\"%s\".stripTrailing() = |%s|%n", str, str.stripTrailing());
        // }
        
    }
}
