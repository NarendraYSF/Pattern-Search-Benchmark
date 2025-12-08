@echo off
echo ================================================================================
echo   DEMONSTRASI TIPE DATA YANG DIPERLUAS
echo   Pattern Search Islamic Study Case
echo ================================================================================
echo.
echo Mengkompilasi file sumber yang diperluas...
javac -d bin src/models/*.java src/utils/*.java src/EnhancedDataTypesDemo.java
if %ERRORLEVEL% NEQ 0 (
    echo Kompilasi gagal!
    pause
    exit /b 1
)
echo.
echo Kompilasi berhasil!
echo.
echo Menjalankan demonstrasi...
echo ================================================================================
java -cp bin EnhancedDataTypesDemo
echo.
echo ================================================================================
echo   DEMONSTRASI SELESAI
echo ================================================================================
pause
