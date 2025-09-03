public class Pointer {

    public static void generateException() {
        String t = null;  

        System.out.println("Length of the string: " + t.length());
    }

    public static void handleException() {
        String text = null;

        try {
            System.out.println("Length" + t.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException!");
            System.out.println("Exception" + e.getMessage());
        }
    }

    public static void main(String[] args) {
       
        try {
            generateException(); 
        } catch (NullPointerException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }

        handleException();
    }
}
