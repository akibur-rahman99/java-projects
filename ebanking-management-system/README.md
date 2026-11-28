# EBanking Management System

Swing GUI banking app with Admin, Employee and Customer roles: accounts, deposit, withdraw, transfer, ATMs, profile/password change. Data lives in `controllers\data\*.txt`.

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java controllers\*.java models\*.java views\*.java
java -cp "bin;." Start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run EBanking Management System** (or press F5).

## Login / sample data

Users are in `controllers\data\users.txt` (`id,role,name,password`). Examples: admin `A-1`, employee `E-1`, customer `C-1`; sample password `1234`.

## What was fixed

No code change was needed. It compiled and ran as it was.

## Notes

Data files are read with the relative path `controllers/data/...`, so run from this folder.
