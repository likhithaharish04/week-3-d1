public class LongestWord {

    public static void findLongestWord(String s) {

        String[] words = s.split(" ");
        String longestWord = "";
        int maxLength = 0;

        for (String word : words) {
            if (word.length() > maxLength) {
                longestWord = word;
                maxLength = word.length();
            }
        }

        System.out.println("Longest word: " + longestWord);
        System.out.println("Length: " + maxLength);
    }

    public static void main(String[] args) {
        String input = "Java is extremely powerful";
        findLongestWord(input);
    }
}
