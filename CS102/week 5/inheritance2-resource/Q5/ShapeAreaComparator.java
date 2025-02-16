import java.util.Comparator;

public class ShapeAreaComparator implements Comparator<Shape> {

    @Override
    public int compare(Shape o1, Shape o2) {
        //calculate the area of the shape
        double area1 = o1.getArea();
        double area2 = o2.getArea();

        //compare the area of the shape
        return Double.compare(area1, area2);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj;
    }
}