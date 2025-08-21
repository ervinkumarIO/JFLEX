public class Example2_NoErrors {
    public static void main(String[] args) {
        // Variable Declaration with different types
        int counter = 0;
        double average = 0.0;
        char grade = 'A';
        long bigNumber = 1234567890L;
        String[] names = {"Alice", "Bob", "Charlie"};
        
        // Assignment operations
        counter += 1;
        average = 85.5;
        grade = 'B';
        
        // Selection with multiple conditions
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
        
        // Looping with while
        while (counter < 3) {
            System.out.println("Processing: " + names[counter]);
            counter++;
        }
        
        // Print with formatting
        System.out.println("Final grade: " + grade);
        System.out.print("Average score: ");
        System.out.println(average);
    }
}
