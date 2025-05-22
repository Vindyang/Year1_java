/*
 *
 * Name:
 */
import java.util.*;

 public class Adult extends Person{
    private boolean isElderly;

    public Adult(String name, int age, List<String> medicalCondition, String vaccineCentre, String vaccine, char shotType, boolean isElderly){
        super(name, age, medicalCondition, vaccineCentre, vaccine, shotType);
        this.isElderly = isElderly;
    }

    public String toString(){
        return String.format("Adult [%s , isElderly=%b]", super.toString(), this.isElderly);
    }
}