import java.util.Scanner;

public class Argument {

    public static void generateException(String text) {
        System.out.println("Substring (5, 2): " + text.substring(5, 2));
    }

    public static void handleException(String text) {
        try {
            System.out.println("Substring (5, 2): " + text.substring(5, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException!");
            System.out.println("Exception Message: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught a general RuntimeException!");
            System.out.println("Exception Message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a string: ");
        String userInput = sc.next();

        System.out.println("Demonstrating Unhandled Exception");
        try {
            generateException(userInput);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught" + e.getMessage());
        }

        System.out.println("Demonstrating Handled Exception");
        handleException(userInput);
    }
}
