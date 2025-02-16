import java.util.ArrayList;

public class ShapeUtility {
    public static Octagon getLargestOctagon(ArrayList<Shape> shapeList) {
        if (shapeList == null ||  shapeList.isEmpty()) {
            return null;
        }

        // define largest octagon
        Octagon largestOctagon = null;
        // define max area
        double maxArea = 0;

        /*https://www.geeksforgeeks.org/difference-between-for-loop-and-enhanced-for-loop-in-java/
        enhanced for loop*/
        //iterates through each element in the shapeList
        for (Shape shape : shapeList) {
            // checks whether the shape object is an instance of the Octagon class
            if (shape instanceof Octagon) {
                //casts the shape into an Octagon object
                Octagon octagon = (Octagon) shape;
                double area = octagon.getArea();
                //checks if the current octagon has larger area than the previous found
                if (largestOctagon == null || area > maxArea) {
                    largestOctagon = octagon;
                    maxArea = area;
                }
            }
        }
        return largestOctagon;
    }

    public static ArrayList<Shape> getAllNonRectangles(ArrayList<Shape> shapeList) {
        //initialize nonRectangles to store shapes that are not rectangle
        ArrayList<Shape> nonRectangles = new ArrayList<>();
        //returns empty list if the shapList is null
        if (shapeList == null) {
            return nonRectangles;
        }

        //iterates through each Shape in the shapeList
        for (Shape shape : shapeList) {
            //check if the current shape is not an instance of the rectangle class
            if (!(shape instanceof Rectangle)) {
                //add the shape to nonRectangle list if the shape is not rectangle
                nonRectangles.add(shape);
            }
        }
        return nonRectangles;
    }

    public static ArrayList<Square> getAllSquareWithMinArea(ArrayList<Shape> shapeList, int minArea) {
        //initialize squares to store squares 
        ArrayList<Square> squares = new ArrayList<>();
        //return empty list if the shapeList is null
        if (shapeList == null) {
            return squares;
        }

        //iterates through each shape in the shapeList
        for (Shape shape : shapeList) {
            //checks if the current shape is an instance of the Square class
            if (shape instanceof Square) {
                //casts the shape into a Square object
                Square square = (Square) shape;
                //checks if the area of the current square is greater than or equal to the minArea
                if (square.getArea() >= minArea) {
                    squares.add(square);
                }
            }
        }      
        return squares;  
    }

    public static ArrayList<Shape> getAllRectangleWithMinLength(ArrayList<Shape> shapeList, int minLength) {
        //initialize rectangles to store rectangles
        ArrayList<Shape> rectangles = new ArrayList<>();
        //return empty list if the shapeList is null
        if (shapeList == null) {
            return rectangles;
        }
        //iterates through each shape in the shapeList
        for (Shape shape : shapeList) {
            //checks if the current shape is an instance of the Rectangle class
            if (shape instanceof Rectangle) {
                //casts the shape into a Rectangle object
                Rectangle rectangle = (Rectangle) shape;
                //checks if the length of the current rectangle is greater than or equal to the minLength
                if (rectangle.getLength() >= minLength) {
                    rectangles.add(rectangle);
                }
            }
        }
        return rectangles;
    }
}