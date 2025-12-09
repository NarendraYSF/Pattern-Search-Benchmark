#!/bin/bash

echo "================================================"
echo "Running JavaFX GUI - Islamic Study Case"
echo "================================================"
echo ""

# Copy CSS file to bin directory if not already there
mkdir -p bin/gui
cp src/gui/style.css bin/gui/style.css 2>/dev/null

# Run with basic JavaFX (works with Oracle JDK)
java -Dfile.encoding=UTF-8 -cp bin gui.QuranSearchGUI

# If JavaFX is not in your JDK, uncomment and modify this line:
# JAVAFX_PATH="/path/to/javafx-sdk/lib"
# java -Dfile.encoding=UTF-8 --module-path "$JAVAFX_PATH" --add-modules javafx.controls -cp bin gui.QuranSearchGUI

if [ $? -ne 0 ]; then
    echo ""
    echo "================================================"
    echo "❌ Error running the application!"
    echo "================================================"
    echo ""
    echo "If you see JavaFX errors:"
    echo "1. Make sure you compiled with ./compile-gui.sh first"
    echo "2. Install JavaFX SDK from https://openjfx.io/"
    echo "3. Edit run-gui.sh and set JAVAFX_PATH"
    echo "================================================"
fi







