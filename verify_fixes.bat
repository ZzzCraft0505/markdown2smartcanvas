@echo off
echo Verifying Markdown to SmartCanvas fixes...
echo.

echo [1/3] Compiling project...
call mvn clean compile
if %errorlevel% neq 0 (
    echo FAILED: Compilation error
    exit /b 1
)
echo OK: Compilation successful
echo.

echo [2/3] Running conversion...
call mvn exec:java -Dexec.mainClass="org.yx.zzzcraft.Test" > temp_output.json 2>&1
if %errorlevel% neq 0 (
    echo FAILED: Runtime error
    exit /b 1
)
echo OK: Execution successful
echo.

echo [3/3] Checking formats...
echo Checking bold (** and __)...
findstr /C:"\"bold\":true" temp_output.json >nul
if %errorlevel% neq 0 (
    echo FAILED: Bold format not found
    exit /b 1
)
echo OK: Bold format detected

echo Checking italic (* and _)...
findstr /C:"\"italic\":true" temp_output.json >nul
if %errorlevel% neq 0 (
    echo FAILED: Italic format not found
    exit /b 1
)
echo OK: Italic format detected

echo Checking strikethrough (~~)...
findstr /C:"\"strike\":true" temp_output.json >nul
if %errorlevel% neq 0 (
    echo FAILED: Strikethrough format not found
    exit /b 1
)
echo OK: Strikethrough format detected

echo Checking underline (^<u^>)...
findstr /C:"\"underLine\":true" temp_output.json >nul
if %errorlevel% neq 0 (
    echo FAILED: Underline format not found
    exit /b 1
)
echo OK: Underline format detected

echo Checking bold+italic (***...
findstr /C:"\"bold\":true" temp_output.json | findstr /C:"\"italic\":true" >nul
if %errorlevel% neq 0 (
    echo FAILED: Bold+italic format not found
    exit /b 1
)
echo OK: Bold+italic format detected

echo Checking parentId...
findstr /C:"\"parentId\"" temp_output.json >nul
if %errorlevel% neq 0 (
    echo FAILED: parentId not found
    exit /b 1
)
echo OK: parentId detected

echo.
echo ========================================
echo ALL TESTS PASSED!
echo ========================================
echo.

del temp_output.json >nul 2>&1
