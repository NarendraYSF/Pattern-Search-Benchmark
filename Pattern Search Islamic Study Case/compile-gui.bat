@echo off
echo ================================================
echo Compiling JavaFX GUI - Islamic Study Case
echo ================================================

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files including GUI
echo.
echo Compiling...

REM Note: If you get errors about JavaFX modules not found:
REM Option 1: Use a JDK that includes JavaFX (Oracle JDK)
REM Option 2: Download JavaFX SDK from https://openjfx.io/ and add to path
REM Option 3: Use module path (see below example)

REM Basic compilation (works with Oracle JDK or if JavaFX is in classpath)
javac -d bin -encoding UTF-8 src\models\*.java src\algorithms\*.java src\analytics\*.java src\utils\*.java src\services\*.java src\gui\*.java src\*.java

REM If JavaFX is not found, uncomment and modify this line with your JavaFX SDK path:
REM set JAVAFX_PATH=C:\path\to\javafx-sdk\lib
REM javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml -d bin -encoding UTF-8 src\models\*.java src\algorithms\*.java src\analytics\*.java src\utils\*.java src\services\*.java src\gui\*.java src\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================================
    echo ✅ Compilation successful!
    echo ================================================
    echo.
    echo To run the JavaFX GUI application:
    echo   run-gui.bat
    echo.
    echo To run the console application:
    echo   java -cp bin Main
    echo.
) else (
    echo.
    echo ================================================
    echo ❌ Compilation failed!
    echo ================================================
    echo.
    echo If you see "package javafx does not exist" errors:
    echo 1. Install JavaFX SDK from https://openjfx.io/
    echo 2. Or use Oracle JDK which includes JavaFX
    echo 3. Or use OpenJDK with OpenJFX
    echo.
    echo After installing JavaFX, edit compile-gui.bat and set JAVAFX_PATH
    echo ================================================
)

pause







