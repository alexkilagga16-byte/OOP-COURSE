/**
 * Abstract superclass for every shape in the drawing package.
 * Declares the fields and behaviour that all shapes share, and
 * forces every concrete subclass to provide its own area, perimeter
 * and resize logic (abstraction + polymorphism).
 */
public abstract class Shape {

    protected String color = "white";
    protected boolean filled;

    public Shape() {
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    // Declared to throw InvalidShapeException because every concrete
    // implementation must reject a non-positive scaling factor.
    public abstract void resize(double factor) throws InvalidShapeException;

    @Override
    public String toString() {
        return String.format("color=%s, filled=%b", color, filled);
    }
}
