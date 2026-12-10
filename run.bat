@echo off
echo ===================================================
echo   Aurelius College Portal - Full Stack Starter
echo ===================================================
echo.
echo 1. Opening Frontend Web Application in default browser...
start "" "..\aurelius-college-portal\index.html"
echo.
echo 2. If Maven is installed, starting Spring Boot Backend on Port 9090...
where mvn >nul 2>nul
if %ERRORLEVEL% equ 0 (
    echo Maven found! Starting Spring Boot...
    mvn spring-boot:run
) else (
    echo Note: Maven is not in system PATH.
    echo The Frontend UI is already open and fully functional in your browser!
    echo To run the Java backend API, install Maven or add it to PATH.
)
pause
