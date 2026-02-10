public class PalindromeCheck {

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip spaces from left
            while (left < right && s.charAt(left) == ' ') {
                left++;
            }

            // Skip spaces from right
            while (left < right && s.charAt(right) == ' ') {
                right--;
            }

            // Compare characters ignoring case
            if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Madam") ? "Palindrome" : "Not Palindrome");
        System.out.println(isPalindrome("Was it a car or a cat I saw") ? "Palindrome" : "Not Palindrome");
    }
}
