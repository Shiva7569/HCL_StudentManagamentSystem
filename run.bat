@echo off
REM Compile and run with lib jars on classpath
javac -cp ".;lib\*" MainApp.java model\*.java dao\*.java util\*.java view\*.java controller\*.java
if %ERRORLEVEL% neq 0 exit /b %ERRORLEVEL%
java -cp ".;lib\*" MainApp
