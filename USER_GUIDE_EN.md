# JFlex Lexical Analyzer - User Guide

## What is this project?

This project is a **lexical analyzer** (also called a **tokenizer**) for the Java programming language. Think of it as a tool that reads Java code and breaks it down into smaller, meaningful pieces called **tokens**.

### What does it do?
- Reads Java code (from files or text)
- Identifies different parts like keywords, numbers, operators, etc.
- Reports any errors it finds
- Shows you a detailed breakdown of what it found

## Prerequisites

Before you start, make sure you have:
- **Java JDK 8 or higher** installed on your computer
- **Windows PowerShell** (for automatic downloads)
- Basic knowledge of how to use the command line

### How to check if Java is installed:
1. Open Command Prompt or PowerShell
2. Type: `java -version`
3. If you see version information, Java is installed
4. If you get an error, download and install Java from [Oracle's website](https://www.oracle.com/java/technologies/downloads/)

## Getting Started

### Step 1: Download and Setup

1. **Download the project files** (if you haven't already)
2. **Open Command Prompt or PowerShell**
3. **Navigate to the project folder:**
   ```bash
   cd C:\JFLEX
   ```

### Step 2: Build the Project

1. **Run the build script:**
   ```bash
   build.bat
   ```

2. **What happens during build:**
   - Downloads JFlex tool (if not already downloaded)
   - Generates JavaLexer.java from JavaLexer.flex
   - Compiles all Java files

3. **You should see:**
   ```
   Building JFlex Lexical Analyzer...
   Generating JavaLexer.java from JavaLexer.flex...
   Compiling Java files...
   Build completed successfully!
   ```

### Step 3: Run the Lexical Analyzer

#### Option A: Run with default sample code
```bash
java Main
```

#### Option B: Analyze a specific Java file
```bash
java Main Example1_NoErrors.java
```

## Understanding the Output

When you run the lexical analyzer, you'll see output like this:

```
============================================================
LEXICAL ANALYSIS: Example1_NoErrors.java
============================================================

TOKEN ANALYSIS:
------------------------------------------------------------
No.   Token Type           Lexeme          Location
------------------------------------------------------------
1     IDENTIFIER          public          Line 0, Col 0
2     IDENTIFIER          class           Line 0, Col 0
3     IDENTIFIER          Example1_NoErrors Line 0, Col 0
4     DELIMITER           {               Line 0, Col 0
...
```

### What each column means:

| Column | Description |
|--------|-------------|
| **No.** | Token number (1, 2, 3, etc.) |
| **Token Type** | What kind of token it is (keyword, operator, etc.) |
| **Lexeme** | The actual text found in the code |
| **Location** | Where in the file it was found (line and column) |

### Common Token Types:

| Token Type | Examples | Description |
|------------|----------|-------------|
| `IDENTIFIER` | `public`, `class`, `main`, `x` | Names of classes, methods, variables |
| `VAR_DECL_KEYWORD` | `int`, `String`, `boolean` | Variable type keywords |
| `ASSIGNMENT_OP` | `=`, `+=`, `-=` | Assignment operators |
| `INTEGER_LITERAL` | `42`, `100`, `0` | Numbers |
| `STRING_LITERAL` | `"Hello World"` | Text in quotes |
| `DELIMITER` | `{`, `}`, `(`, `)`, `;` | Punctuation marks |
| `COMMENT` | `// This is a comment` | Comments in the code |

## Example Programs Included

The project comes with several example Java files to test:

### No Error Programs:
- **Example1_NoErrors.java** - Simple program with all 5 components
- **Example2_NoErrors.java** - More complex program with different data types

### Error Programs:
- **Example3_WithErrors.java** - Contains intentional errors
- **Example4_WithErrors.java** - Different types of errors
- **SimpleErrorTest.java** - Simple error demonstration

## Testing Different Scenarios

### Test 1: Valid Java Code
```bash
java Main Example1_NoErrors.java
```
**Expected Result:** No errors found, detailed token list

### Test 2: Code with Errors
```bash
java Main SimpleErrorTest.java
```
**Expected Result:** Error messages showing what's wrong

### Test 3: Default Sample
```bash
java Main
```
**Expected Result:** Analysis of built-in sample code

## Understanding Error Messages

When the analyzer finds errors, you'll see something like:

```
ERRORS FOUND:
------------------------------------------------------------
  Error at Line 7, Col 0: '@'
  Error at Line 9, Col 0: '''
```

### Common Error Types:

| Error | What it means | Example |
|-------|---------------|---------|
| `@` | Invalid character | `int @invalid = 5;` |
| `'` | Unclosed character literal | `char c = 'AB';` |
| Numbers in identifiers | Invalid variable name | `int 123bad = 5;` |

## Creating Your Own Test Files

You can create your own Java files to test:

1. **Create a new file** (e.g., `MyTest.java`)
2. **Add some Java code** (with or without errors)
3. **Run the analyzer:**
   ```bash
   java Main MyTest.java
   ```

### Example test file:
```java
public class MyTest {
    public static void main(String[] args) {
        int x = 10;
        String message = "Hello";
        
        if (x > 5) {
            System.out.println(message);
        }
    }
}
```

## Troubleshooting

### Problem: "Build failed"
**Solution:**
1. Make sure Java is installed: `java -version`
2. Check you're in the right directory
3. Try running `build.bat` again

### Problem: "File not found"
**Solution:**
1. Make sure the file exists in the current directory
2. Check the filename spelling
3. Use the correct file extension (.java)

### Problem: "Permission denied"
**Solution:**
1. Run Command Prompt as Administrator
2. Check file permissions
3. Make sure you have write access to the directory

### Problem: "Java not found"
**Solution:**
1. Install Java JDK
2. Add Java to your system PATH
3. Restart Command Prompt after installation

## Advanced Usage

### Analyzing Multiple Files
You can analyze multiple files one by one:
```bash
java Main file1.java
java Main file2.java
java Main file3.java
```

### Understanding Token Distribution
The summary shows how many tokens of each type were found:
```
Token distribution:
  IDENTIFIER           : 15
  DELIMITER            : 12
  VAR_DECL_KEYWORD     : 4
  ASSIGNMENT_OP        : 3
```

### Line and Column Numbers
The location shows exactly where each token was found:
- **Line 0, Col 0** = First character of the file
- **Line 5, Col 10** = 10th character on line 6

## What the 5 Java Components Mean

The analyzer recognizes these 5 main components of Java:

1. **Variable Declaration** - When you declare variables like `int x;`
2. **Assignment** - When you assign values like `x = 5;`
3. **Selection** - When you use `if`, `else`, `switch` statements
4. **Looping** - When you use `for`, `while`, `do` loops
5. **Print** - When you use `System.out.println()` or `System.out.print()`

## Tips for Best Results

1. **Use simple Java code** for testing
2. **Check your file syntax** before analyzing
3. **Look at the error messages** to understand what's wrong
4. **Start with the example files** to see how it works
5. **Read the token types** to understand what was found

## Getting Help

If you encounter problems:
1. Check this user guide first
2. Look at the example files for reference
3. Make sure your Java code is syntactically correct
4. Try the simple examples before complex ones

## Summary

This lexical analyzer helps you:
- ✅ Understand how Java code is broken down into tokens
- ✅ Find syntax errors in your Java code
- ✅ Learn about different parts of Java programming
- ✅ Practice lexical analysis concepts

Remember: This is a learning tool designed to help you understand how compilers work and how Java code is processed!
