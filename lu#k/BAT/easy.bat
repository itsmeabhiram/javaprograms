@echo off

:a

cls

if "%~1" == "(1) To Open Notepad" goto :note
if "%~2" == "(2) To Excute Java Program" goto :java
if "%~3" == "(3) To Combile Java Program" goto :javacom
if "%~4" == "(4) Exit" goto :exiit

:note
cls
start notepad
pause
goto a

:java
cls
cd/jdk1.6/bin

set /p pro = Please Enter ur Progam Class name Without .java
cls

javac %pro%.java
pause

java %pro%

cls
goto a


:javacom
cls
cd/jdk1.6/bin

set /p pro = Please Enter ur Progam Class name Without .java
cls

javac %pro%.java
pause


cls
goto a

:exiit
cls
echo This Program is going to exit Thank You!!
timeout 5
exit
