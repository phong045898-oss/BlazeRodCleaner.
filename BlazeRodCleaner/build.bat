@echo off
where gradle >nul 2>nul
if errorlevel 1 (
  echo ERROR: Gradle was not found. Install Gradle 9.2 or newer and reopen this window.
  exit /b 1
)
gradle build
if errorlevel 1 exit /b %errorlevel%
echo.
echo Build complete: build\libs\blaze-rod-cleaner-1.0.0.jar
