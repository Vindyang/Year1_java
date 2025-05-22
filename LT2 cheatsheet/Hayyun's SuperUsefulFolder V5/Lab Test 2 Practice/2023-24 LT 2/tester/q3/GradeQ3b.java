import java.util.*;

public class GradeQ3b {
        public static void main(String[] args) {
            int tcNum = 1;
            {
                try {
                    Student s1 = new Student("OUH Ah Seng", 4.3);
                    Student s2 = new Student("AB Long", 4.2);
                    Student s3 = new Student("Gideon WHATEVER Seng", 4.1);
                    Team t = new Team("g1", new Student[] { s1, s2, s3 });
                    List<String> expected = List.of("AB", "OUH", "WHATEVER");
                    List<String> actual = new ArrayList<>(Q3b.getSurnames(t));
                    Collections.sort(actual);
                    if (expected.equals(actual)) {
                        System.out.print(",4");
                    } else {
                        System.out.print(",0");
    
                    }
                } catch (Throwable e) {
    e.printStackTrace();
                }
            }
            {
                try {
                    Student s1 = new Student("AH Seng", 4.3);
                    Student s3 = new Student("Lily   Mary Ching   CHOY", 4.1);
                    Student s2 = new Student("BOY Ah Seng", 4.2);
                    Student s4 = new Student("Busy C  Seng", 4.2);
                    Team t = new Team("g1", new Student[] { s1, s2, s3, s4 });
                    List<String> expected = List.of("AH", "BOY", "C", "CHOY");
                    List<String> actual = new ArrayList<>(Q3b.getSurnames(t));
                    if (expected.equals(actual)) {
                        System.out.print(",1");
                    } else {
                        System.out.print(",0");
                    }
                 } catch (Throwable e) {
    
                }
                System.out.println();
            }
        }
    }