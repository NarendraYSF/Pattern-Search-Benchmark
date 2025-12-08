@echo off
echo ================================================================================
echo   PENGUJIAN TIPE DATA YANG DIPERLUAS
echo   Pattern Search Islamic Study Case
echo ================================================================================
echo.
echo Mengkompilasi file pengujian...
javac -d bin src/models/*.java src/TestEnhancedData.java
if %ERRORLEVEL% NEQ 0 (
    echo Kompilasi gagal!
    pause
    exit /b 1
)
echo.
echo Kompilasi berhasil!
echo.
echo Menjalankan pengujian...
echo ================================================================================
java -cp bin TestEnhancedData
echo.
echo ================================================================================
echo   PENGUJIAN SELESAI
echo ================================================================================
pause
