public class StringCompression {

    public static String compress(String s) {

        if (s == null || s.length() == 0) return s;

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {

            // If same character, increase count
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } 
            // Character change or end of string
            else {
                result.append(s.charAt(i - 1));
                if (count > 1) {
                    result.append(count);
                }
                count = 1; // reset
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(compress("aaabbcccc"));
        System.out.println(compress("abcd"));
    }
}
