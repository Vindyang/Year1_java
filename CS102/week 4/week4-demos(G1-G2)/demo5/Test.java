import entity.*;
// import lib/example.jar/entity.*; THIS IS WRONG

public class Test {
    public static void main(String[] args) {
        Person p = new Person("amy");
        System.out.println(p);

    }
    
}
//command to run
//javac -cp lib/example.jar Test.java
//java -cp "lib/example.jar:." Test