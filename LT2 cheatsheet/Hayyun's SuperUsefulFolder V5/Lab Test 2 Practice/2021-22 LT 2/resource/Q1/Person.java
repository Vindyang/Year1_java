
/*
 *
 * Name:
 */
import java.util.*;

public class Person implements Comparable<Person> {
    private String name;
    private int age;
    private List<String> medicalCondition;
    private String vaccineCentre;
    private String vaccine;
    private char shotType;

    public Person(String name, int age, List<String> medicalCondition, String vaccineCentre, String vaccine,
            char shotType) {
        this.name = name;
        this.age = age;
        this.medicalCondition = medicalCondition;
        this.vaccineCentre = vaccineCentre;
        this.vaccine = vaccine;
        this.shotType = shotType;
    }

    public String toString() {
        return String.format("name=%s, age=%d, medicalCondition=%s, shotType=%c", this.name, this.age,
                this.medicalCondition, this.shotType);
    }

    public int compareTo(Person anotherPerson) {
        if (this.shotType != anotherPerson.shotType) {
            char thisShot = this.shotType;
            char anotherShot = anotherPerson.shotType;
            if (thisShot == 'S') {
                thisShot = 'F' + 1;
            } else if (thisShot == 'B') {
                thisShot = 'F' + 2;
            }

            if (anotherShot == 'S') {
                anotherShot = 'F' + 1;
            } else if (anotherShot == 'B') {
                anotherShot = 'F' + 2;
            }

            return Integer.compare(thisShot, anotherShot);
        }
        int thisNumMedicalCondition = 0;
        int anotherNumMedicalCondition = 0;

        if (this.medicalCondition != null) {
            thisNumMedicalCondition = this.medicalCondition.size();
        }

        if (anotherPerson.medicalCondition != null) {
            anotherNumMedicalCondition = anotherPerson.medicalCondition.size();
        }

        return Integer.compare(anotherNumMedicalCondition, thisNumMedicalCondition);
    }

}