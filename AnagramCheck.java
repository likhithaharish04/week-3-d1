public class AnagramCheck {

    public static boolean isAnagram(String s1, String s2) {

        // Remove spaces and convert to lowercase
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        // If lengths differ → not anagram
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        // Count characters from first string
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        // Subtract characters using second string
        for (int i = 0; i < s2.length(); i++) {
            freq[s2.charAt(i) - 'a']--;
        }

        // Check if all values are zero
        for (int count : freq) {
            if (count != 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(isAnagram("listen", "silent") 
                ? "Anagram" : "Not Anagram");

        System.out.println(isAnagram("Dormitory", "Dirty room") 
                ? "Anagram" : "Not Anagram");
    }
}
