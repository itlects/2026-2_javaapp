<callout icon="🎯">
Questions: Can a registered account sign in after Tomcat restarts? Which members should appear when the dashboard search field is empty?
</callout>

[Download complete source ZIP](https://drive.google.com/file/d/1ZOV38jxZQrN8qaOyI_gdL3cjkUwcQ9V9/view)

## Development environment and final project

| Component | Course setting |
| --- | --- |
| OS / IDE | Windows 10 / Eclipse Enterprise Java and Web Developers 2025-09 |
| Java / server | JDK 21 / Tomcat 10.1.x / Servlet 6.0 / JSP 3.1 |
| Database / client | MySQL Community Server 8.0.46 / Workbench 8 |
| Maven | Eclipse embedded Maven or Maven 3.9.x / Packaging war |
| Project / artifactId / WAR / context | w10 / w10 / w10.war / /w10 |
| Repository project folder | Week10/w10-mysql — imported project name w10 |
| Database | javaapp\_week10\_portal / utf8mb4 / default port 3306 |
| URL | [http://localhost:8080/w10/](http://localhost:8080/w10/) |

<b>Use Week10/w10-mysql for this workbook.</b> Week10/w10 is the basic example without a database; Week10/learning-portal is the earlier login-only example. If your Eclipse workspace already has a w10 project, use another workspace. Deploy only one /w10 module to Tomcat.

The existing javaapp\_week10 database is left intact. The new javaapp\_week10\_portal database stores members, classes, PBKDF2 hashes, learning items, and personal learning records. Plaintext passwords are never stored or displayed.

[Download: source ZIP, WAR, SQL, screens and bilingual workbooks](https://drive.google.com/drive/folders/1GQXcz8fg_u8KONSnpZHKuEK5TOznab34)

## Screens and continuity from Week 9

Reuse the blue header, white cards, registration form, login, learning list, and progress table introduced in Week 9. Registration was a design preview in Week 9; it is implemented here. The member dashboard displays all members without a search term, or ID/name/class substring matches with a search term. The personal learning section underneath still shows only the authenticated member's records.

These are <b>actual Chromium screenshots of the supplied WAR running on Linux with MySQL 8.0.46 and Tomcat 10.1.62</b>, not Windows/Eclipse screenshots. Both language versions share the Korean UI images and source. student and learner2 in the screenshots are fictional accounts registered through the web form. A fresh setup SQL creates zero members; register both accounts in Step 5.

### Home

![Home](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/01-home.png?v=web-signup)

### Registration: ID, password, confirmation, name, class

![Registration: ID, password, confirmation, name, class](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/02-signup.png?v=web-signup)

### Login

![Login](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/03-login.png?v=web-signup)

### Failed login

![Failed login](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/04-login-failure.png?v=web-signup)

### MySQL learning list

![MySQL learning list](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/05-learning-list.png?v=web-signup)

### Unfiltered member list and personal learning progress

![Unfiltered member list and personal learning progress](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/06-dashboard.png?v=web-signup)

### Member search for learner2

![Member search for learner2](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/08-member-search.png?v=web-signup)

### No matching members

![No matching members](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/09-no-results.png?v=web-signup)

### Login screen after logout

![Login screen after logout](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/07-logout.png?v=web-signup)

## 1. Learning objectives

- Validate registration POST parameters in a Servlet and persist members in MySQL.
- Verify stored password hashes and maintain authentication with HttpSession.
- Display all members when a GET search term is empty, or matching members when present.
- Render database learning items and the authenticated member's personal progress.
- Verify forward on failure, redirect on success, and session invalidation on logout.

## 2. Theory

| Component | Responsibility | Example |
| --- | --- | --- |
| JSP | Render output | signup.jsp, login.jsp, items.jsp, home.jsp |
| Servlet | Validate, branch, navigate | SignupServlet, LoginServlet, ItemsServlet, HomeServlet |
| DAO / JDBC | Connections, SQL, result mapping | Db, PortalDao, PreparedStatement |
| MySQL | Persistent data | Members, learning items, personal records |
| Session | Authentication for this browser | loginUser is the member ID; displayName and className are display values |

Maven manages Connector/J and JSTL versions in pom.xml and packages dependencies consistently. A Dynamic Web Project can implement the same application, but manually copying JARs into WEB-INF/lib makes omissions, duplicate versions, and upgrades harder to manage. Servlet and JSP APIs use provided scope because Tomcat supplies them. JSTL and Connector/J are packaged in the WAR. Explicit JSP API 3.1.1 also helps Eclipse resolve PageContext.

### Table relationships

| Table | Main columns | Role |
| --- | --- | --- |
| members | user\_id PK, display\_name, class\_name, password\_hash | Registration, authentication, member search |
| learning\_items | item\_id PK, title, description, sort\_order | Shared learning list |
| learning\_progress | composite PK (user\_id, item\_id), status | Foreign keys link each member to an item |

```mermaid
erDiagram
    members ||--o{ learning_progress : has
    learning_items ||--o{ learning_progress : tracks
```

Registration inserts the member and initial progress rows in one transaction. A failure triggers rollback. Students enter ordinary passwords only in the sign-up form. Java automatically converts them to a safe stored representation. Use the supplied Passwords.java; implementing the hashing algorithm is not required this week.

Member search uses <code>GET /dashboard?keyword=...</code>. Trim the term; an empty value selects all members, otherwise use LIKE on ID, name, and class. Bind values through PreparedStatement placeholders. Escape %, \_, and ! so they are literal search characters. The as\_cs database collation makes searches case-sensitive. Show an empty-state message for zero matches. Searching never changes the authenticated member ID.

The directory displays only ID, name, and class. Personal learning records use the <b>session ID value</b>, not the search parameter. JSP c:out escapes names, search terms, and database titles as HTML text.

## 3. Examples and request flow

| Request | Processing | Result |
| --- | --- | --- |
| GET /signup | Form and CSRF token | Forward to signup.jsp |
| POST /signup | Validation, duplicate handling, transactional INSERT | Redirect to /login?registered=1 on success; forward on failure |
| GET /login | Login form | Forward to login.jsp |
| POST /login | DB lookup, password verification | Forward with request error on failure; rotate session ID and redirect to /dashboard on success |
| GET /items | SELECT common learning items | Forward to items.jsp |
| GET /dashboard | Authentication, all members, personal records | Forward to home.jsp |
| GET /dashboard?keyword=learner2 | Member search, personal records | One matching member; authenticated identity unchanged |
| POST /logout | Validate token and invalidate session | Redirect to /login |
| GET /echo, POST /echo | Observe name parameter and request method | Shared JSP output |
| GET /flow or /flow?mode=redirect | Compare request attributes | Forward retains them; redirect creates a new request |

## 4. Practice and assignments — follow in order

### Suggested practice schedule — 90 minutes

| Time | Activity | Checkpoint |
| --- | --- | --- |
| 0–10 min | Screens, requests and database roles | Distinguish GET and POST |
| 10–25 min | DB and Maven setup | 0 members, 3 learning items |
| 25–55 min | Write code and run server | Registration and login succeed |
| 55–75 min | Member search, list and progress | All/matching/zero-result screens |
| 75–90 min | Logout, restart and record results | Login again and capture evidence |

If time is limited, import the finished project and read the key Servlets and DAO in order while performing the same checks.

### Step 1. Prepare MySQL — do not create web members yet

Start MySQL80 and connect in Workbench using your existing administrator account (root / 1234 in this classroom). Execute the complete SQL below. **Prepare only the database, tables, and learning items. Create members through the web sign-up form in Step 5. Students do not copy, generate, or enter hash strings.**

| Account | Where and when created | Used for |
| --- | --- | --- |
| root / 1234 | Existing MySQL administrator | Execute setup SQL in Workbench |
| week10_app / 1234 | Added by CREATE USER below | Java → MySQL connection |
| student, learner2 | Created in the web sign-up form after startup | Browser login |

The existing root account remains unchanged. CREATE USER IF NOT EXISTS does not change an existing week10_app password. To change that existing account to 1234, execute once as administrator:

```sql
ALTER USER 'week10_app'@'localhost' IDENTIFIED BY '1234';
```

If the account does not exist yet, skip ALTER and use CREATE USER in the setup SQL below. If MySQL rejects the password policy, inspect the error. Existing member data is preserved.

```sql
-- Run in MySQL Workbench as a local administrator. Do not drop existing databases.
CREATE DATABASE IF NOT EXISTS javaapp_week10_portal
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_as_cs;
USE javaapp_week10_portal;
CREATE TABLE IF NOT EXISTS members (
    user_id VARCHAR(40) PRIMARY KEY,
    display_name VARCHAR(50) NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS learning_items (
    item_id INT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    sort_order INT NOT NULL
);
CREATE TABLE IF NOT EXISTS learning_progress (
    user_id VARCHAR(40) NOT NULL,
    item_id INT NOT NULL,
    status ENUM('NOT_STARTED', 'IN_PROGRESS', 'COMPLETED') NOT NULL DEFAULT 'NOT_STARTED',
    PRIMARY KEY (user_id, item_id),
    FOREIGN KEY (user_id) REFERENCES members(user_id),
    FOREIGN KEY (item_id) REFERENCES learning_items(item_id)
);
-- Members are created through /w10/signup, not by copying hashes into SQL.
INSERT IGNORE INTO learning_items VALUES
(1, 'JSP 기본 구조', 'JSP 지시어와 화면 구성', 1),
(2, 'Servlet과 요청', 'GET/POST와 Parameter 처리', 2),
(3, 'Session과 로그인', '인증 상태와 로그아웃', 3);
CREATE USER IF NOT EXISTS 'week10_app'@'localhost' IDENTIFIED BY '1234';
GRANT SELECT, INSERT ON javaapp_week10_portal.members TO 'week10_app'@'localhost';
GRANT SELECT ON javaapp_week10_portal.learning_items TO 'week10_app'@'localhost';
GRANT SELECT, INSERT ON javaapp_week10_portal.learning_progress TO 'week10_app'@'localhost';
SELECT VERSION() AS mysql_version;
SELECT user_id, display_name, class_name FROM members ORDER BY user_id;
SELECT * FROM learning_items ORDER BY sort_order;
SELECT * FROM learning_progress ORDER BY user_id, item_id;
-- Fresh database: 0 members, 3 learning items, 0 progress rows.
-- Register student and learner2 in the web UI after the application starts.
-- Existing member rows are preserved. CREATE USER IF NOT EXISTS does not reset passwords.
```

**Fresh database checkpoint:** 0 members, 3 learning items, 0 progress rows. Previous practice data may make the counts larger; keep it and register a new fictional ID. The application uses SELECT/INSERT on members and learning_progress, and SELECT on learning_items. Run the Step 7 UPDATE only as a Workbench administrator.

### Step 2. Create the Maven WAR project in Eclipse

1. File → New → Other → Maven → Maven Project.
2. Check Create a simple project (skip archetype selection).
3. Set Group Id edu.week10, Artifact Id w10, Version 1.0.0, Packaging war, Name w10; Finish.
4. Replace pom.xml with the full file below. Save, then Maven → Update Project.
5. Set JRE System Library to JDK 21 and Java Compiler compliance to 21.
6. In Project Facets select Java 21 and Dynamic Web Module 6.0. Target Tomcat 10.1; its runtime JRE must also be JDK 21.
7. In Web Project Settings set Context root w10. Deployment Assembly must map src/main/webapp to /, compiled Java to WEB-INF/classes, and Maven Dependencies to WEB-INF/lib.
8. Create src/main/java/edu/week10, src/main/webapp/WEB-INF/views, and data. A simple Maven project may not create web.xml automatically; create it at the exact path shown below.
9. Write every file below in order, replacing same-named old files. JSPs live under WEB-INF/views; access them through Servlet URLs.

To import the finished project instead: extract the ZIP → File → Import → Maven → Existing Maven Projects → select the extracted w10/pom.xml → Finish → Maven Update. From GitHub, select Week10/w10-mysql. Choose either manual creation or import.

### Step 3. Configure database environment variables

Set the following three variables in Servers → Tomcat → Open launch configuration → Environment. Alternatively, run setx in Windows cmd, close every Eclipse window, and restart Eclipse. setx does not change an already-running process.

```shell
setx W10_DB_URL "jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
setx W10_DB_USER "week10_app"
setx W10_DB_PASSWORD "1234"
```

Disabled TLS and public-key retrieval are local classroom settings. Match the password to the real DB account. Workbench alone does not connect Java to MySQL: the server, Connector/J, JDBC URL, account, and permissions are all required.

### Step 4. Write the complete source

Paths below are relative to the project root. Follow pom.xml → SQL → Db/Passwords/PortalDao → Web/filter → Servlets → JSP/CSS. Both language versions share Korean UI strings for UTF-8 practice.

### 4-01. pom.xml

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>edu.week10</groupId>
    <artifactId>w10</artifactId>
    <version>1.0.0</version>
    <packaging>war</packaging>
    <name>w10</name>
    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency>
            <groupId>jakarta.servlet.jsp</groupId>
            <artifactId>jakarta.servlet.jsp-api</artifactId>
            <version>3.1.1</version>
            <scope>provided</scope>
        </dependency>
        <dependency>
            <groupId>jakarta.servlet</groupId><artifactId>jakarta.servlet-api</artifactId>
            <version>6.0.0</version><scope>provided</scope>
        </dependency>
        <dependency>
            <groupId>jakarta.servlet.jsp.jstl</groupId><artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
            <version>3.0.0</version>
        </dependency>
        <dependency>
            <groupId>org.glassfish.web</groupId><artifactId>jakarta.servlet.jsp.jstl</artifactId>
            <version>3.0.1</version>
        </dependency>
        <dependency><groupId>com.mysql</groupId><artifactId>mysql-connector-j</artifactId><version>8.0.33</version></dependency>
    </dependencies>
    <build>
        <finalName>w10</finalName>
        <plugins>
            <plugin><groupId>org.apache.maven.plugins</groupId><artifactId>maven-compiler-plugin</artifactId><version>3.13.0</version></plugin>
            <plugin><groupId>org.apache.maven.plugins</groupId><artifactId>maven-war-plugin</artifactId><version>3.4.0</version></plugin>
        </plugins>
    </build>
</project>
```

### 4-02. data/setup.sql

```sql
-- Run in MySQL Workbench as a local administrator. Do not drop existing databases.
CREATE DATABASE IF NOT EXISTS javaapp_week10_portal
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_as_cs;
USE javaapp_week10_portal;
CREATE TABLE IF NOT EXISTS members (
    user_id VARCHAR(40) PRIMARY KEY,
    display_name VARCHAR(50) NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS learning_items (
    item_id INT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    sort_order INT NOT NULL
);
CREATE TABLE IF NOT EXISTS learning_progress (
    user_id VARCHAR(40) NOT NULL,
    item_id INT NOT NULL,
    status ENUM('NOT_STARTED', 'IN_PROGRESS', 'COMPLETED') NOT NULL DEFAULT 'NOT_STARTED',
    PRIMARY KEY (user_id, item_id),
    FOREIGN KEY (user_id) REFERENCES members(user_id),
    FOREIGN KEY (item_id) REFERENCES learning_items(item_id)
);
-- Members are created through /w10/signup, not by copying hashes into SQL.
INSERT IGNORE INTO learning_items VALUES
(1, 'JSP 기본 구조', 'JSP 지시어와 화면 구성', 1),
(2, 'Servlet과 요청', 'GET/POST와 Parameter 처리', 2),
(3, 'Session과 로그인', '인증 상태와 로그아웃', 3);
CREATE USER IF NOT EXISTS 'week10_app'@'localhost' IDENTIFIED BY '1234';
GRANT SELECT, INSERT ON javaapp_week10_portal.members TO 'week10_app'@'localhost';
GRANT SELECT ON javaapp_week10_portal.learning_items TO 'week10_app'@'localhost';
GRANT SELECT, INSERT ON javaapp_week10_portal.learning_progress TO 'week10_app'@'localhost';
SELECT VERSION() AS mysql_version;
SELECT user_id, display_name, class_name FROM members ORDER BY user_id;
SELECT * FROM learning_items ORDER BY sort_order;
SELECT * FROM learning_progress ORDER BY user_id, item_id;
-- Fresh database: 0 members, 3 learning items, 0 progress rows.
-- Register student and learner2 in the web UI after the application starts.
-- Existing member rows are preserved. CREATE USER IF NOT EXISTS does not reset passwords.
```

### 4-03. src/main/java/edu/week10/[Db.java](http://Db.java)

```java
package edu.week10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Db {
    private Db() { }

    public static Connection open() throws SQLException {
        try {
            // Explicit loading also works with Tomcat's web-application class loader.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL Connector/J is missing from WEB-INF/lib", ex);
        }
        return DriverManager.getConnection(required("W10_DB_URL"),
                required("W10_DB_USER"), required("W10_DB_PASSWORD"));
    }

    private static String required(String key) throws SQLException {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new SQLException("Missing environment variable: " + key);
        }
        return value;
    }
}
```

### 4-04. src/main/java/edu/week10/[DatabaseLifecycle.java](http://DatabaseLifecycle.java)

```java
package edu.week10;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;
import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DatabaseLifecycle implements ServletContextListener {
    @Override
    public void contextDestroyed(ServletContextEvent event) {
        AbandonedConnectionCleanupThread.checkedShutdown();
        ClassLoader loader = DatabaseLifecycle.class.getClassLoader();
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            if (driver.getClass().getClassLoader() == loader) {
                try {
                    DriverManager.deregisterDriver(driver);
                } catch (SQLException ex) {
                    event.getServletContext().log("JDBC driver cleanup error", ex);
                }
            }
        }
    }
}
```

### 4-05. src/main/java/edu/week10/[Passwords.java](http://Passwords.java)

```java
package edu.week10;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class Passwords {
    private static final int ITERATIONS = 210000;
    private Passwords() { }

    public static String hash(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return "pbkdf2$" + ITERATIONS + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(derive(password, salt, ITERATIONS));
    }

    public static boolean verify(String password, String stored) {
        if (password == null || stored == null) {
            return false;
        }
        try {
            String[] parts = stored.split("\\$");
            if (parts.length != 4 || !"pbkdf2".equals(parts[0])) {
                return false;
            }
            int rounds = Integer.parseInt(parts[1]);
            if (rounds < 100000 || rounds > 1000000) {
                return false;
            }
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expected = Base64.getDecoder().decode(parts[3]);
            return MessageDigest.isEqual(expected, derive(password, salt, rounds));
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    private static byte[] derive(String password, byte[] salt, int rounds) {
        char[] chars = password.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(chars, salt, rounds, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("PBKDF2 is unavailable", ex);
        } finally {
            spec.clearPassword();
            Arrays.fill(chars, '\0');
        }
    }
}
```

### 4-06. src/main/java/edu/week10/[PortalDao.java](http://PortalDao.java)

```java
package edu.week10;

import java.sql.*;
import java.util.*;

public final class PortalDao {
    private PortalDao() { }

    public static Map<String, String> authenticate(String id, String password)
            throws SQLException {
        if (id == null || password == null || id.length() > 40
                || password.length() > 128) {
            return null;
        }
        String sql = "SELECT user_id, display_name, class_name, password_hash "
                + "FROM members WHERE user_id = ?";
        try (Connection con = Db.open();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || !Passwords.verify(password, rs.getString("password_hash"))) {
                    return null;
                }
                return Map.of("userId", rs.getString("user_id"),
                        "displayName", rs.getString("display_name"),
                        "className", rs.getString("class_name"));
            }
        }
    }

    public static void register(String id, String password, String name, String className)
            throws SQLException {
        String hash = Passwords.hash(password);
        try (Connection con = Db.open()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO members(user_id, display_name, class_name, password_hash) "
                        + "VALUES (?, ?, ?, ?)")) {
                    ps.setString(1, id);
                    ps.setString(2, name);
                    ps.setString(3, className);
                    ps.setString(4, hash);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO learning_progress(user_id, item_id, status) "
                        + "SELECT ?, item_id, 'NOT_STARTED' FROM learning_items")) {
                    ps.setString(1, id);
                    ps.executeUpdate();
                }
                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    public static List<Map<String, String>> members(String keyword) throws SQLException {
        List<Map<String, String>> rows = new ArrayList<>();
        boolean search = !keyword.isBlank();
        String sql = "SELECT user_id, display_name, class_name FROM members"
                + (search ? " WHERE user_id LIKE ? ESCAPE '!' OR display_name LIKE ? ESCAPE '!'"
                        + " OR class_name LIKE ? ESCAPE '!'" : "")
                + " ORDER BY user_id";
        try (Connection con = Db.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (search) {
                String pattern = "%" + keyword.replace("!", "!!")
                        .replace("%", "!%").replace("_", "!_") + "%";
                for (int i = 1; i <= 3; i++) {
                    ps.setString(i, pattern);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(Map.of("userId", rs.getString("user_id"),
                            "displayName", rs.getString("display_name"),
                            "className", rs.getString("class_name")));
                }
            }
        }
        return rows;
    }

    public static List<Map<String, Object>> items() throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        try (Connection con = Db.open();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT item_id, title, description FROM learning_items "
                        + "ORDER BY sort_order, item_id");
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(Map.of("itemId", rs.getInt("item_id"),
                        "title", rs.getString("title"),
                        "description", rs.getString("description")));
            }
        }
        return rows;
    }

    public static List<Map<String, Object>> progress(String userId) throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        String sql = "SELECT i.item_id, i.title, COALESCE(p.status, 'NOT_STARTED') AS status "
                + "FROM learning_items i LEFT JOIN learning_progress p "
                + "ON i.item_id = p.item_id AND p.user_id = ? ORDER BY i.sort_order, i.item_id";
        try (Connection con = Db.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            // The member ID comes from the authenticated session, never from a form parameter.
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String status = rs.getString("status");
                    String label = switch (status) {
                        case "COMPLETED" -> "완료";
                        case "IN_PROGRESS" -> "학습 중";
                        default -> "미시작";
                    };
                    rows.add(Map.of("itemId", rs.getInt("item_id"),
                            "title", rs.getString("title"),
                            "status", status, "statusLabel", label));
                }
            }
        }
        return rows;
    }
}
```

### 4-07. src/main/java/edu/week10/[Web.java](http://Web.java)

```java
package edu.week10;

