// DO NOT EDIT
import java.util.Objects;

/**
 * Represents a student
 */
public class Student implements Comparable<Student> {
   private String name;
   private double gpa;

   /**
    * Constructor
    * 
    * @param name Name of student
    * @param gpa  GPA of student
    */
   public Student(String name, double gpa) {
      this.name = name;
      this.gpa = gpa;
   }

   /**
    * Get name
    * 
    * @return Name of student
    */
   public String getName() {
      return name;
   }

   /**
    * Get GPA
    * 
    * @return GPA of student
    */
   public double getGPA() {
      return gpa;
   }

   /**
    * @return hashcode
    */
   @Override
   public int hashCode() {
      return Objects.hash(name);
   }

   /**
    * Indicates whether some other object is "equal to" this one.
    * 
    * @param obj Another Student
    * @return whether some other object is "equal to" this one.
    */
   @Override
   public boolean equals(Object obj) {
      return obj instanceof Student other && name.equals(other.name);
   }

   /**
    * String representation of this object
    * 
    * @return String representation of this object
    */
   @Override
   public String toString() {
      return name + "(" + gpa + ")";
   }

   /**
    * Compares this object with the specified object for order.
    * 
    * @param o Another Student 
    * @return
    *         Returns a negative integer, zero, or a positive integer as this
    *         object is less than, equal to, or greater than the specified object.
    */
   @Override
   public int compareTo(Student o) {
      return name.compareTo(o.name);
   }

}