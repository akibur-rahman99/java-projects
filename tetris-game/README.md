# Tetris

Swing Tetris game (levels, score, 7 shapes).

## Requirements

- JDK 17 or newer (tested with JDK 23 on Windows 10). Check with `javac -version`.
- No external libraries.

## Run

**Easiest:** double-click `run.bat` (or run it in a terminal).

**Manual (PowerShell, from this folder):**

```powershell
javac -encoding UTF-8 -d bin src\Project\*.java
java -cp "bin;." Project.Project
```

**VS Code:** `File > Open Folder` and choose this folder, install the *Extension Pack for Java*, then open the Run and Debug panel and start **Run Tetris** (or press F5).

## Login / sample data

No login. Controls: Left / Right arrows move, Down arrow drops faster, Space rotates.

## What was fixed

Sources were in a folder called `game` but declare `package Project;`, which VS Code reports as an error. Moved them to `src\Project\`. In `TetrisFrame` the panel is now added before `setVisible(true)` (safer for painting and key focus).