import java.io.IOException;
import java.util.UUID;
import jakarta.servlet.http.*;

public final class Web {
    private Web() { }

    public static String csrf(HttpSession session) {
        String token = (String) session.getAttribute("csrf");
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute("csrf", token);
        }
        return token;
    }

    public static boolean validCsrf(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null
                && session.getAttribute("csrf") != null
                && session.getAttribute("csrf").equals(req.getParameter("csrf"));
    }

    public static void redirect(HttpServletRequest req,
            HttpServletResponse resp, String path) throws IOException {
        resp.sendRedirect(req.getContextPath() + path);
    }
}
```

### 4-08. src/main/java/edu/week10/[CommonFilter.java](http://CommonFilter.java)

```java
package edu.week10;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

@WebFilter("/*")
public class CommonFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Cache-Control", "no-store");
        if ("/home".equals(req.getServletPath())
                || "/dashboard".equals(req.getServletPath())) {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("loginUser") == null) {
                Web.redirect(req, resp, "/login");
                return;
            }
        }
        chain.doFilter(request, response);
    }
}
```

### 4-09. src/main/java/edu/week10/[SignupServlet.java](http://SignupServlet.java)

```java
package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Web.csrf(req.getSession());
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!Web.validCsrf(req)) {
            resp.sendError(403, "폼을 다시 열어 주세요.");
            return;
        }
        String id = trim(req.getParameter("userId"));
        String name = trim(req.getParameter("displayName"));
        String className = trim(req.getParameter("className"));
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirmPassword");
        if (!id.matches("[A-Za-z0-9_]{4,40}") || name.isBlank() || name.length() > 50
                || className.isBlank() || className.length() > 50
                || password == null || password.length() < 8 || password.length() > 128
                || !password.equals(confirm)) {
            req.setAttribute("error", "입력 조건과 비밀번호 확인을 확인하세요.");
            show(req, resp);
            return;
        }
        try {
            PortalDao.register(id, password, name, className);
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1062) {
                req.setAttribute("error", "이미 사용 중인 아이디입니다.");
                show(req, resp);
            } else {
                getServletContext().log("Registration DB error", ex);
                resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
            }
            return;
        }
        Web.redirect(req, resp, "/login?registered=1");
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
    }
}
```

### 4-10. src/main/java/edu/week10/[LoginServlet.java](http://LoginServlet.java)

```java
package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Web.csrf(req.getSession());
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!Web.validCsrf(req)) {
            resp.sendError(403, "폼을 새로 열고 다시 시도하세요.");
            return;
        }
        String userId = req.getParameter("userId");
        String password = req.getParameter("password");
        java.util.Map<String, String> member;
        try {
            member = PortalDao.authenticate(userId, password);
        } catch (SQLException ex) {
            getServletContext().log("Login DB error", ex);
            resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
            return;
        }
        if (member == null) {
            req.setAttribute("error", "아이디 또는 비밀번호를 확인하세요.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }
        HttpSession session = req.getSession();
        req.changeSessionId();
        session.setAttribute("loginUser", member.get("userId"));
        session.setAttribute("displayName", member.get("displayName"));
        session.setAttribute("className", member.get("className"));
        session.setMaxInactiveInterval(20 * 60);
        session.removeAttribute("csrf");
        Web.csrf(session);
        Web.redirect(req, resp, "/dashboard");
    }
}
```

### 4-11. src/main/java/edu/week10/[ItemsServlet.java](http://ItemsServlet.java)

```java
package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/items")
public class ItemsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("items", PortalDao.items());
            req.getRequestDispatcher("/WEB-INF/views/items.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Learning items DB error", ex);
            resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
        }
    }
}
```

### 4-12. src/main/java/edu/week10/[HomeServlet.java](http://HomeServlet.java)

```java
package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet({"/dashboard", "/home"})
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String userId = (String) req.getSession(false).getAttribute("loginUser");
        String keyword = req.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();
        if (keyword.length() > 80) {
            resp.sendError(400, "검색어는 80자 이내로 입력하세요.");
            return;
        }
        try {
            List<Map<String, String>> members = PortalDao.members(keyword);
            req.setAttribute("members", members);
            req.setAttribute("keyword", keyword);
            req.setAttribute("memberCount", members.size());
            List<Map<String, Object>> rows = PortalDao.progress(userId);
            long completed = rows.stream()
                    .filter(row -> "COMPLETED".equals(row.get("status"))).count();
            long inProgress = rows.stream()
                    .filter(row -> "IN_PROGRESS".equals(row.get("status"))).count();
            req.setAttribute("rows", rows);
            req.setAttribute("total", rows.size());
            req.setAttribute("completed", completed);
            req.setAttribute("inProgress", inProgress);
            req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Dashboard DB error", ex);
            resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
        }
    }
}
```

### 4-13. src/main/java/edu/week10/[LogoutServlet.java](http://LogoutServlet.java)

```java
package edu.week10;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        if (!Web.validCsrf(req)) {
            resp.sendError(403);
            return;
        }
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        Web.redirect(req, resp, "/login");
    }
}
```

### 4-14. src/main/java/edu/week10/[EchoServlet.java](http://EchoServlet.java)

```java
package edu.week10;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/echo")
public class EchoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        req.setAttribute("name", name == null ? "방문자" : name);
        req.setAttribute("method", req.getMethod());
        req.getRequestDispatcher("/WEB-INF/views/echo.jsp").forward(req, resp);
    }
}
```

### 4-15. src/main/java/edu/week10/[FlowServlet.java](http://FlowServlet.java)

```java
package edu.week10;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/flow")
public class FlowServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("name", "요청에 저장한 값");
        req.setAttribute("method", "FORWARD 실험");
        if ("redirect".equals(req.getParameter("mode"))) {
            Web.redirect(req, resp, "/echo");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/echo.jsp").forward(req, resp);
    }
}
```

### 4-16. src/main/webapp/WEB-INF/web.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee" version="6.0">
    <display-name>w10 MySQL Learning Portal</display-name>
    <session-config>
        <session-timeout>20</session-timeout>
        <cookie-config><http-only>true</http-only></cookie-config>
        <tracking-mode>COOKIE</tracking-mode>
    </session-config>
    <welcome-file-list><welcome-file>index.jsp</welcome-file></welcome-file-list>
</web-app>
```

