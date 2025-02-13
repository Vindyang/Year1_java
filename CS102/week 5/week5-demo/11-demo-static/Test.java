public class Test {
    public static void main(String[] args) {
        Child c = new Child();
        Parent p = new Child();

        //static mehtods are not inherited
        c.staticPrint(); //child
        p.staticPrint(); //parent

        //use the class name to invoke the static method
        Child.staticPrint(); //way recommended by Java coding convention
        Parent.staticPrint();
    }
}