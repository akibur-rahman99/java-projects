# Bank project (Project (4))

Console + Swing demo of a small bank model (User, Admin, Employee, Client, Account). `Start` inserts/updates sample records through the controllers, prints the results, and opens the Employee window.

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin *.java Controllers\*.java Models\*.java View\*.java
java -cp "bin;." Start
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Bank project (Project (4))** (or press F5).

## Login / sample data

No login in `Start`. (`BankLogin` and the other frames have no `main` and are only opened from code.)

## What was fixed

All controllers read and wrote `D:\Project\Controllers\data\*.txt` (absolute path of the author's PC), which gave `FileNotFoundException` on any other machine. Changed to `Controllers/data/*.txt` (relative to this folder).

## Notes

Warning: every run of `Start` appends the same sample rows to `Controllers\data\*.txt` (that is how the author wrote it).
