// interface for Shape
interface Shape {
    double getArea();
    double getPerimeter();
}

public class Octagon implements Shape{
    private double side;

    // Octagon constructor
    public Octagon (double side) {
        this.side = side;
    }

    //getter for side
    public double getSide() {
        return side;
    }

    //getter for area
    @Override
    public double getArea() {
       return side * side * (2 + 2 * Math.sqrt(2));
    }

    //getter for perimeter
    @Override
    public double getPerimeter() {
        return 8 * side;
    }

    //getter for string
    @Override
    public String toString() {
        return "An octagon whose side is " + side + " will have an area and perimeter of " + String.format("%.2f", getArea()) + " and " + String.format("%.0f", getPerimeter()) + " respectively.";
    }

    // Main method for printing
    public static void main(String[] args) {
        Octagon octagon = new Octagon(12);
        System.out.println(octagon);
    }
}