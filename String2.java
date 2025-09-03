public class String2{

    // Method to create a substring manually using charAt()
    public static String manualSubstring(String s, int start, int end) {
        String result = "";

        for (int i = start; i < end && i < s.length(); i++) {
            result += s.charAt(i);
        }

        return result;
    }

    public static void main(String[] args) {
        String original = "HelloWorld";
        int start = 2;
        int end = 7;

        String manualSub = manualSubstring(original, start, end);

        String builtInSub = original.substring(start, end);

        System.out.println("Original " + original);
        System.out.println("Manual Substring (charAt)" + manualSub);
        System.out.println("Builtin Substring" + builtInSub);

        if (manualSub.equals(builtInSub)) {
            System.out.println("equal");
        } else {
            System.out.println("NOT equal");
        }
    }
}
