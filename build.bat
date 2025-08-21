@echo off
echo Building JFlex Lexical Analyzer...
echo.

REM Check if JFlex JAR exists
if not exist "jflex-full-1.9.1.jar" (
    echo Downloading JFlex...
    powershell -Command "Invoke-WebRequest -Uri 'https://github.com/jflex-de/jflex/releases/download/v1.9.1/jflex-full-1.9.1.jar' -OutFile 'jflex-full-1.9.1.jar'"
)

echo Generating JavaLexer.java from JavaLexer.flex...
java -jar jflex-full-1.9.1.jar JavaLexer.flex

echo Compiling Java files...
javac *.java

echo.
echo Build completed successfully!
echo.
echo To run the lexical analyzer:
echo   java Main
echo.
echo To analyze a specific file:
echo   java Main Example1_NoErrors.java
echo   java Main Example2_NoErrors.java
echo   java Main Example3_WithErrors.java
echo   java Main Example4_WithErrors.java
echo.
pause
