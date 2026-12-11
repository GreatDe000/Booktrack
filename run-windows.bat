@echo off
chcp 65001 > nul
cd /d "%~dp0"
echo BookTrack - запуск приложения для Windows
echo.
call gradlew.bat run
set EXIT_CODE=%ERRORLEVEL%
echo.
if not "%EXIT_CODE%"=="0" echo Не удалось запустить BookTrack. Проверьте установленную Java JDK 17 или новее.
pause
exit /b %EXIT_CODE%
