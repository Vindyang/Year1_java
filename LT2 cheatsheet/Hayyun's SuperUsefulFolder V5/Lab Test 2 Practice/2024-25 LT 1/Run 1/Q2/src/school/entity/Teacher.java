/*
 * Name    :
 * Email ID:
*/
package school.entity;
import school.entity.*;

public class Teacher extends Person {
    private String empNo;

    public Teacher(String name, String empNo){
        super(name);
        this.empNo = empNo;
    }
}
