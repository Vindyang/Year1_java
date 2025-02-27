class Fridge implements AutoCloseable {
    public void close() {
        System.out.println("close");
    }
}
public class Demo0 {
    public static void main(String[] args) {
        try (Fridge f = new Fridge()) {
            System.out.println("A");
        }
        System.out.println("B");
    }
}
