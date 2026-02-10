public class ReverseWords {

    public static String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {
            // Skip spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) break;

            int end = i;

            // Find start of the word
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Append word
            result.append(s.substring(i + 1, end + 1)).append(" ");
        }

        // Remove trailing space
        return result.toString().trim();
    }

    public static void main(String[] args) {
        String input = "  Java   is   very   powerful  ";
        System.out.println(reverseWords(input));
    }
}
