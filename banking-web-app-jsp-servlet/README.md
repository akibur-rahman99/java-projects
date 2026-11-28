# banking2 (JSP + Servlet web banking app)

This is a **MyEclipse / Java EE 5 web project** (JSP pages in `WebRoot`, servlets in `src\g`). It is not a desktop program, so it cannot be started with `java` and was **not run** here. It needs three things that are not on this PC:

1. A servlet container that still uses the `javax.servlet` package: **Apache Tomcat 6 to 9** (Tomcat 10+ uses `jakarta.servlet` and will not load these classes).
2. **Oracle Database XE** listening on `localhost:1521` (SID `xe`) with the user and password set in `src\g\DBIntializer.java`, and the Oracle JDBC driver (`ojdbc*.jar`) in `WebRoot\WEB-INF\lib` (the old `.classpath` pointed to `C:\oraclexe\...\ojdbc14.jar`, which is not included).
3. The `NEWACCOUNT` table from `WebRoot\db table.txt`.

## Compile check (done)

All 7 servlet/helper classes in `src\g` compile without errors. The check was done on a scratch copy against the Servlet 6 API with `javax.servlet` renamed to `jakarta.servlet`. The files in this folder were not changed.

## Things to look at when you deploy it (not verified, no Tomcat/Oracle available)

- `WEB-INF\web.xml` declares servlets whose classes do not exist in `src` (`g.registereduserServlet`, `verifyLogin`, `g.VerifyLogin1`, `GetCon`). They have no `load-on-startup`, so only the URLs that use them (for example `/go`) would fail.
- `GetCon.getPrimaryKey()` reads the sequence `javatpointnewaccount`, but `db table.txt` creates a trigger that uses `NEWACCOUNT_SEQ`, and neither sequence is created in that script. Create the sequence you use before registering an account.

## Run in VS Code (outline)

Install Tomcat 9 and Oracle XE, copy the project's `WebRoot` folder into Tomcat's `webapps\banking2` (or use the *Community Server Connectors* / *Tomcat for Java* extension), put `ojdbc*.jar` in `WEB-INF\lib`, compile `src\g` into `WEB-INF\classes` with the Tomcat `servlet-api.jar` on the class path, start Tomcat and open `http://localhost:8080/banking2/`.
