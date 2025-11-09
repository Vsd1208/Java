import java.util.Scanner;

public class NumberFormatDemo {

    // Method to generate NumberFormatException (no exception handling here)
    public static void generateException(String input) {
        // This will throw NumberFormatException if input is not a valid integer
        int number = Integer.parseInt(input);
        System.out.println("Converted number: " + number);
    }

    // Method to handle NumberFormatException using try-catch
    public static void handleException(String input) {
        try {
            int number = Integer.parseInt(input);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught: Invalid input \"" + input + "\"");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number (as string): ");
        String userInput = scanner.next();

        // First, intentionally generate exception without handling
        System.out.println("\n--- Generating Exception ---");
        try {
            generateException(userInput); // This may crash if not in try-catch
        } catch (NumberFormatException e) {
            System.out.println("Exception caught in main(): " + e);
        }

        // Then handle it properly
        System.out.println("\n--- Handling Exception ---");
        handleException(userInput);
    }
}
