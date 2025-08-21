public class Example1_NoErrors {
    public static void main(String[] args) {
        // Variable Declaration
        int number = 42;
        float pi = 3.14159f;
        String message = "Hello World";
        boolean flag = true;
        
        // Assignment
        number = 100;
        pi = 3.14f;
        message = "Updated message";
        
        // Selection (if-else)
        if (number > 50) {
            System.out.println("Number is greater than 50");
        } else {
            System.out.println("Number is less than or equal to 50");
        }
        
        // Looping (For)
        for (int i = 0; i < 5; i++) {
            System.out.println("Loop iteration: " + i);
        }
        
        // Print statements
        System.out.println("Final number: " + number);
        System.out.print("Pi value: ");
        System.out.println(pi);
    }
}
