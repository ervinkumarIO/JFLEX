import java.io.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Main <input_file>");
            System.out.println("Or provide input as a string");
            
            // Test with sample Java code
            String sampleCode = 
                "public class Test {\n" +
                "    public static void main(String[] args) {\n" +
                "        int x = 10;\n" +
                "        float y = 3.14f;\n" +
                "        String message = \"Hello World\";\n" +
                "        \n" +
                "        if (x > 5) {\n" +
                "            System.out.println(message);\n" +
                "        } else {\n" +
                "            System.out.print(\"x is too small\");\n" +
                "        }\n" +
                "        \n" +
                "        for (int i = 0; i < x; i++) {\n" +
                "            System.out.println(i);\n" +
                "        }\n" +
                "    }\n" +
                "}";
            
            analyzeCode("Sample Code", sampleCode);
        } else {
            try {
                String filename = args[0];
                String code = readFile(filename);
                analyzeCode(filename, code);
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }
        }
    }
    
    public static void analyzeCode(String title, String code) {
        System.out.println("=".repeat(60));
        System.out.println("LEXICAL ANALYSIS: " + title);
        System.out.println("=".repeat(60));
        
        try {
            // Create lexer with the input string
            JavaLexer lexer = new JavaLexer(new StringReader(code));
            
            // Token analysis
            List<TokenInfo> tokens = new ArrayList<>();
            JavaLexer.Token token;
            int tokenCount = 0;
            
            System.out.println("\nTOKEN ANALYSIS:");
            System.out.println("-".repeat(60));
            System.out.printf("%-5s %-20s %-15s %-20s%n", "No.", "Token Type", "Lexeme", "Location");
            System.out.println("-".repeat(60));
            
            while ((token = lexer.nextToken()) != null && token.type != JavaLexer.EOF) {
                tokenCount++;
                String tokenType = getTokenTypeName(token.type);
                String location = "Line " + token.line + ", Col " + token.column;
                
                tokens.add(new TokenInfo(tokenCount, tokenType, token.value, location));
                
                System.out.printf("%-5d %-20s %-15s %-20s%n", 
                    tokenCount, tokenType, token.value, location);
            }
            
            // Summary
            System.out.println("\nSUMMARY:");
            System.out.println("-".repeat(60));
            System.out.println("Total tokens found: " + tokenCount);
            
            // Count by type
            Map<String, Integer> typeCount = new HashMap<>();
            for (TokenInfo t : tokens) {
                typeCount.put(t.tokenType, typeCount.getOrDefault(t.tokenType, 0) + 1);
            }
            
            System.out.println("\nToken distribution:");
            for (Map.Entry<String, Integer> entry : typeCount.entrySet()) {
                System.out.printf("  %-20s: %d%n", entry.getKey(), entry.getValue());
            }
            
            // Error analysis
            List<TokenInfo> errors = tokens.stream()
                .filter(t -> t.tokenType.equals("ERROR"))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
            
            if (!errors.isEmpty()) {
                System.out.println("\nERRORS FOUND:");
                System.out.println("-".repeat(60));
                for (TokenInfo error : errors) {
                    System.out.printf("  Error at %s: '%s'%n", error.location, error.lexeme);
                }
            } else {
                System.out.println("\nNo lexical errors found!");
            }
            
        } catch (Exception e) {
            System.err.println("Error during lexical analysis: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static String getTokenTypeName(int type) {
        switch (type) {
            case JavaLexer.VAR_DECL_KEYWORD: return "VAR_DECL_KEYWORD";
            case JavaLexer.SELECTION_KEYWORD: return "SELECTION_KEYWORD";
            case JavaLexer.LOOP_KEYWORD: return "LOOP_KEYWORD";
            case JavaLexer.PRINT_KEYWORD: return "PRINT_KEYWORD";
            case JavaLexer.ASSIGNMENT_OP: return "ASSIGNMENT_OP";
            case JavaLexer.ARITHMETIC_OP: return "ARITHMETIC_OP";
            case JavaLexer.RELATIONAL_OP: return "RELATIONAL_OP";
            case JavaLexer.LOGICAL_OP: return "LOGICAL_OP";
            case JavaLexer.BITWISE_OP: return "BITWISE_OP";
            case JavaLexer.INCREMENT_DECREMENT: return "INCREMENT_DECREMENT";
            case JavaLexer.DELIMITER: return "DELIMITER";
            case JavaLexer.INTEGER_LITERAL: return "INTEGER_LITERAL";
            case JavaLexer.FLOAT_LITERAL: return "FLOAT_LITERAL";
            case JavaLexer.STRING_LITERAL: return "STRING_LITERAL";
            case JavaLexer.CHAR_LITERAL: return "CHAR_LITERAL";
            case JavaLexer.IDENTIFIER: return "IDENTIFIER";
            case 2: return "COMMENT"; // COMMENT lexical state
            case JavaLexer.ERROR: return "ERROR";
            case JavaLexer.EOF: return "EOF";
            default: return "UNKNOWN";
        }
    }
    
    private static String readFile(String filename) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
    
    private static class TokenInfo {
        int number;
        String tokenType;
        String lexeme;
        String location;
        
        TokenInfo(int number, String tokenType, String lexeme, String location) {
            this.number = number;
            this.tokenType = tokenType;
            this.lexeme = lexeme;
            this.location = location;
        }
    }
}
