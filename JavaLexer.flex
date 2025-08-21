import java.io.*;

%%

%class JavaLexer
%function nextToken
%type Token
%line
%char

%{
    private int comment_count = 0;
    private StringBuffer string = new StringBuffer();
    
    public static class Token {
        public final int type;
        public final String value;
        public final int line;
        public final int column;
        
        public Token(int type, String value, int line, int column) {
            this.type = type;
            this.value = value;
            this.line = line;
            this.column = column;
        }
        
        @Override
        public String toString() {
            return String.format("Token{type=%d, value='%s', line=%d, column=%d}", 
                               type, value, line, column);
        }
    }
    
    // Token types
    public static final int EOF = 0;
    public static final int ERROR = 1;
    public static final int COMMENT = 2;
    public static final int VAR_DECL_KEYWORD = 3;
    public static final int SELECTION_KEYWORD = 4;
    public static final int LOOP_KEYWORD = 5;
    public static final int PRINT_KEYWORD = 6;
    public static final int ASSIGNMENT_OP = 7;
    public static final int ARITHMETIC_OP = 8;
    public static final int RELATIONAL_OP = 9;
    public static final int LOGICAL_OP = 10;
    public static final int BITWISE_OP = 11;
    public static final int INCREMENT_DECREMENT = 12;
    public static final int DELIMITER = 13;
    public static final int INTEGER_LITERAL = 14;
    public static final int FLOAT_LITERAL = 15;
    public static final int STRING_LITERAL = 16;
    public static final int CHAR_LITERAL = 17;
    public static final int IDENTIFIER = 18;
%}

/* Lexical states */
%state COMMENT
%state STRING

/* White space */
WHITE_SPACE = [ \t\f\r\n]

/* Comments */
COMMENT = "//" [^\r\n]*

/* Identifiers */
IDENTIFIER = [a-zA-Z_][a-zA-Z0-9_]*

/* Literals */
INTEGER_LITERAL = [0-9]+
FLOAT_LITERAL = [0-9]+ "." [0-9]* | "." [0-9]+
CHAR_LITERAL = \' [^\'] \'

/* Keywords for Variable Declaration */
VAR_DECL_KEYWORDS = "int"|"float"|"double"|"char"|"String"|"boolean"|"long"|"short"|"byte"

/* Keywords for Selection (if-else) */
SELECTION_KEYWORDS = "if"|"else"|"switch"|"case"|"default"

/* Keywords for Looping (For) */
LOOP_KEYWORDS = "for"|"while"|"do"|"break"|"continue"

/* Keywords for Print */
PRINT_KEYWORDS = "System.out.println"|"System.out.print"

/* Operators */
ASSIGNMENT_OP = "="|"+="|"-="|"*="|"/="|"%="|"<<="|">>="|">>>="|"&="|"^="|"|="
ARITHMETIC_OP = "+"|"-"|"*"|"/"|"%"
RELATIONAL_OP = "=="|"!="|"<"|"<="|">"|">="
LOGICAL_OP = "&&"|"||"|"!"
BITWISE_OP = "&"|"|"|"^"|"~"|"<<"|">>"|">>>"
INCREMENT_DECREMENT = "++"|"--"

/* Delimiters */
DELIMITERS = "("|")"|"{"|"}"|"["|"]"|";"|","|"."

%%

<YYINITIAL> {
    /* Comments */
    {COMMENT}                    { return new Token(COMMENT, yytext(), yyline, yycolumn); }
    "/*"                         { yybegin(COMMENT); comment_count++; }
    
    /* Keywords for Variable Declaration */
    {VAR_DECL_KEYWORDS}          { return new Token(VAR_DECL_KEYWORD, yytext(), yyline, yycolumn); }
    
    /* Keywords for Selection */
    {SELECTION_KEYWORDS}         { return new Token(SELECTION_KEYWORD, yytext(), yyline, yycolumn); }
    
    /* Keywords for Looping */
    {LOOP_KEYWORDS}              { return new Token(LOOP_KEYWORD, yytext(), yyline, yycolumn); }
    
    /* Keywords for Print */
    {PRINT_KEYWORDS}             { return new Token(PRINT_KEYWORD, yytext(), yyline, yycolumn); }
    
    /* Assignment Operators */
    {ASSIGNMENT_OP}              { return new Token(ASSIGNMENT_OP, yytext(), yyline, yycolumn); }
    
    /* Arithmetic Operators */
    {ARITHMETIC_OP}              { return new Token(ARITHMETIC_OP, yytext(), yyline, yycolumn); }
    
    /* Relational Operators */
    {RELATIONAL_OP}              { return new Token(RELATIONAL_OP, yytext(), yyline, yycolumn); }
    
    /* Logical Operators */
    {LOGICAL_OP}                 { return new Token(LOGICAL_OP, yytext(), yyline, yycolumn); }
    
    /* Bitwise Operators */
    {BITWISE_OP}                 { return new Token(BITWISE_OP, yytext(), yyline, yycolumn); }
    
    /* Increment/Decrement */
    {INCREMENT_DECREMENT}        { return new Token(INCREMENT_DECREMENT, yytext(), yyline, yycolumn); }
    
    /* Delimiters */
    {DELIMITERS}                 { return new Token(DELIMITER, yytext(), yyline, yycolumn); }
    
    /* Literals */
    {INTEGER_LITERAL}            { return new Token(INTEGER_LITERAL, yytext(), yyline, yycolumn); }
    {FLOAT_LITERAL}              { return new Token(FLOAT_LITERAL, yytext(), yyline, yycolumn); }
    \"                          { string.setLength(0); yybegin(STRING); }
    {CHAR_LITERAL}               { return new Token(CHAR_LITERAL, yytext(), yyline, yycolumn); }
    
    /* Identifiers */
    {IDENTIFIER}                 { return new Token(IDENTIFIER, yytext(), yyline, yycolumn); }
    
    /* White space */
    {WHITE_SPACE}                { /* ignore */ }
    
    /* Error */
    .                           { return new Token(ERROR, yytext(), yyline, yycolumn); }
}

<COMMENT> {
    "/*"                         { comment_count++; }
    "*/"                         { comment_count--; if (comment_count == 0) yybegin(YYINITIAL); }
    [^*\n]+                      { /* ignore */ }
    "*"                          { /* ignore */ }
    \n                          { /* ignore */ }
}

<STRING> {
    \"                          { yybegin(YYINITIAL); return new Token(STRING_LITERAL, string.toString(), yyline, yycolumn); }
    [^\n\r\"\\]+                 { string.append(yytext()); }
    \\t                          { string.append('\t'); }
    \\n                          { string.append('\n'); }
    \\r                          { string.append('\r'); }
    \\\"                         { string.append('\"'); }
    \\                          { string.append('\\'); }
}

<<EOF>>                         { return new Token(EOF, "EOF", yyline, yycolumn); }
