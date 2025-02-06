public class RadioActiveTest {

    public static double calculateMass(double initialMass, double rateOfDecay, int years) {
        //convert from percentage to decimal
        double decayRate = rateOfDecay / 100;
        //calculate final mass using java Math.pow method
        double result = initialMass * Math.pow((1 - decayRate), years);
        //round the result to 3 decimal places
        return Math.round(result * 1000.0) / 1000.0;   
    }

    public static void main(String[] args) {
        /*
         calculate the final mass of a radioactive substance after 5 years
         when it’s initial mass is 500(gm) and rate of decay is 10 (%),
         */

        double result = calculateMass(500, 10, 5);
        System.out.println("Expected:295.245");
        System.out.println("Actual  :" + result);
    }
}
