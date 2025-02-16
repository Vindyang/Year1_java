// https://www.geeksforgeeks.org/cloneable-interface-in-java/
public class Box implements Cloneable {
    private int length;
    private int breadth;
    private int height;

    public Box (int length, int breadth, int height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

   @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        // ensure that the objects being compared are of the same class
        // https://www.tpointtech.com/java-object-getclass-method
        // if (obj == null || getClass() != obj.getClass()) {
        //     return false;
        // }
        // less strict than getclass because it considers subclass relationships
         if (!(obj instanceof Box)) {
            return false;
        }
        Box box = (Box) obj;
        return length == box.length && breadth == box.breadth && height == box.height;
    }


    @Override
    public String toString() {
        return "height: " + height + ", breadth: " + breadth + ", length: " + length;
    }

    @Override
    public Object clone() {
    try {
        return super.clone();
        // return new Box(this.length, this.breadth, this.height);
        // https://www.geeksforgeeks.org/clone-method-in-java-2/
        /* CloneNotSupportedException avoid potential runtime error when clone() is called on an object
        that does not implement Cloneable interface
        */
    } catch (CloneNotSupportedException e) {
        throw new AssertionError(); // This should never happen
    }
}
    
}
