# Skill Swap Network (oopproject)

Swing GUI where users sign up, log in, pick a skill, upgrade or trade a skill, and get a payment receipt.

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java aiub\*.java
java -cp "bin;." Start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Skill Swap Network (oopproject)** (or press F5).

## Login / sample data

Demo user hard-coded in `aiub\Form3.java`: `testuser` / `testpassword`. Sign-ups are appended to `userData.txt` (the login form only knows users created in the current run).

## What was fixed

All 10 background images were loaded from `E:\JAVA programing\OOPProject\...`, a path that only existed on the author's old PC, so every window was blank with white text on grey. Changed them to relative file names (the images are in this folder).

## Notes

Run from this folder because the images and `userData.txt` are read relative to the working directory.
