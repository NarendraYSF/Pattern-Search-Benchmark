@echo off
echo ================================================
echo Running JavaFX GUI - Islamic Study Case
echo ================================================
echo.

REM Copy CSS file to bin directory if not already there
if not exist "bin\gui" mkdir bin\gui
copy src\gui\style.css bin\gui\style.css >nul 2>&1

REM Run with basic JavaFX (works with Oracle JDK)
java -Dfile.encoding=UTF-8 -cp bin gui.QuranSearchGUI

REM If JavaFX is not in your JDK, uncomment and modify this line:
REM set JAVAFX_PATH=C:\path\to\javafx-sdk\lib
REM java -Dfile.encoding=UTF-8 --module-path "%JAVAFX_PATH%" --add-modules javafx.controls -cp bin gui.QuranSearchGUI

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ================================================
    echo ❌ Error running the application!
    echo ================================================
    echo.
    echo If you see JavaFX errors:
    echo 1. Make sure you compiled with compile-gui.bat first
    echo 2. Install JavaFX SDK from https://openjfx.io/
    echo 3. Edit run-gui.bat and set JAVAFX_PATH
    echo ================================================
)

pause







