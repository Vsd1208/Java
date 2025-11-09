import java.util.Scanner;

public class ArrayIndexDemo {

    // Method to generate ArrayIndexOutOfBoundsException without handling
    public static void generateException(String[] names, int index) {
        // This will throw ArrayIndexOutOfBoundsException if index is out of bounds
        System.out.println("Name at index " + index + ": " + names[index]);
    }

    // Method to handle ArrayIndexOutOfBoundsException using try-catch
    public static void handleException(String[] names, int index) {
        try {
            System.out.println("Name at index " + index + ": " + names[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: Index " + index + " is out of bounds.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Define an array of names
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an index to access in the array: ");
        int index = scanner.nextInt();

        // First, generate the exception (caught in main to prevent crash)
        System.out.println("\n--- Generating Exception ---");
        try {
            generateException(names, index); // May crash if not caught
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main(): " + e);
        }

        // Then, properly handle the exception
        System.out.println("\n--- Handling Exception ---");
        handleException(names, index);
    }
}