### 4-17. src/main/webapp/index.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>JAVA 학습 포털 · 10주차</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<header>
    <span class="badge">JAVA APPLICATION · WEEK 10 · MySQL</span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
<main>
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.contextPath}/login">로그인</a>
    <a href="${pageContext.request.contextPath}/items">학습 목록</a>
    <a href="${pageContext.request.contextPath}/dashboard">대시보드</a>
</nav>

<section class="card">
    <h2>화면에서 데이터베이스까지</h2>
    <p>회원가입 → 로그인 → 학습 목록 → 회원 검색과 나의 학습 현황을 확인합니다.</p>
    <a class="button" href="${pageContext.request.contextPath}/login">로그인 시작</a>
</section>
<section class="grid">
    <article class="card"><h2>01. 회원가입</h2><p>입력 정보를 MySQL에 저장</p></article>
    <article class="card"><h2>02. 학습 목록</h2><p>데이터베이스의 항목을 조회</p></article>
    <article class="card"><h2>03. 학습 현황</h2><p>회원 검색·목록과 나의 기록 확인</p></article>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
```

### 4-18. src/main/webapp/WEB-INF/views/signup.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>JAVA 학습 포털 · 10주차</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<header>
    <span class="badge">JAVA APPLICATION · WEEK 10 · MySQL</span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
<main>
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.contextPath}/login">로그인</a>
    <a href="${pageContext.request.contextPath}/items">학습 목록</a>
    <a href="${pageContext.request.contextPath}/dashboard">대시보드</a>
</nav>

<section class="card form-card">
    <h2>회원가입</h2>
    <p class="muted">아이디: 영문·숫자·밑줄 4~40자 / 비밀번호: 8~128자</p>
    <p class="error" role="alert"><c:out value="${requestScope.error}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/signup">
        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
        <label>아이디<input name="userId" pattern="[A-Za-z0-9_]{4,40}" maxlength="40" required autocomplete="username"></label>
        <label>비밀번호<input type="password" name="password" minlength="8" maxlength="128" required autocomplete="new-password"></label>
        <label>비밀번호 확인<input type="password" name="confirmPassword" minlength="8" maxlength="128" required autocomplete="new-password"></label>
        <label>이름<input name="displayName" maxlength="50" required></label>
        <label>반<input name="className" maxlength="50" placeholder="예: JAVA A반" required></label>
        <button type="submit">가입하기</button>
    </form>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
```

