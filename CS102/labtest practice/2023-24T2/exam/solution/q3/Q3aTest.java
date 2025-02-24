import java.util.ArrayList;
import java.util.List;

public class Q3aTest {

    public static void main(String[] args) {
        int tcNum = 1;
        {
            List<Team> teamList = List.of(
                    new Team("G1", new Student[]{
                            new Student("S1", 3.7),
                            new Student("S2", 3.8)
                    }),
                    new Team("G2", new Student[]{
                            new Student("S3", 4.0),
                            new Student("S4", 3.8),
                            new Student("S5", 3.9)
                    }),
                    new Team("G3", new Student[]{
                            new Student("S6", 3.8),
                            new Student("S7", 3.8),
                            new Student("S8", 3.9),
                            new Student("S9", 3.9)
                    }));
            Team actual = Q3a.getMostPopularTeam(teamList);
            System.out.printf("TC%d%n", tcNum++);
            System.out.println("Expected:G3");
            System.out.println("Actual  :" + actual);
            System.out.println();
        }
        {
            List<Team> teamList = List.of(
                    new Team("G1", new Student[]{
                            new Student("S01", 3.7),
                            new Student("S02", 3.8)
                    }),
                    new Team("G2", new Student[]{
                            new Student("S03", 4.0),
                            new Student("S04", 3.8),
                            new Student("S05", 3.9),
                            new Student("S06", 3.8)
                    }),
                    new Team("G3", new Student[]{
                            new Student("S07", 3.8),
                            new Student("S08", 3.9),
                            new Student("S09", 3.9),
                            new Student("S10", 4)
                    }));
            Team actual = Q3a.getMostPopularTeam(teamList);
            System.out.printf("TC%d%n", tcNum++);
            System.out.println("Expected:G2");
            System.out.println("Actual  :" + actual);
            System.out.println();
        }
        {
            List<Team> teamList = new ArrayList<>();
            Team actual = Q3a.getMostPopularTeam(teamList);
            System.out.printf("TC%d%n", tcNum++);
            System.out.println("Expected:null");
            System.out.println("Actual  :" + actual);
            System.out.println();
        }
        {
            Team actual = Q3a.getMostPopularTeam(null);
            System.out.printf("TC%d%n", tcNum++);
            System.out.println("Expected:null");
            System.out.println("Actual  :" + actual);
        }
    }
}
