import java.util.Scanner;

public class IndexBound {

    public static void generateException(String t) {
        System.out.println("Char at index 100 " + t.charAt(100));
    }

    public static void handleException(String t) {
        try {
            System.out.println("Character at index 100: " + t.charAt(100));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught StringIndexOutOfBoundsException!");
            System.out.println("Exception Message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        String userInput = sc.next();

        System.out.println("Demonstrating Unhandled Exception");
        try {
            generateException(userInput); 
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }

        System.out.println("\n--- Demonstrating Handled Exception ---");
        handleException(userInput);
    }
}
