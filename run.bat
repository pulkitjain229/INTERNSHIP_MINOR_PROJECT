@echo off
cd /d "%~dp0"

echo Compiling Java files...
javac *.java

if errorlevel 1 (
    echo.
    echo Compilation failed. Check the error shown above.
    pause
    exit /b 1
)

echo.
echo Starting Library Management System...
java -cp ".;mysql-connector-j-9.3.0.jar" Main

echo.
pause
