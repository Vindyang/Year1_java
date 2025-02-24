// DO NOT EDIT
import java.util.Objects;

/**
 * Represent a team of students
 */
public class Team implements Comparable<Team> {
   private String name;
   private Student[] members;

   /**
    * Constructor
    * 
    * @param name    Team's name
    * @param members Array of Student objects who are members
    */
   public Team(String name, Student[] members) {
      this.name = name;
      this.members = members;
   }

   /**
    * Get team's name
    * 
    * @return Team's name
    */
   public String getName() {
      return name;
   }

   /**
    * Get members
    * 
    * @return Array of Student objects who are members
    */
   public Student[] getMembers() {
      return members;
   }

   /**
    * String representation of this object
    * 
    * @return String representation of this object
    */
   @Override
   public String toString() {
      return name;
   }

   /**
    * Compares this object with the specified object for order.
    * 
    * @param o Another team
    * @return
    *         Returns a negative integer, zero, or a positive integer as this
    *         object is less than, equal to, or greater than the specified object.
    */
   @Override
   public int compareTo(Team o) {
      return name.compareTo(o.name);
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
    * @param obj Another team
    * @return whether some other object is "equal to" this one.
    */
   @Override
   public boolean equals(Object obj) {
      return obj instanceof Team other && name.equals(other.name);
   }

}