### 4-19. src/main/webapp/WEB-INF/views/login.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>JAVA 학습 포털 · 10주차</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<header>
    <span class="badge">JAVA APPLICATION · WEEK 10 · MySQL</span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
<main>
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.contextPath}/login">로그인</a>
    <a href="${pageContext.request.contextPath}/items">학습 목록</a>
    <a href="${pageContext.request.contextPath}/dashboard">대시보드</a>
</nav>

<section class="card form-card">
    <h2>로그인</h2>
    <c:if test="${param.registered == '1'}"><p class="success">회원가입이 완료되었습니다. 로그인하세요.</p></c:if>
    <p class="error" role="alert"><c:out value="${requestScope.error}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
        <label>아이디<input name="userId" maxlength="40" required autocomplete="username"></label>
        <label>비밀번호<input type="password" name="password" maxlength="128" required autocomplete="current-password"></label>
        <button type="submit">로그인</button>
    </form>
    <p>회원가입에서 만든 아이디와 비밀번호로 로그인하세요.</p>
    <p><a href="${pageContext.request.contextPath}/signup">새 계정으로 회원가입</a></p>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
```

### 4-20. src/main/webapp/WEB-INF/views/items.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>JAVA 학습 포털 · 10주차</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<header>
    <span class="badge">JAVA APPLICATION · WEEK 10 · MySQL</span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
<main>
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.contextPath}/login">로그인</a>
    <a href="${pageContext.request.contextPath}/items">학습 목록</a>
    <a href="${pageContext.request.contextPath}/dashboard">대시보드</a>
</nav>

<section class="card">
    <h2>학습 목록</h2>
    <p>MySQL learning_items 테이블에서 조회한 공통 학습 항목입니다.</p>
    <table>
        <thead><tr><th>번호</th><th>학습 항목</th><th>설명</th></tr></thead>
        <tbody>
        <c:forEach var="item" items="${requestScope.items}">
            <tr>
                <td><c:out value="${item.itemId}"/></td>
                <td><c:out value="${item.title}"/></td>
                <td><c:out value="${item.description}"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <c:if test="${empty requestScope.items}"><p>등록된 학습 항목이 없습니다.</p></c:if>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
```

