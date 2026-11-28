# Java Projects (AIUB CSE, Semester 3)

A collection of Java course projects. Each folder is a separate program with its own `README.md`, a `run.bat` that builds and starts it, and a VS Code launch configuration.

| Project | What it is | Main class |
|---------|------------|------------|
| [restaurant-management-system](restaurant-management-system) | Swing app: register/login, food menu, prices, order and payment screens | `Start` |
| [skill-swap-network](skill-swap-network) | Swing app: sign up, pick a skill, upgrade or trade it, payment receipt | `Start` |
| [hospital-management-system](hospital-management-system) | Swing app: login, patients, doctors, nurses and management pages (text-file storage) | `Start` |
| [student-management-system](student-management-system) | Swing app: login, register students, list them | `start` |
| [tetris-game](tetris-game) | Swing Tetris with levels and score | `Project.Project` |
| [ebanking-management-system](ebanking-management-system) | Swing banking app with Admin, Employee and Customer roles | `Start` |
| [bank-model-demo](bank-model-demo) | Small bank model (User, Admin, Employee, Client, Account) with a demo `Start` | `Start` |
| [banking-web-app-jsp-servlet](banking-web-app-jsp-servlet) | JSP/Servlet banking web app (needs Tomcat and Oracle XE; not a desktop program) | web app |

Screenshots are in [`docs/screenshots`](docs/screenshots).

## Requirements

- JDK 17 or newer (built and tested with JDK 23 on Windows 10)
- VS Code with the *Extension Pack for Java* (optional, `run.bat` works without it)
- No external libraries for the desktop projects

## Run a project

```powershell
cd restaurant-management-system
.\run.bat
```

Or in VS Code: **File > Open Folder** on one project folder, then press F5. Open the project folder itself (not this top folder), because images and data files are read relative to the project folder.

## Notes

- Every project was compiled and started with JDK 23. Several had hard-coded paths from older PCs (`E:\...`, `D:\...`); these were changed to relative paths. The fixes are listed in each project's README.
- Sample data files (names, phone numbers, e-mails) are made-up placeholders. The programs write to them when you register or transact, so your local copies will change.
- All projects were written by Akibur Rahman for the AIUB CSE Semester 3 Java course. Some copies were shared with classmates, which is why the original folders carried other names; those folders were renamed here.
- Images and GIFs are used only for these coursework demos and belong to their original owners.

## Author

Akibur Rahman, CSE student at AIUB.

- GitHub: [akibur-rahman99](https://github.com/akibur-rahman99)
- Portfolio: <https://akibur-rahman99.github.io/>

## License

The source code is released under the [MIT License](LICENSE). Images, GIFs and logos are third-party material used only for these coursework demos and are not covered by that licence.
