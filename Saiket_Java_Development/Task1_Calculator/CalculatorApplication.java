import java.util.Scanner;

public class CalculatorApplication {

    // Method for addition
    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    // Method for subtraction
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    // Method for multiplication
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    // Method for division
    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }

        return num1 / num2;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("===== BASIC CALCULATOR =====");

        while (running) {

            try {
                System.out.println("\n1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Exit");

                System.out.print("Choose an operation: ");
                int choice = scanner.nextInt();

                if (choice == 5) {
                    System.out.println("Calculator closed. Thank you!");
                    running = false;
                    continue;
                }

                if (choice < 1 || choice > 5) {
                    System.out.println("Invalid choice. Please choose between 1 and 5.");
                    continue;
                }

                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                double result;

                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        System.out.println("Result = " + result);
                        break;

                    case 2:
                        result = subtract(num1, num2);
                        System.out.println("Result = " + result);
                        break;

                    case 3:
                        result = multiply(num1, num2);
                        System.out.println("Result = " + result);
                        break;

                    case 4:
                        result = divide(num1, num2);
                        System.out.println("Result = " + result);
                        break;
                }

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid numbers.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}