### 4-21. src/main/webapp/WEB-INF/views/home.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>JAVA 학습 포털 · 10주차</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<header>
    <span class="badge">JAVA APPLICATION · WEEK 10 · MySQL</span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
<main>
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.contextPath}/login">로그인</a>
    <a href="${pageContext.request.contextPath}/items">학습 목록</a>
    <a href="${pageContext.request.contextPath}/dashboard">대시보드</a>
</nav>

<section class="card">
    <h2><c:out value="${sessionScope.displayName}"/>님, 환영합니다!</h2>
    <p>아이디: <c:out value="${sessionScope.loginUser}"/> · 반: <c:out value="${sessionScope.className}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/logout">
        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
        <button type="submit">로그아웃</button>
    </form>
</section>
<section class="card">
    <h2>회원 대시보드</h2>
    <p>검색어가 없으면 전체 회원 목록, 검색어가 있으면 일치하는 회원을 출력합니다.</p>
    <form method="get" action="${pageContext.request.contextPath}/dashboard">
        <label>회원 검색 (아이디·이름·반)
            <input name="keyword" maxlength="80" value="<c:out value='${requestScope.keyword}'/>" placeholder="예: student 또는 JAVA A반">
        </label>
        <button type="submit">검색</button>
        <a href="${pageContext.request.contextPath}/dashboard">전체 목록</a>
    </form>
    <p>조회 결과: <c:out value="${requestScope.memberCount}"/>명</p>
    <table>
        <thead><tr><th>아이디</th><th>이름</th><th>반</th></tr></thead>
        <tbody>
        <c:forEach var="member" items="${requestScope.members}">
            <tr>
                <td><c:out value="${member.userId}"/></td>
                <td><c:out value="${member.displayName}"/></td>
                <td><c:out value="${member.className}"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <c:if test="${empty requestScope.members}"><p>검색 결과가 없습니다.</p></c:if>
