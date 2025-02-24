import java.util.*;

public class Q3aTester {
    // public static Team getMostPopularTeam(List<Team> teams) {
    // if (teams == null || teams.isEmpty()) {
    // return null;
    // }
    // Team mostPopular = teams.get(0);
    // for (Team t : teams) {
    // if (t.getMembers().length > mostPopular.getMembers().length) {
    // mostPopular = t;
    // }
    // }
    // return mostPopular;
    // }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            try {
                List<Team> teamList = List.of(
                        new Team("G7", new Student[] {
                                new Student("S1", 3.7),
                                new Student("S2", 3.8)
                        }),
                        new Team("G8", new Student[] {
                                new Student("S3", 4.0),
                                new Student("S4", 3.8),
                                new Student("S5", 3.9)
                        }),
                        new Team("G9", new Student[] {
                                new Student("S6", 3.8),
                                new Student("S7", 3.8),
                                new Student("S8", 3.9),
                                new Student("S9", 3.9)
                        }));
                Team actual = Q3a.getMostPopularTeam(teamList);
                if ("G9".equals(actual.getName())) {
                    System.out.print(",4");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {

            }
        }
        {
            try {
                List<Team> teamList = List.of(
                        new Team("G11", new Student[] {
                                new Student("S02", 3.8)
                        }),
                        new Team("G12", new Student[] {
                                new Student("S06", 3.8)
                        }),
                        new Team("G13", new Student[] {
                                new Student("S09", 3.9),
                                new Student("S10", 4)
                        }));
                Team actual = Q3a.getMostPopularTeam(teamList);
                if ("G13".equals(actual.getName())) {
                    System.out.print(",4");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {

            }
        }
        {
            try {
                List<Team> teamList = new ArrayList<>();
                Team actual = Q3a.getMostPopularTeam(teamList);
                if (null == actual) {
                    System.out.print(",1");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {

            }
        }
        {
            try {
                Team actual = Q3a.getMostPopularTeam(null);
                if (null == actual) {
                    System.out.print(",1");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {

            }
        }
        System.out.println();
    }
}
