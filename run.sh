#!/bin/bash

# Electricity Bill Management System - Compile and Run Script

echo "========================================"
echo "Electricity Bill Management System"
echo "========================================"
echo ""

# Create bin directory if it doesn't exist
echo "Creating bin directory..."
mkdir -p bin

# Create data directory if it doesn't exist
echo "Creating data directory..."
mkdir -p data

# Compile all Java files
echo "Compiling Java files..."
javac -cp lib/jfreechart-1.5.3.jar -d bin src/models/*.java src/services/*.java src/utils/*.java src/gui/*.java src/Main.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "Running application..."
    echo "========================================"
    echo ""
    
    # Run the application
    java -cp bin:lib/jfreechart-1.5.3.jar Main
else
    echo "Compilation failed! Please check for errors."
    exit 1
fi
