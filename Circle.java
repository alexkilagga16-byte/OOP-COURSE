public class Circle extends Shape {

    private double radius;

    public Circle(double radius) throws InvalidShapeException {
        this(radius, "white", false);
    }

    public Circle(double radius, String color, boolean filled) throws InvalidShapeException {
        super(color, filled);
        validateRadius(radius);
        this.radius = radius;
    }

    private static void validateRadius(double radius) throws InvalidShapeException {
        if (radius <= 0) {
            throw new InvalidShapeException("Circle radius must be positive, but got: " + radius);
        }
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) throws InvalidShapeException {
        validateRadius(radius);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive, but got: " + factor);
        }
        this.radius *= factor;
    }

    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f, %s]", radius, super.toString());
    }
}
