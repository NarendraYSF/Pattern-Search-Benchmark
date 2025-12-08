@echo off
echo ================================================================================
echo   BUILD QURAN SEARCH WEB APPLICATION
echo   Pattern Search Islamic Study Case - Versi 2.0
echo ================================================================================
echo.
echo Mem-build aplikasi...
echo.
mvn clean package -DskipTests
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================================================================
    echo   BUILD BERHASIL!
    echo ================================================================================
    echo.
    echo JAR file tersedia di: target\quran-search-web-2.0.0.jar
    echo.
    echo Untuk menjalankan:
    echo   java -jar target\quran-search-web-2.0.0.jar
    echo.
    echo Atau gunakan:
    echo   run-web.bat
    echo.
) else (
    echo.
    echo ================================================================================
    echo   BUILD GAGAL!
    echo ================================================================================
    echo.
    echo Silakan check error di atas
    echo.
)
pause
