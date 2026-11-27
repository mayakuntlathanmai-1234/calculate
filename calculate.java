import java.util.Scanner;

public final class CalculatorApp {

    private CalculatorApp() {
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Java Calculator");

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter operator (+,-,*,/): ");
        String op = sc.next();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        try {
            double result;

            switch (op) {
                case "+":
                    result = Calculator.add(a, b);
                    break;

                case "-":
                    result = Calculator.subtract(a, b);
                    break;

                case "*":
                    result = Calculator.multiply(a, b);
                    break;

                case "/":
                    result = Calculator.divide(a, b);
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Invalid operator"
                    );
            }

            System.out.println("Result: " + result);

        } catch (ArithmeticException |
                 IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}