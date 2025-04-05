public class Test {
    public static void main(String[] args) {
        Basketball a = new Basketball();
        Ball b = a;
        Rollable c = a;
        a.roll();
        b.roll();
        c.roll();
        System.out.print(a);
        System.out.print(b);
        System.out.print(c);
    }
}