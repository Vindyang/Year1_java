public class Commando extends Soldier {
    private double vocationAllowance;

    //create class for Commando
    public Commando(String name, double baseAllowance, double vocationAllowance) {
        super(name, baseAllowance);
        this.vocationAllowance = vocationAllowance;
    }


    //get the grossallowance for commando
    @Override
    public double getGrossAllowance() {
        return getBaseAllowance() + vocationAllowance;
    }

    @Override
    public String toString() {
        return "Commando{name='" + getName() + "', baseAllowance=" + getBaseAllowance() + "} ,  vocationAllowance=" + vocationAllowance + "}";
    }
}