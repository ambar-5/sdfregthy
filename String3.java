import java.util.Scanner;

public class String3 {

    public static char[] customToCharArray(String s) {
        int length = s.length();
        char[] result = new char[length];

        for (int i = 0; i < length; i++) {
            result[i] = s.charAt(i);
        }

        return result;
    }

    public static boolean compareCharArrays(char[] a1, char[] a2) {
        if (a1.length != a2.length) {
            return false;
        }

        for (int i = 0; i < a1.length; i++) {
            if (a1[i] != a2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        String input = scanner.next(); 

        char[] customArray = customToCharArray(input);

        char[] builtInArray = input.toCharArray();

        boolean isEqual = compareCharArrays(customArray, builtInArray);

        
        for (char c : customArray) {
            System.out.print(c + " ");
        }

        
        for (char c : builtInArray) {
            System.out.print(c + " ");
        }

        System.out.println("\nAre both arrays equal? " + isEqual);
    }
}
