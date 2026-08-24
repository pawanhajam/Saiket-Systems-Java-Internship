import java.util.Scanner;

public class TemperatureConverter {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== TEMPERATURE CONVERTER =====");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.print("Choose conversion: ");
        int choice = scanner.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = scanner.nextDouble();

        double result;

        if (choice == 1) {
            result = celsiusToFahrenheit(temperature);
            System.out.printf("%.2f Celsius = %.2f Fahrenheit%n",
                    temperature, result);

        } else if (choice == 2) {
            result = fahrenheitToCelsius(temperature);
            System.out.printf("%.2f Fahrenheit = %.2f Celsius%n",
                    temperature, result);

        } else {
            System.out.println("Invalid choice. Please select 1 or 2.");
        }

        scanner.close();
    }
}