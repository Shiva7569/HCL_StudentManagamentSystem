# PowerShell helper to compile and run with lib jars on classpath
javac -cp ".;lib/*" MainApp.java model/*.java dao/*.java util/*.java view/*.java controller/*.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp ".;lib/*" MainApp
