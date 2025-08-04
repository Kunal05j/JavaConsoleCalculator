import java.util.Scanner;

public class Calculator {


    public static double add(double a, double b) {
        return a + b;
    }


    public static double subtract(double a, double b) {
        return a - b;
    }


    public static double multiply(double a, double b) {
        return a * b;
    }


    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        System.out.println(" Calculator");

        while (run) {

            System.out.println("Options: Addition, Subtraction, Multiplication, Division, Exit");

            System.out.print("Enter operation: ");
            String operation = sc.nextLine();

            if (operation.equalsIgnoreCase("Exit")) {
                System.out.println("Exiting calculator");
                run = false;
                break;
            }

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            sc.nextLine(); // Consume the leftover newline

            double result = 0;

            if (operation.equalsIgnoreCase("Addition")) {
                result = add(num1, num2);
            } else if (operation.equalsIgnoreCase("Subtraction")) {
                result = subtract(num1, num2);
            } else if (operation.equalsIgnoreCase("Multiplication")) {
                result = multiply(num1, num2);
            } else if (operation.equalsIgnoreCase("Division")) {
                result = divide(num1, num2);
            } else {
                System.out.println("Invalid operation. Please try again.");
                continue;
            }

            System.out.println("Result:" + result);
        }

    }
}
