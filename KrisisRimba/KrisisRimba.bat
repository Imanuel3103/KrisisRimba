@echo off
setlocal
cd /d "%~dp0"
cls

where javac >nul 2>&1
if errorlevel 1 (
    if not exist "bin\KrisisRimbaCLI.class" (
        echo JDK ^(javac^) tidak ditemukan dan file bin\KrisisRimbaCLI.class belum tersedia.
        echo Silakan install JDK terlebih dahulu.
        pause
        exit /b 1
    )
) else (
    echo Meng-compile KrisisRimbaCLI...
    if not exist "bin" mkdir "bin"
    javac -d bin -sourcepath src src\KrisisRimbaCLI.java
    if errorlevel 1 (
        echo.
        echo Compile gagal!
        pause
        exit /b 1
    )
    cls
)

where java >nul 2>&1
if errorlevel 1 (
    echo Java ^(JRE/JDK^) tidak ditemukan di PATH. Silakan install Java terlebih dahulu.
    pause
    exit /b 1
)

java -cp bin KrisisRimbaCLI

echo.
pause
