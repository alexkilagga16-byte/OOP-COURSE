public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) throws InvalidShapeException {
        this(sideA, sideB, sideC, "white", false);
    }

    public Triangle(double sideA, double sideB, double sideC, String color, boolean filled)
            throws InvalidShapeException {
        super(color, filled);
        validateSides(sideA, sideB, sideC);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // Checks both positivity and the triangle inequality
    // (sum of any two sides must exceed the third).
    private static void validateSides(double a, double b, double c) throws InvalidShapeException {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new InvalidShapeException("Triangle sides must be positive, but got: " + a + ", " + b + ", " + c);
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidShapeException(
                    "Sides " + a + ", " + b + ", " + c + " violate the triangle inequality");
        }
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }

    @Override
    public double getArea() {
        // Heron's formula
        double s = (sideA + sideB + sideC) / 2.0;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive, but got: " + factor);
        }
        this.sideA *= factor;
        this.sideB *= factor;
        this.sideC *= factor;
    }

    @Override
    public String toString() {
        return String.format("Triangle[sides=%.2f,%.2f,%.2f, %s]", sideA, sideB, sideC, super.toString());
    }
}
