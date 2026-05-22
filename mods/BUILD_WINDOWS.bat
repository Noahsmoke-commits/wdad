@echo off
echo ============================================
echo  ReachTweaker - Automatischer Build
echo ============================================
echo.

java -version >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo FEHLER: Kein Java gefunden!
    echo Installiere Java von: https://adoptium.net
    pause
    exit /b 1
)

echo Java gefunden. Pruefe Gradle...

set GRADLE_VERSION=8.13
set GRADLE_DIST_DIR=%USERPROFILE%\.gradle\wrapper\dists\gradle-%GRADLE_VERSION%-bin
set GRADLE_EXE=%GRADLE_DIST_DIR%\gradle-%GRADLE_VERSION%\bin\gradle.bat
set GRADLE_ZIP=%TEMP%\gradle-%GRADLE_VERSION%-bin.zip

if not exist "%GRADLE_EXE%" (
    echo Lade Gradle %GRADLE_VERSION% herunter...
    if not exist "%GRADLE_DIST_DIR%" mkdir "%GRADLE_DIST_DIR%"
    powershell -Command "Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile '%GRADLE_ZIP%'"
    if %ERRORLEVEL% neq 0 (
        echo FEHLER: Download fehlgeschlagen!
        pause
        exit /b 1
    )
    echo Entpacke Gradle...
    powershell -Command "Expand-Archive -Path '%GRADLE_ZIP%' -DestinationPath '%GRADLE_DIST_DIR%' -Force"
    del "%GRADLE_ZIP%"
)

echo Starte Build...
echo (Gradle laedt beim ersten Mal Java 21 automatisch herunter ~180MB)
echo.

:: JAVA_HOME leeren damit Gradle seine eigene Toolchain benutzt
set JAVA_HOME=
call "%GRADLE_EXE%" build --no-daemon

if %ERRORLEVEL% neq 0 (
    echo.
    echo FEHLER beim Bauen!
    pause
    exit /b 1
)

echo.
echo Fertig! Mod liegt unter:
echo   build\libs\reachmod-1.0.0.jar
echo.
pause
