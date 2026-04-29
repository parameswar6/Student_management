@echo off
javac -cp ".\mysql-connector-j-9.5.0.jar" src\*.java
java -cp ".\mysql-connector-j-9.5.0.jar;src" InsertStudent
pause
javac -cp ".\mysql-connector-j-9.5.0.jar" src\*DBConnection.java
