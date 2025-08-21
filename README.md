# JFlex Lexical Analyzer for Java Programming Language

This project implements a lexical analyzer using JFlex to recognize and tokenize Java programming language components.

## Project Overview

The lexical analyzer recognizes the following 5 main components of Java programming language:

1. **Variable Declaration** - Keywords like `int`, `float`, `double`, `char`, `String`, `boolean`, `long`, `short`, `byte`
2. **Assignment** - Assignment operators like `=`, `+=`, `-=`, `*=`, `/=`, `%=`, etc.
3. **Selection (if-else)** - Control flow keywords like `if`, `else`, `switch`, `case`, `default`
4. **Looping (For)** - Loop keywords like `for`, `while`, `do`, `break`, `continue`
5. **Print** - Print statements like `System.out.println`, `System.out.print`

## Files Description

### Core Files
- `JavaLexer.flex` - JFlex lexical specification file containing regular expressions for token recognition
- `Main.java` - Main program that uses the generated lexer to analyze Java code
- `build.bat` - Windows batch script to build and run the project

### Example Programs
- `Example1_NoErrors.java` - Java program with no lexical errors
- `Example2_NoErrors.java` - Another Java program with no lexical errors
- `Example3_WithErrors.java` - Java program with intentional lexical errors
- `Example4_WithErrors.java` - Another Java program with different lexical errors

## Token Types Recognized

The lexer recognizes the following token types:

1. **VAR_DECL_KEYWORD** - Variable declaration keywords
2. **SELECTION_KEYWORD** - Selection/control flow keywords
3. **LOOP_KEYWORD** - Loop keywords
4. **PRINT_KEYWORD** - Print statement keywords
5. **ASSIGNMENT_OP** - Assignment operators
6. **ARITHMETIC_OP** - Arithmetic operators (+, -, *, /, %)
7. **RELATIONAL_OP** - Relational operators (==, !=, <, <=, >, >=)
8. **LOGICAL_OP** - Logical operators (&&, ||, !)
9. **BITWISE_OP** - Bitwise operators (&, |, ^, ~, <<, >>, >>>)
10. **INCREMENT_DECREMENT** - Increment/decrement operators (++, --)
11. **DELIMITER** - Delimiters ((, ), {, }, [, ], ;, ,, .)
12. **INTEGER_LITERAL** - Integer literals
13. **FLOAT_LITERAL** - Floating-point literals
14. **STRING_LITERAL** - String literals
15. **CHAR_LITERAL** - Character literals
16. **IDENTIFIER** - Identifiers (variable names, etc.)
17. **COMMENT** - Comments (// and /* */)
18. **ERROR** - Lexical errors

## How to Build and Run

### Prerequisites
- Java JDK 8 or higher
- Windows PowerShell (for automatic JFlex download)

### Building the Project

1. **Automatic Build (Recommended)**
   ```bash
   build.bat
   ```

2. **Manual Build**
   ```bash
   # Download JFlex (if not already downloaded)
   powershell -Command "Invoke-WebRequest -Uri 'https://github.com/jflex-de/jflex/releases/download/v1.9.1/jflex-full-1.9.1.jar' -OutFile 'jflex-full-1.9.1.jar'"
   
   # Generate JavaLexer.java from JavaLexer.flex
   java -jar jflex-full-1.9.1.jar JavaLexer.flex
   
   # Compile all Java files
   javac *.java
   ```

### Running the Lexical Analyzer

1. **Run with default sample code**
   ```bash
   java Main
   ```

2. **Analyze a specific Java file**
   ```bash
   java Main Example1_NoErrors.java
   java Main Example2_NoErrors.java
   java Main Example3_WithErrors.java
   java Main Example4_WithErrors.java
   ```

## Output Format

The lexical analyzer produces detailed output including:

1. **Token Analysis Table** - Shows each token with:
   - Token number
   - Token type
   - Lexeme (actual text)
   - Location (line and column)

2. **Summary Statistics** - Shows:
   - Total number of tokens
   - Distribution of token types

3. **Error Analysis** - Lists any lexical errors found with their locations

## Example Output

```
============================================================
LEXICAL ANALYSIS: Example1_NoErrors.java
============================================================

TOKEN ANALYSIS:
------------------------------------------------------------
No.   Token Type           Lexeme          Location
------------------------------------------------------------
1     IDENTIFIER          public          Line 1, Col 1
2     IDENTIFIER          class           Line 1, Col 8
3     IDENTIFIER          Example1_NoErrors Line 1, Col 14
4     DELIMITER           {               Line 1, Col 30
5     IDENTIFIER          public          Line 2, Col 5
...

SUMMARY:
------------------------------------------------------------
Total tokens found: 45

Token distribution:
  IDENTIFIER           : 15
  DELIMITER            : 12
  VAR_DECL_KEYWORD     : 4
  ASSIGNMENT_OP        : 3
  ...
```

## Error Detection

The lexical analyzer can detect various types of lexical errors:

1. **Invalid characters** - Characters not recognized by any token pattern
2. **Invalid identifiers** - Identifiers starting with numbers or containing invalid characters
3. **Unclosed strings** - String literals without closing quotes
4. **Invalid char literals** - Character literals with multiple characters
5. **Invalid operators** - Operators not recognized by the lexer

## Project Structure

```
JFLEX/
├── JavaLexer.flex          # JFlex lexical specification
├── Main.java               # Main program
├── build.bat               # Build script
├── README.md               # This file
├── Example1_NoErrors.java  # Example program (no errors)
├── Example2_NoErrors.java  # Example program (no errors)
├── Example3_WithErrors.java # Example program (with errors)
├── Example4_WithErrors.java # Example program (with errors)
├── JavaLexer.java          # Generated by JFlex
└── jflex-full-1.9.1.jar    # JFlex tool (downloaded automatically)
```

## Technical Details

- **JFlex Version**: 1.9.1
- **Java Version**: Compatible with Java 8+
- **Regular Expressions**: Used for pattern matching in the lexical specification
- **Token Classification**: Comprehensive classification of Java language elements
- **Error Handling**: Robust error detection and reporting

## Learning Objectives

This project demonstrates:

1. **Lexical Analysis** - Understanding how compilers break source code into tokens
2. **Regular Expressions** - Using regex patterns to recognize language elements
3. **JFlex Usage** - Working with JFlex to generate lexical analyzers
4. **Java Language Components** - Understanding the lexical structure of Java
5. **Error Detection** - Identifying and reporting lexical errors in source code