</section>
<section class="grid">
    <article class="card">전체 학습<div class="metric"><c:out value="${requestScope.total}"/></div></article>
    <article class="card">완료<div class="metric"><c:out value="${requestScope.completed}"/></div></article>
    <article class="card">학습 중<div class="metric"><c:out value="${requestScope.inProgress}"/></div></article>
</section>
<section class="card">
    <h2>나의 학습 현황</h2>
    <table>
        <thead><tr><th>번호</th><th>학습 항목</th><th>상태</th></tr></thead>
        <tbody>
        <c:forEach var="row" items="${requestScope.rows}">
            <tr>
                <td><c:out value="${row.itemId}"/></td>
                <td><c:out value="${row.title}"/></td>
                <td><c:out value="${row.statusLabel}"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <c:if test="${empty requestScope.rows}"><p>등록된 학습 항목이 없습니다.</p></c:if>
    <p class="muted">현재 로그인한 회원의 DB 기록입니다. 상태 수정 화면은 후속 CRUD 실습에서 구현합니다.</p>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
```

### 4-22. src/main/webapp/WEB-INF/views/echo.jsp

```html
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Week10 학습 포털</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
    <h1>Parameter 관찰</h1>
    <p>요청 메서드: <c:out value="${requestScope.method}" /></p>
    <p>이름: <c:out value="${requestScope.name}" /></p>
    <form method="get" action="${pageContext.request.contextPath}/echo">
        <label>GET 이름 <input name="name" value="홍길동"></label>
        <button>GET 전송</button>
    </form>
    <form method="post" action="${pageContext.request.contextPath}/echo">
        <label>POST 이름 <input name="name" value="김학생"></label>
        <button>POST 전송</button>
    </form>
    <p><a href="${pageContext.request.contextPath}/flow">Forward 실험</a></p>
    <p><a href="${pageContext.request.contextPath}/flow?mode=redirect">Redirect 실험</a></p>
    <p><a href="${pageContext.request.contextPath}/login">로그인으로</a></p>
