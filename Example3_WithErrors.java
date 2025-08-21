public class Example3_WithErrors {
    public static void main(String[] args) {
        // Variable Declaration with errors
        int number = 42;
        float pi = 3.14159f;
        String message = "Hello World";
        boolean flag = true;
        
        // Assignment with errors
        number = 100;
        pi = 3.14f;
        message = "Updated message";
        
        // Selection with errors
        if (number > 50) {
            System.out.println("Number is greater than 50");
        } else {
            System.out.println("Number is less than or equal to 50");
        }
        
        // Looping with errors
        for (int i = 0; i < 5; i++) {
            System.out.println("Loop iteration: " + i);
        }
        
        // Print statements with errors
        System.out.println("Final number: " + number);
        System.out.print("Pi value: ");
        System.out.println(pi);
        
        // Lexical errors below
        int @invalid = 10;        // Invalid character @
        float 123invalid = 3.14f; // Invalid identifier starting with number
        String unclosed = "Hello;  // Unclosed string
        char invalid_char = 'AB';  // Invalid char literal (too long)
        
        // More errors
        if (number > 50) {         // Missing closing brace
            System.out.println("Missing closing brace");
        
        for (int i = 0; i < 5; i++ {  // Missing closing parenthesis
            System.out.println("Missing parenthesis");
        }
    }
}
