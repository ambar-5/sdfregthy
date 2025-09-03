import java.util.Scanner;

public class Indexbound2 {

    public static void generateException(String[] names, int index) {
        System.out.println(+ index + ": " + names[index]);
    }

    public static void handleException(String[] names, int index) {
        try {
            System.out.println("Accessing name at index " + index + ": " + names[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException!");
            System.out.println("Exception Message: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught a general RuntimeException!");
            System.out.println("Exception Message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = {"ram", "shyam", "ghanshyam", "roni"};

        // Ask user to enter an index
        System.out.print("Enter an index to access the names array: ");
        int userIndex = scanner.nextInt();

        System.out.println(" Demonstrating Unhandled Exception");
        try {
            generateException(names, userIndex);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }

        System.out.println("Demonstrating Handled Exception");
        handleException(names, userIndex);
    }
}
