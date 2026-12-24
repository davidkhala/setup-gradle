package example;

public class Hello {
    public static void main(String[] args) {
        int feature = Runtime.version().feature();
        System.out.println("Java feature version: " + feature);
        if (args.length > 0) {
            int expected = Integer.parseInt(args[0]);
            if (feature != expected) {
                throw new IllegalStateException("Expected Java " + expected + " but got " + feature);
            }
        }
    }
}
