//extends <Superclass> implements <interface1>, <interface2>
class Plane implements Flyable {
    public void fly() {};
    public void speed() {};
}
public abstract class Animal  implements Flyable, Swimmable {
    public void eat() {}; //animal

    public void fly() {}; //flyable

    public void swim() {}; //swimmable

    public void speed() {};

    public static void main(String[] args) {
        Duck d = new Duck();
        Flyable f = new Plane();
        if ( f instanceof Swimmable) {
            Swimmable s = (Swimmable)f;
        }
        Swimmable s = (Swimmable)f;

    }
}
