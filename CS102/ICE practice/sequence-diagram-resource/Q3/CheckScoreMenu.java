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

        System.out.print("Enter the student's name>");
        String name = sc.nextLine();

        System.out.print("Enter the quiz's name >");
        String quizName = sc.nextLine();

        double difference = ctrl.calculateDifferenceFromAverage(name, quizName);
        System.out.println(difference);

        try {

            if (difference > 0) {
                System.out.println(name + " is " + difference + " marks below the average");
            } else if (difference < 0) {
                System.out.println(name + " is " + Math.abs(difference) + " below the average ");
            } else if (difference == 0) {
                System.out.println(name + " is sitting on the fence!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}