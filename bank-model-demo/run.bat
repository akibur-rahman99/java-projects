@echo off
rem Build and run: Bank project (Project (4))
rem   run.bat          build and run
rem   run.bat build    build only (check for compile errors)
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo JDK not found. Install JDK 17 or newer and add it to PATH.
  pause
  exit /b 1
)
if not exist bin mkdir bin
javac -encoding UTF-8 -nowarn -d bin *.java Controllers\*.java Models\*.java View\*.java
if errorlevel 1 (
  echo.
  echo Compile failed.
  pause
  exit /b 1
)
if /i "%~1"=="build" (
  echo Build OK.
  exit /b 0
)
java -cp "bin;." Start