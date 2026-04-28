@echo off
setlocal

set MAVEN_VERSION=3.9.9
set MAVEN_DIR=.maven
set MAVEN_URL=https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip

echo =========================================
echo   Tic-Tac-Toe Pro - Startup Script
echo =========================================

echo.
echo [1/3] Checking for Apache Maven...
if not exist "%MAVEN_DIR%\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd" (
    echo Downloading portable Maven %MAVEN_VERSION%...
    if not exist "%MAVEN_DIR%" mkdir "%MAVEN_DIR%"
    powershell -Command "Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%MAVEN_DIR%\maven.zip'"
    
    echo Extracting Maven...
    powershell -Command "Expand-Archive -Path '%MAVEN_DIR%\maven.zip' -DestinationPath '%MAVEN_DIR%' -Force"
    del "%MAVEN_DIR%\maven.zip"
    echo Maven downloaded and extracted successfully.
) else (
    echo Portable Maven found.
)

echo.
echo [2/3] Initializing MySQL Database...
echo Attempting to execute schema.sql using default credentials (root/root)...
mysql -u root -proot < schema.sql 2>nul
if %errorlevel% neq 0 (
    echo Warning: Could not connect to MySQL automatically.
    echo If your credentials are not root/root, please execute schema.sql manually.
) else (
    echo Database 'tictactoe_db' is ready!
)

echo.
echo [3/3] Compiling and Launching Application...
echo Please wait, this might take a minute to download JavaFX dependencies the first time...
call "%MAVEN_DIR%\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd" clean javafx:run

echo.
echo Thank you for playing!
endlocal
pause
