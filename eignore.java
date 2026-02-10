class eignore {
    public static void main(String[] args) {
        String a = "java";
        String b = "JAVA";
        System.out.println(a.equalsIgnoreCase(b)); // false, different references
    }
}