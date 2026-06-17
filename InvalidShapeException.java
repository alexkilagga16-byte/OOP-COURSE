/**
 * Custom exception thrown whenever a shape is given geometrically
 * invalid data, e.g. a non-positive radius/side length, three sides
 * that violate the triangle inequality, or a non-positive resize factor.
 *
 * DESIGN DECISION: this is implemented as a CHECKED exception
 * (it extends Exception, not RuntimeException).
 *
 * Reasoning: an invalid dimension is an expected, recoverable business
 * rule violation (e.g. bad user input) rather than a programming bug.
 * Making it checked forces every caller that builds a Shape to either
 * handle the problem (try/catch) or explicitly propagate it (throws),
 * which is exactly the discipline we want around user-supplied
 * geometric data. A RuntimeException could silently slip past a
 * careless caller and crash the program later, far from the real cause.
 */
public class InvalidShapeException extends Exception {

    public InvalidShapeException(String message) {
        super(message);
    }

    public InvalidShapeException(String message, Throwable cause) {
        super(message, cause);
    }
}
