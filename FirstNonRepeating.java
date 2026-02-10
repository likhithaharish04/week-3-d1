public class FirstNonRepeating {

    public static char firstNonRepeatingChar(String s) {

        int[] freq = new int[256]; // ASCII

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        // Step 2: Find first non-repeating character
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }

        return '\0'; // Indicates none found
    }

    public static void main(String[] args) {
        String input = "swiss";
        char result = firstNonRepeatingChar(input);

        if (result == '\0') {
            System.out.println("None");
        } else {
            System.out.println(result);
        }
    }
}
