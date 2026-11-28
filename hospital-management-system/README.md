# Hospital Management System

Swing GUI for hospital staff: login/registration, then patient, doctor, nurse and management pages. Data is stored in text files under `FILE\`.

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java FILE\*.java GUI\*.java Main\*.java MainList\*.java
java -cp "bin;." Start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Hospital Management System** (or press F5).

## Login / sample data

Accounts are in `FILE\ImportantInformation.txt` (format `name;password`). For example `Arnob` / `1234`. New users can register in the app.

## What was fixed

No code change was needed. It compiled and ran as it was.

## Notes

Images are read from `Resources\` and data from `FILE\` relative to the working directory, so run from this folder.
