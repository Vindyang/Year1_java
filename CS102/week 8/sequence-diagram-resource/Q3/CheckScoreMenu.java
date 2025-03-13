import java.util.Scanner;

public class CheckScoreMenu {
    private CheckScoreCtrl ctrl;

    public CheckScoreMenu(CheckScoreCtrl ctrl) {
        this.ctrl = ctrl;
    }

    public void display() {
        System.out.println("== Quiz Management System ==");
        System.out.println("1. Check student's score");
        System.out.println("2. Quit Application");
        System.out.print("Please enter your choice: ");
    }

    public void readOption() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            display();
            choice = sc.nextInt();
            switch (choice) {
                case 1 :
                    checkScore();
                    break;
                case 2 :
                    System.out.println("bye bye");
                    break;
                default :
                    System.out.println("Enter a choice between 1 to 2");
            }
        } while (choice != 2);
    }

    public void checkScore() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the student name ");
            String studentName = sc.nextLine();

            System.out.print("Enter the team name ");
            String quizName = sc.nextLine();

            double difference = ctrl.calculateDifferenceFromAverage(studentName, quizName);
            System.out.println(difference);

            if (difference > 0) {
                System.out.println(studentName + " is " + difference + " above the average ");
            } else if (difference < 0) {
                System.out.println(studentName + " is " + Math.abs(difference) + " below the average ");
            } else if (difference == 0) {
                System.out.println(studentName + " is sitting on the fence!");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}