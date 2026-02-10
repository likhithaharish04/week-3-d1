public class StringPerformance {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        String s = "";
        for (int i = 1; i <= 50000; i++) {
            s = s + i;
        }

        long end = System.currentTimeMillis();

        System.out.println("String Time: " + (end - start) + " ms");
    }
}
