@echo off

cls
echo          (1) To Open Notepad
echo          (2) To Excute Java Program
echo          (3) To Combile Java Program
echo          (4) Exit

set /p opt = 
if "opt==1" goto note
if "opt==2" goto java
if "opt==3" goto javacom
if "opt==4" goto exiit

:note 
echo 1
pause
