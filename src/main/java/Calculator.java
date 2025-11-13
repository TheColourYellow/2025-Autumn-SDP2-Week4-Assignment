import java.util.Scanner;
import java.util.logging.Logger;

public class Calculator {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger(Calculator.class.getName());
        Scanner sc = new Scanner(System.in);
        logger.info("Enter the first number: ");
        double num1 = sc.nextDouble();

        logger.info("Enter the second number: ");
        double num2 = sc.nextDouble();

        logger.info("The result is: " + addValues(num1, num2));
    }

    public static double addValues(double num1, double num2) {
        return num1 + num2;
    }
    public static double subtractValues(double num1, double num2) {
        return num1 - num2;
    }
    public static double multiplyValues(double num1, double num2) {
        return num1 * num2;
    }
    public static double divideValues(double num1, double num2) {
        try {
            return num1 / num2;
        }
        catch (ArithmeticException ex) {
        }
        return 0;
    }

}
