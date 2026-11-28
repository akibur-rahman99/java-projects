# Restaurant Management System (RMS)

Swing GUI for a restaurant: home page, registration and login, food menu, food prices, location, order form, payment and password change.

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java
java -cp "bin;." Start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Restaurant Management System (RMS)** (or press F5).

## Login / sample data

Register a new account in the app, or use an existing one from `data\data.txt` (for example user `abcd` / password `1234`).

## What was fixed

No code change was needed. It compiled and ran as it was.

## Notes

Resources (`image\`) are loaded from the class path and data files (`data\`) from the working directory, so always run from this folder (run.bat and the VS Code launch config already do this).
