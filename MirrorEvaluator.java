import java.util.InputMismatchException;
import java.util.Scanner;

public class MirrorEvaluator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Concave Mirror Focal Length Verification ===");
        try {
            System.out.print("Enter the object distance (u) in cm (positive magnitude): ");
            double u = input.nextDouble();

            System.out.print("Enter the image distance (v) in cm (positive magnitude for a real image): ");
            double v = input.nextDouble();

            // Basic validation
            if (u <= 0 || v <= 0) {
                System.out.println("Error: please enter positive magnitudes for u and v.");
                return;
            }

            // Avoid division by zero in denominator (u + v)
            double denom = u + v;
            if (denom == 0) {
                System.out.println("Error: u + v is zero, focal length is undefined (infinite).");
                return;
            }

            // Use magnitude form: f = (u * v) / (u + v)
            double f = (u * v) / denom;

            System.out.printf("%nCalculated focal length (f): %.2f cm%n", f);

            // Check acceptability using the requested range 9.0 <= f <= 11.0
            if (f >= 9.0 && f <= 11.0) {
                System.out.println("Result: The mirror is ACCEPTABLE ✅ (f lies between 9.0 cm and 11.0 cm)");
            } else {
                System.out.println("Result: The mirror is NOT acceptable ❌ (f is outside the required range)");
            }

        } catch (InputMismatchException ime) {
            System.out.println("Error: please enter numeric values only.");
        } finally {
            input.close();
        }
    }
}
