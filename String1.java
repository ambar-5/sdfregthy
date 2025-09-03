public class String1 {

    public static boolean compareUsingCharAt(String s1, String s2) {
      
        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";

        boolean charAtResult = compareUsingCharAt(s1, s2);

        boolean equalsResult = s1.equals(s2);

        System.out.println("Comparison using charAt " + charAtResult);
        System.out.println("Comparison using equals" + equalsResult);

        if (charAtResult == equalsResult) {
            System.out.println("same result");
        } else {
            System.out.println("different results");
        }
    }
}
