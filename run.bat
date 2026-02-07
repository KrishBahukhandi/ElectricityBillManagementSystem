@echo off
REM Electricity Bill Management System - Compile and Run Script for Windows

echo ========================================
echo Electricity Bill Management System
echo ========================================
echo.

REM Create bin directory if it doesn't exist
echo Creating bin directory...
if not exist bin mkdir bin

REM Create data directory if it doesn't exist
echo Creating data directory...
if not exist data mkdir data

REM Compile all Java files
echo Compiling Java files...
javac -cp lib\jfreechart-1.5.3.jar -d bin src\models\*.java src\services\*.java src\utils\*.java src\gui\*.java src\Main.java

REM Check if compilation was successful
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo.
    echo Running application...
    echo ========================================
    echo.
    
    REM Run the application
    java -cp bin;lib\jfreechart-1.5.3.jar Main
) else (
    echo Compilation failed! Please check for errors.
    pause
    exit /b 1
)
