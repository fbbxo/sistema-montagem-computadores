@echo off
REM Compila e executa o sistema. Uso: executar.bat  ou  executar.bat --todos
chcp 65001 > nul
cd /d "%~dp0"
if exist bin rmdir /s /q bin
javac -encoding UTF-8 -d bin -sourcepath src src\br\edu\ifto\montagem\app\Main.java
java -Dstdout.encoding=UTF-8 -cp bin br.edu.ifto.montagem.app.Main %*
