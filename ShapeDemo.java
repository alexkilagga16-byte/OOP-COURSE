import java.util.ArrayList;
import java.util.List;

/**
 * Driver class that demonstrates abstraction, inheritance, polymorphism
 * (dynamic binding) and custom-exception handling for the Shape hierarchy.
 */
public class ShapeDemo {

    // Prints the area of every shape through the superclass reference.
    // The actual method invoked (Circle/Rectangle/Triangle's getArea())
    // is resolved at RUN TIME, not compile time -- this is dynamic binding.
    public static void printAreas(Shape[] shapes) {
        System.out.println("--- Areas of all shapes (via Shape superclass reference) ---");
        for (Shape s : shapes) {
            System.out.printf("%-55s area = %.2f%n", s, s.getArea());
        }
    }

    // Returns the shape with the largest area by comparing getArea() values.
    public static Shape largest(Shape[] shapes) {
        Shape biggest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > biggest.getArea()) {
                biggest = s;
            }
        }
        return biggest;
    }

    public static void main(String[] args) {

        List<Shape> validShapes = new ArrayList<>();

        try {
            validShapes.add(new Circle(5.0, "red", true));
            validShapes.add(new Rectangle(4.0, 6.0, "blue", false));
            validShapes.add(new Triangle(3.0, 4.0, 5.0, "green", true));
            validShapes.add(new Circle(2.5, "yellow", false));
        } catch (InvalidShapeException e) {
            System.out.println("Unexpected error while building demo shapes: " + e.getMessage());
        }

        Shape[] shapes = validShapes.toArray(new Shape[0]);

        printAreas(shapes);

        Shape biggest = largest(shapes);
        System.out.println();
        System.out.println("--- Largest shape ---");
        System.out.printf("%s has the largest area = %.2f%n", biggest, biggest.getArea());

        // ---- Demonstrate InvalidShapeException: bad triangle ----
        System.out.println();
        System.out.println("--- Demonstrating InvalidShapeException (invalid triangle) ---");
        try {
            Triangle badTriangle = new Triangle(1.0, 2.0, 10.0, "black", false);
            validShapes.add(badTriangle);
            System.out.println("This line should never print.");
        } catch (InvalidShapeException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        // ---- Demonstrate InvalidShapeException: bad resize factor ----
        System.out.println();
        System.out.println("--- Demonstrating InvalidShapeException (invalid resize factor) ---");
        try {
            shapes[0].resize(-2);
            System.out.println("This line should never print.");
        } catch (InvalidShapeException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        // ---- Dynamic binding, made explicit ----
        System.out.println();
        System.out.println("--- Dynamic binding (each call resolves to the runtime type's own method) ---");
        for (Shape s : shapes) {
            System.out.printf("shapeRef.getArea() on a %-10s -> calls %s.getArea() -> %.2f%n",
                    "Shape", s.getClass().getSimpleName(), s.getArea());
        }
    }
}
