@echo off

javac -cp ./bin/ -d ./bin/ ./src/calculator/*.java

java -cp ./bin/ calculator.CalculatorServer