#!/bin/bash

echo "================================================"
echo "Compiling Java Project - Islamic Study Case"
echo "================================================"

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo ""
echo "Compiling..."
javac -d bin -encoding UTF-8 src/models/*.java src/algorithms/*.java src/utils/*.java src/services/*.java src/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "================================================"
    echo "✅ Compilation successful!"
    echo "================================================"
    echo ""
    echo "To run the main application:"
    echo "  java -cp bin Main"
    echo ""
    echo "To run the test suite:"
    echo "  java -cp bin TestAlgorithms"
    echo ""
else
    echo ""
    echo "================================================"
    echo "❌ Compilation failed! Please check the errors above."
    echo "================================================"
fi

