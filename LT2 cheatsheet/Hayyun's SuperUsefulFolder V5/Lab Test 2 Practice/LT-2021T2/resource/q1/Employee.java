// Name:
// Email ID:

//##############################################################
import java.sql.Array;
import java.util.*;

public class Employee extends Person{
    private ArrayList<Dependent> list;

    public Employee(String firstName, String lastName, int age){
        super(firstName, lastName, age);
    }

    public ArrayList<Dependent> getgDependents() {
        return list;
    }

    public void setgDependents(ArrayList<Dependent> list) {
        this.list = list;
    }

    
}
