// Name:
// Email ID:

//##############################################################
public class Dependent extends Person {
    private char type;

    public Dependent(String firstName, String lastName, int age) {
        super(firstName, lastName, age);
    }

    public char getType() {
        return type;
    }

    public void setType(char type) {
        this.type = type;
    }

    public int compareTo(Dependent o) {
        
    }

    public String toString() {
        if (this.type == 'C') {
            return "Child Name " + super.toString();
        }
        return "Spouse Name " + super.toString();
    }

}
