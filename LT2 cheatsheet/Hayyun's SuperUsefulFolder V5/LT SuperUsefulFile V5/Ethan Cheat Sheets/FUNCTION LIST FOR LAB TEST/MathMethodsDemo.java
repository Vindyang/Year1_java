public class MathMethodsDemo {
    public static void main(String[] args) {
        // Absolute value
        int absValue = Math.abs(-10); // 10
        
        // Minimum and Maximum
        int minValue = Math.min(5, 10); // 5
        int maxValue = Math.max(5, 10); // 10
        
        // Power and Square root
        double power = Math.pow(2, 3); // 8.0
        double squareRoot = Math.sqrt(25); // 5.0
        
        // Rounding methods
        double ceilValue = Math.ceil(3.14); // 4.0
        double floorValue = Math.floor(3.14); // 3.0
        long roundedValue = Math.round(3.5); // 4
        
        // Trigonometric functions (values in radians)
        double sineValue = Math.sin(Math.PI / 2); // 1.0
        double cosineValue = Math.cos(0); // 1.0
        double tangentValue = Math.tan(Math.PI / 4); // 1.0
        
        // Logarithmic functions
        double naturalLog = Math.log(Math.E); // 1.0
        double log10Value = Math.log10(100); // 2.0
        
        // Random number generation
        double randomValue = Math.random(); // Random number between 0.0 and 1.0
        
        // Degree to Radian conversion
        double radians = Math.toRadians(180); // 3.141592653589793 (π)
        double degrees = Math.toDegrees(Math.PI); // 180.0
        
        // Signum function
        double signumValue = Math.signum(-5); // -1.0
        
        // Constants
        double piValue = Math.PI; // 3.141592653589793
        double eValue = Math.E; // 2.718281828459045
    }
}
