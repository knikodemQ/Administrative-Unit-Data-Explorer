@echo off
REM Build script for Administrative Unit System
REM This script compiles source code and tests to build directory

echo  Building Administrative Unit System...


REM Clean build directory

if exist build rmdir /s /q build
mkdir build

echo  Compiling source code...
javac -d build src/*.java src/model/*.java src/data/*.java src/service/*.java src/patterns/strategy/*.java src/patterns/command/*.java src/patterns/builder/*.java src/patterns/observer/*.java

if %ERRORLEVEL% NEQ 0 (
    echo  Source compilation failed!
    pause
    exit /b 1
)

echo  Compiling tests...
javac -d build -cp build Tests/*.java

if %ERRORLEVEL% NEQ 0 (
    echo  Test compilation failed!
    pause
    exit /b 1
)

echo  Compilation successful!
echo.

echo Running comprehensive test suite...
java -cp build TestRunner

echo.
echo  Running main application...
java -cp build Main

echo.
echo    Project structure:
echo    src/     - Source code (clean, no .class files)
echo    Tests/    - Test suite (28 comprehensive tests)
echo    build/   - Compiled classes
echo    csv_files/ - Data files
echo.
echo    Build complete!
pause