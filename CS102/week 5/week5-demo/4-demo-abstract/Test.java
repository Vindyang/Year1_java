// 4. Abstract methods vs empty methods
// 8. Interface/Abstract class as data Types
public class Test {
    public static void main(String[] args) {
        Animal a = new Cat();
        Cat b = new Cat();
        a.makeNoise();  
        b.makeNoise();
    }
}