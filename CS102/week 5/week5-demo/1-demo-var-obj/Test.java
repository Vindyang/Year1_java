// 1. Variable Types vs Object Types

public class Test {
    public static void main(String[] args) {
        // SMUStudent s = new SMUStudent();
        // s.mug(); //print mug //override th eone in parent class (student)
        // s.present(); //cant compile //cannot compile because there is not anu to be overriden in parent class
        Student s1 = new SMUStudent();
        SMUStudent s2 = new SMUStudent();
        Student s3 = new Student();
        Student s4 = new NUSStudent();
        Student s5 = null;

        System.out.println(s5 instanceof Student);      //false
        System.out.println(s5 instanceof SMUStudent);   //false

        System.out.println(s1 instanceof Student);      //true
        System.out.println(s1 instanceof SMUStudent);   //true

        System.out.println(s2 instanceof Student);      //true
        System.out.println(s2 instanceof SMUStudent);   //true

        System.out.println(s3 instanceof Student);      //true
        System.out.println(s3 instanceof SMUStudent);   //falase

        SMUStudent spy = s1; //cannot compile
        SMUStudent cast1 = (SMUStudent) s1; //compile cast it event though s1 is a SMUStudent object
        // SMUStudent s = (SMUStudent)s4;

        if (s4 instanceof SMUStudent) {
            SMUStudent s =  (SMUStudent)s4;
            s.present(); 
        }

        if (s4 instanceof SMUStudent s) {
            s.present();
        }
    }
}