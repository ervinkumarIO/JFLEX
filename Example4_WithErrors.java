public class Example4_WithErrors {
    public static void main(String[] args) {
        // Variable Declaration with errors
        int counter = 0;
        double average = 0.0;
        char grade = 'A';
        long bigNumber = 1234567890L;
        String[] names = {"Alice", "Bob", "Charlie"};
        
        // Assignment operations with errors
        counter += 1;
        average = 85.5;
        grade = 'B';
        
        // Selection with errors
        if (average >= 90.0) {
            grade = 'A';
            System.out.println("Excellent!");
        } else if (average >= 80.0) {
            grade = 'B';
            System.out.println("Good job!");
        } else if (average >= 70.0) {
            grade = 'C';
            System.out.println("Passing");
        } else {
            grade = 'F';
            System.out.println("Needs improvement");
        }
        
        // Looping with errors
        while (counter < 3) {
            System.out.println("Processing: " + names[counter]);
            counter++;
        }
        
        // Print with errors
        System.out.println("Final grade: " + grade);
        System.out.print("Average score: ");
        System.out.println(average);
        
        // Lexical errors
        int #hash = 5;            // Invalid character #
        double 2point5 = 2.5;     // Invalid identifier starting with number
        String broken = "Unclosed string literal;  // Missing closing quote
        char multi = 'XYZ';       // Invalid char literal (too long)
        
        // More syntax errors
        if (counter > 0 {         // Missing closing parenthesis
            System.out.println("Missing parenthesis");
        }
        
        for (int i = 0; i < 5; i++) {  // Missing closing brace
            System.out.println("Missing closing brace");
        
        // Invalid operators
        int result = 5 ** 2;      // Invalid operator **
        boolean test = true &&& false;  // Invalid operator &&&
    }
}
