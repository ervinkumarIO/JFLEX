public class SimpleErrorTest {
    public static void main(String[] args) {
        // Valid code
        int x = 10;
        String message = "Hello";
        
        // Lexical errors
        int @invalid = 5;        // Invalid character @
        float 123bad = 3.14f;    // Invalid identifier starting with number
        char multi = 'AB';       // Invalid char literal (too long)
        
        // More valid code
        if (x > 5) {
            System.out.println("Valid code");
        }
    }
}