</main>
</body>
</html>
```

### 4-23. src/main/webapp/style.css

```css
@charset "UTF-8";
* { box-sizing: border-box; }
body { margin: 0; background: #f1f5fb; color: #18243c; font: 17px/1.65 "Malgun Gothic", system-ui, sans-serif; }
header { background: #173d8f; color: white; padding: 24px max(24px, calc((100% - 960px) / 2)); }
header h1 { margin: 6px 0; }
main { max-width: 1008px; margin: 32px auto; padding: 0 24px; }
.card { background: white; border: 1px solid #dce4f0; border-radius: 18px; padding: 28px; margin-bottom: 22px; box-shadow: 0 8px 24px #173d8f09; }
.form-card { max-width: 600px; margin-left: auto; margin-right: auto; }
h1, h2 { line-height: 1.3; }
label { display: block; margin: 16px 0; }
input { display: block; width: 100%; padding: 12px; border: 1px solid #a4b5ce; border-radius: 8px; font: inherit; }
button, .button { display: inline-block; background: #245bd6; color: white; border: 0; border-radius: 8px; padding: 12px 22px; font: inherit; text-decoration: none; cursor: pointer; }
a { color: #245bd6; }
nav { margin-bottom: 24px; display: flex; gap: 20px; flex-wrap: wrap; }
.error { color: #af1834; }
.success { color: #12643b; }
.badge { font-size: 14px; letter-spacing: .1em; }
table { width: 100%; border-collapse: collapse; }
td, th { text-align: left; border-bottom: 1px solid #dce4f0; padding: 12px; }
.grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 18px; }
.metric { font-size: 32px; font-weight: bold; color: #173d8f; }
footer, .muted { color: #576984; }
```

### Step 5. Run Eclipse → register in the web form → log in

1. Save all files → Maven Update → Project Clean.
2. Add w10 to Tomcat through Servers → Add and Remove. Deploy only one /w10 module.
3. Start Tomcat; confirm Started/Synchronized and Java 21.
4. Open http://localhost:8080/w10/signup. **Register before attempting login: no web members exist yet.** Enter the first account below; repeat its password in the confirmation field.

| ID | Password and confirmation | Name | Class |
| --- | --- | --- | --- |
| student | Java1234! | JAVA 학습자 | JAVA A반 |
| learner2 | Java1234! | 두번째 학습자 | JAVA B반 |

5. Successful registration redirects to the login notice. In Workbench run `SELECT user_id, display_name, class_name FROM members;`: 1 member. `SELECT COUNT(*) FROM learning_progress;`: 3 rows. **Java stores the password hash automatically; students never enter it.**
6. Reopen sign-up and register learner2. A fresh database now has 2 members and 6 progress rows. With existing data, verify each successful registration adds 1 member and 3 progress rows.
7. Test duplicate IDs and mismatched confirmation. Failures must not increase counts. If student already exists from earlier practice, use its known password or register another ID.
8. Try student / wrong-password, then log in with the student / Java1234! account **you registered through the web form**.
9. /dashboard shows all members without a term. learner2, 두번째 학습자, or JAVA B반 finds that member; an unknown term shows zero results; clearing the field or choosing the full-list link restores everyone. Search never changes student's authenticated identity or personal records.
10. /items shows 3 items. **Both newly registered accounts start with 0 completed, 0 in progress, and 3 not started.** Completed records appear only after the optional Step 7 Workbench UPDATE.
11. Log out; direct /dashboard and /home access redirects to login. GET /logout gives 405; POST without CSRF gives 403.
12. Restart Tomcat and sign in with your registered account to verify database persistence. Do not insert a password again through SQL.

### Step 6. Build a WAR and deploy on Windows

Right-click the Eclipse project → Run As → Maven build.... <b>Name</b> can be w10 WAR build; <b>Goals</b> must be clean package. Name is only the launch configuration label, not a Maven command. Base directory contains pom.xml; select JDK 21 for the launch. Confirm BUILD SUCCESS and target/w10.war.

For command-line builds, install Maven and run inside the folder containing pom.xml:

```shell
java -version
javac -version
mvn -version
mvn clean package
```

BUILD SUCCESS does not start Tomcat. Stop Eclipse's Tomcat before using an external server. Create Tomcat/bin/setenv.bat; replace the example path with your actual JDK 21 location. Set both JAVA\_HOME and JRE\_HOME so an old Java 12 setting does not override the intended runtime.

```shell
@echo off
set "JAVA_HOME=C:\Programs\devtools\java\jdk-21.0.10.7"
set "JRE_HOME=%JAVA_HOME%"
set "W10_DB_URL=jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
set "W10_DB_USER=week10_app"
set "W10_DB_PASSWORD=1234"
```

With Tomcat stopped, copy target/w10.war to Tomcat/webapps/w10.war. If removing an old exploded w10 folder before redeployment, first confirm it is a disposable deployment copy with no unique edits. Keep the source project intact. Run from Tomcat/bin:

```shell
catalina.bat run
```

Confirm the Java path, successful application startup, and port 8080. Open [http://localhost:8080/w10/login](http://localhost:8080/w10/login). An exploded WAR directory alone does not prove application startup. Deploy this WAR to Tomcat; do not run it with java -jar.

### Step 7. Observe database changes

Execute data/observe.sql below as a Workbench administrator. Refresh /items to see the changed title, then student's dashboard to see 2 completed items. learner2 must still have 0 completed. The commented restoration SQL restores the initial example.

```sql
USE javaapp_week10_portal;
SELECT user_id, display_name, class_name FROM members ORDER BY user_id;
SELECT i.item_id, i.title, COALESCE(p.status, 'NOT_STARTED') AS status
FROM learning_items i
LEFT JOIN learning_progress p ON p.item_id = i.item_id AND p.user_id = 'student'
ORDER BY i.sort_order, i.item_id;
-- Run these as administrator for the observation exercise, not as the web DB account.
UPDATE learning_items SET title = 'JSP 기본 구조 (DB 수정 확인)' WHERE item_id = 1;
UPDATE learning_progress SET status = 'COMPLETED' WHERE user_id = 'student' AND item_id IN (1, 2);
-- Refresh /items and /dashboard; student now has 2 completed items, learner2 still has 0.
-- Restore the classroom example:
-- UPDATE learning_items SET title = 'JSP 기본 구조' WHERE item_id = 1;
-- UPDATE learning_progress SET status = 'NOT_STARTED' WHERE user_id = 'student' AND item_id IN (1, 2);
```

### Submission and assessment criteria

| Evidence | Acceptance criterion |
| --- | --- |
| Registration, failed login, successful login | Newly stored account works; duplicates rejected |
| Full directory, search matches, zero matches | Empty term lists everyone; ID/name/class substring matches; empty-state message |
| Learning list and personal progress | Match SQL results; personal records isolated |
| Protected access after logout and login after restart | Distinguish session invalidation from persistent storage |
| w10 source ZIP and result table | Include pom.xml, SQL, complete source; exclude private DB credentials |

Hide passwords, hashes, and database credentials in screenshots. Record test name, URL/input, observed result, and pass/fail. Suggested weighting: behavior 50%, database/session distinction 20%, request flow explanation 20%, reproducible submission 10%.

### Troubleshooting

| Symptom | Check and recovery |
| --- | --- |
| ERR\_CONNECTION\_REFUSED | Tomcat Started, correct port, no duplicate server |
| 404 /w10 | Correct WAR/context/module; inspect deployment failures |
| 503 | MySQL running, new DB name, environment, actual DB password and INSERT permissions; inspect Tomcat logs/[localhost](http://localhost) dated log |
| No suitable driver | Connector/J in WEB-INF/lib; retain explicit driver loading in [Db.open](http://Db.open) |
| PageContext cannot be resolved | JSP API provided dependency, Maven Update, Tomcat Target Runtime |
| UnsupportedClassVersionError | External Tomcat JAVA\_HOME/JRE\_HOME must use JDK 21 |
| 403 | Reopen the form through GET; submit with its current CSRF token |
| Duplicate ID | Choose a different fictional ID; successful registrations persist |
| No search matches | Check case, whitespace, DB values; % and \_ are literal characters here |
| External XML resource downloads disabled | Check Eclipse XML validation policy; distinguish this from Maven build failures |

## 5. Assessment — 10 multiple-choice and 5 short-answer questions

### Multiple choice

1. Which method processes registration? A GET / B POST / C TRACE / D OPTIONS
2. An empty dashboard search displays: A error / B only current member / C all members / D passwords
3. How should SQL receive user input? A concatenation / B PreparedStatement binding / C print SQL in JSP / D SQL in URL
4. Which navigation reduces repeated POST submissions after success? A include / B forward / C redirect / D repeat INSERT
5. Forward preserves: A same-request attributes / B DB password / C another browser session / D only a new request
6. Personal progress gets the member ID from: A keyword / B hidden field / C URL userId / D authenticated Session
7. Which method invalidates a session? A getParameter / B setAttribute / C invalidate / D getWriter
8. Progress INSERT fails after member INSERT: A commit anyway / B rollback / C delete JSP / D print password
9. Scope for the JSP API supplied by Tomcat: A provided / B runtime only / C system / D test only
10. Password storage: A plaintext / B Base64 plaintext / C same as ID / D salted PBKDF2 hash

### Short answer

1. Write the Servlet expression that reads keyword.
2. Why must getSession(false) be checked for null?
3. Contrast member-directory filtering and personal-progress filtering.
4. Give one reason for connection refusal after BUILD SUCCESS.
5. Describe a test for database persistence after Tomcat restart.

### Answers and marking guide

Multiple choice: 1B 2C 3B 4C 5A 6D 7C 8B 9A 10D.<br />Short answers: 1) req.getParameter("keyword"); 2) unauthenticated requests may have no session; 3) directory uses optional ID/name/class search, personal progress always uses the authenticated session ID; 4) Tomcat stopped or wrong port; 5) register, verify DB row, restart server, sign in again with that account.

## 6. Learning summary

The Week 9 screens now connect to MySQL for registration, login, member search, learning lists, and dashboards. An empty search lists all members; a nonempty search lists matches. MySQL persists members and learning records; Session represents the authenticated browser. A search result does not change the signed-in identity. Servlets handle requests, DAOs execute SQL, and JSPs render output. Verify today's questions through login after restart and full-directory output with an empty keyword.

## Downloads and verification

- [GitHub: complete source](https://github.com/itlects/2026-2_javaapp/tree/main/Week10/w10-mysql)
- [Google Drive: Week 10](https://drive.google.com/drive/folders/1DBCr5IpCgIt9lLwWRynU7YopeV6pe-J6)

[Download latest source ZIP, WAR and bilingual workbooks](https://drive.google.com/drive/folders/1GQXcz8fg_u8KONSnpZHKuEK5TOznab34)

Revision verification: **26 checks passed** on Linux / Java 21 / Tomcat 10.1.62 / MySQL 8.0.46. Verified empty-member setup, web registration, automatic password handling, login/search, and login after DB/Tomcat restart; refreshed all nine screenshots. [Revision verification record](https://github.com/itlects/2026-2_javaapp/blob/main/Week10/w10-mysql/docs/verification-signup.json). The earlier 53-check report is retained as a baseline for the previous setup. Windows/Eclipse GUI was not directly executed.
