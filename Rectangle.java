public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height) throws InvalidShapeException {
        this(width, height, "white", false);
    }

    public Rectangle(double width, double height, String color, boolean filled) throws InvalidShapeException {
        super(color, filled);
        validateDimensions(width, height);
        this.width = width;
        this.height = height;
    }

    private static void validateDimensions(double width, double height) throws InvalidShapeException {
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException(
                    "Rectangle width and height must be positive, but got width=" + width + ", height=" + height);
        }
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) throws InvalidShapeException {
        validateDimensions(width, this.height);
        this.width = width;
    }

    public void setHeight(double height) throws InvalidShapeException {
        validateDimensions(this.width, height);
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive, but got: " + factor);
        }
        this.width *= factor;
        this.height *= factor;
    }

    @Override
    public String toString() {
        return String.format("Rectangle[width=%.2f, height=%.2f, %s]", width, height, super.toString());
    }
}
