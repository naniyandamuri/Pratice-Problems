import java.util.InputMismatchException;
import java.util.Scanner;

public class Task1_SafeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            System.out.println("Addition: " + (a + b));
            System.out.println("Subtraction: " + (a - b));
            System.out.println("Multiplication: " + (a * b));

            if (b == 0) {
                throw new ArithmeticException("Division or modulus by zero is not allowed.");
            }
            System.out.println("Division: " + (a / b));
            System.out.println("Modulus: " + (a % b));
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numeric values.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Calculator closed.");
        }
    }
}
