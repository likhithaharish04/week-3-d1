public class EmailValidation {

    public static boolean isValidEmail(String email) {

        // Rule 1: No spaces
        if (email.contains(" ")) {
            return false;
        }

        // Rule 2: Exactly one '@'
        int atIndex = email.indexOf('@');
        if (atIndex == -1 || atIndex != email.lastIndexOf('@')) {
            return false;
        }

        // Rule 3: At least one character before '@'
        if (atIndex == 0) {
            return false;
        }

        // Rule 4: Must contain at least one '.'
        if (!email.contains(".")) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(isValidEmail("test@gmail.com") ? "Valid" : "Invalid");
        System.out.println(isValidEmail("@gmail.com") ? "Valid" : "Invalid");
        System.out.println(isValidEmail("test gmail.com") ? "Valid" : "Invalid");
        System.out.println(isValidEmail("test@@gmail.com") ? "Valid" : "Invalid");
    }
}
