# Student Management System

Swing GUI with a welcome page, login, student registration and a list of registered students (kept in memory only).

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java
java -cp "bin;." start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Student Management System** (or press F5).

## Login / sample data

Default user `admin` / `1234` (set in `StudentManagementSystem.java`).

## What was fixed

(1) `WelcomePage` and `LoginFrame` loaded images from `E:\JAVA XP\Project 2\...` (old PC path), so the background and logo never showed. Changed to relative names. (2) `RegistrationFrame` threw an uncaught `NumberFormatException` when the age was not a number (nothing happened on screen). It now shows a message instead.

## Notes

Run from this folder so `AIUB.png` and `BG 2.jpg` are found. The entry class is called `start` (lower case).
