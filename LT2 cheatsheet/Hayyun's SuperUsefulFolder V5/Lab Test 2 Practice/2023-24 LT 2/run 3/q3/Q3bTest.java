public class Q3bTest {
    public static void main(String[] args) {
        int tcNum = 1;
        {
            System.out.printf("TC%d%n", tcNum++);
            Student s1 = new Student("TIONG Ah Seng", 4.3);
            Student s2 = new Student("Billy TAN", 4.2);
            Student s3 = new Student("Charles LEE Sen", 4.1);
            Team t = new Team("g1", new Student[] { s1, s2, s3 });
            System.out.println("Expected:[LEE, TAN, TIONG]");
            System.out.println("Actual  :" + Q3b.getSurnames(t));
            System.out.println();
        }
        {
            System.out.printf("TC%d%n", tcNum++);
            Student s1 = new Student("LEE Ah Seng", 4.3);
            Student s2 = new Student("Billy TIO", 4.2);
            Student s3 = new Student("Charles OUH Sen", 4.1);
            Student s4 = new Student("Whatever  OUH", 4.1);
            Student s5 = new Student("Anything    Sen ANG", 4.1);
            Team t = new Team("g1", new Student[] { s1, s2, s3, s3, s5 });
            System.out.println("Expected:[ANG, LEE, OUH, TIO]");
            System.out.println("Actual  :" + Q3b.getSurnames(t));
            System.out.println();
        }
    }
}
