public class Loop {
    public static void main(String[] args) {
        for (int i = 3; i <= 5; i++) {
            switch (i) {
                default:
                    System.out.print("A");
                case 4:
                    System.out.print("B");
                    break;
                case 3:
                    System.out.print("C");
            }
        }
        System.out.println();
    }
}
