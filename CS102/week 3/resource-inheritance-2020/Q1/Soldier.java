public class Soldier {
    //needs to be private based on the UML diagram
    private String name;
    private double baseAllowance;

    //create a class for soldier
    public Soldier (String name, double baseAllowance) {
        this.name = name;
        this.baseAllowance = baseAllowance;
    }

    //get the name of the soldier
    public String getName() {
        return name;
    }

    //get the baseallowance for the soldier
    public double getBaseAllowance() {
        return baseAllowance;
    }

    //get the grossallowance for the soldier
    public double getGrossAllowance() {
        return baseAllowance;
    }

    @Override
    public String toString() {
        return "Soldier{name='" + name + "', baseAllowance=" + baseAllowance + "}";
    }
}