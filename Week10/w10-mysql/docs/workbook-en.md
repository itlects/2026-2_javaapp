# Week 10 MySQL Workbook

Current instructions and Windows/Eclipse screenshots: [Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)


> Questions: Can a registered account sign in after Tomcat restarts? Which members should appear when the dashboard search field is empty?

[Open workbook project on GitHub](https://github.com/itlects/2026-2_javaapp/tree/main/Week10/w10-mysql)

[Download complete source ZIP](https://drive.google.com/file/d/1ZOV38jxZQrN8qaOyI_gdL3cjkUwcQ9V9/view)

## Development environment and final project

| Component | Course setting |
| --- | --- |
| OS / IDE | Windows 10 / Eclipse Enterprise Java and Web Developers 2025-09 |
| Java / server | JDK 21 / Tomcat 10.1.x / Servlet 6.0 / JSP 3.1 |
| Database / client | MySQL Community Server 8.0.46 / Workbench 8 |
| Maven | Eclipse embedded Maven or Maven 3.9.x / Packaging war |
| Eclipse project / artifactId / WAR / Eclipse context | w10_wb / w10_wb / w10.war / /w10_wb |
| Repository project folder | Week10/w10-mysql — folder contains the workbook pom.xml |
| Database | javaapp\_week10\_portal / utf8mb4 / default port 3306 |
| Eclipse URL | http://localhost:8080/w10_wb/ |

<b>Use Week10/w10-mysql for this workbook.</b> Week10/w10 is the basic example without a database; Week10/learning-portal is the earlier login-only example. The workbook's Eclipse project/context is w10_wb. The generated w10.war uses /w10 when deployed to external Tomcat. Check the actual Modules Path when running through Eclipse, and avoid duplicate context paths.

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

Registration inserts the member and initial progress rows in one transaction. A failure triggers rollback. Students enter ordinary passwords only in the sign-up form. Java automatically converts them to a safe stored representation. Use the supplied [Passwords.java](https://github.com/itlects/2026-2_javaapp/blob/main/Week10/w10-mysql/src/main/java/edu/week10/Passwords.java); implementing the hashing algorithm is not required this week.

Member search uses <code>GET /dashboard?keyword=...</code>. Trim the term; an empty value selects all members, otherwise use LIKE on ID, name, and class. Bind values through PreparedStatement placeholders. Escape %, \_, and ! so they are literal search characters. The as\_cs database collation makes searches case-sensitive. Show an empty-state message for zero matches. Searching never changes the authenticated member ID.

The directory displays only ID, name, and class. Personal learning records use the <b>member ID stored in the session</b>, not the search parameter. JSP c:out escapes names, search terms, and database titles as HTML text.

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

### Step 1. Prepare MySQL tables and the application account

Start the MySQL80 Windows service and connect in Workbench using your existing administrator account (root / 1234 in this classroom). Run the following statements in order. Keep existing practice data.

| Account | When created | Purpose |
| --- | --- | --- |
| root / 1234 | Existing local MySQL account | Run setup/permission/observation SQL in Workbench |
| week10_app / 1234 | CREATE USER below | Java application connects to MySQL |
| student and learner2 | Browser registration in Step 5 | Members sign in to the website |

CREATE USER adds week10_app without changing root. If this application account already exists, ALTER USER changes its password to the classroom value. Then execute the complete database/table/seed/GRANT script. The GRANT statements are necessary even when the account already exists: SELECT is needed for login and lists, INSERT for registration.

**Checkpoint:** a fresh database has 0 members, 3 learning items and 0 progress rows. Do not INSERT password hashes manually. Each successful web registration later adds one member and three NOT_STARTED progress rows. Larger counts are expected if you already have practice members.

**SQL — execute in Workbench as administrator, in the order shown:**


```sql
create user if not exists  'week10_app'@'localhost' identified by '1234';
```


```sql
ALTER USER 'week10_app'@'localhost' IDENTIFIED BY '1234';
```


```sql
-- Run in MySQL Workbench as a local administrator.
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

-- Members are created through /w10/signup
INSERT IGNORE INTO learning_items VALUES
(1, 'JSP 기본 구조', 'JSP 지시어와 화면 구성', 1),
(2, 'Servlet과 요청', 'GET/POST와 Parameter 처리', 2),
(3, 'Session과 로그인', '인증 상태와 로그아웃', 3);
select * from learning_items;

CREATE USER IF NOT EXISTS 'week10_app'@'localhost' IDENTIFIED BY '1234';

GRANT SELECT, INSERT ON javaapp_week10_portal.members TO 'week10_app'@'localhost';
GRANT SELECT ON javaapp_week10_portal.learning_items TO 'week10_app'@'localhost';
GRANT SELECT, INSERT ON javaapp_week10_portal.learning_progress TO 'week10_app'@'localhost';

SELECT VERSION() AS mysql_version;
SELECT user_id, display_name, class_name FROM members ORDER BY user_id;
SELECT * FROM learning_items ORDER BY sort_order;
SELECT * FROM learning_progress ORDER BY user_id, item_id;

```


<details>
<summary>Screenshots — Step 1</summary>


**Checkpoint 1**

[Configuration screenshot 1 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
</details>

### Step 2. Create the Maven WAR project in Eclipse

**Use project name and context root `w10_wb` for this workbook.** The basic no-database example remains `w10`. The build file still uses finalName w10, so the generated file is target/w10.war. Eclipse's project name, its Modules Path, and the external WAR filename are separate settings.

1. Select File → New → Other → Maven → Maven Project.
2. Check **Create a simple project (skip archetype selection)**. If you see a long archetype list, click Back and check this option.
3. Enter Group Id `edu.week10`, Artifact Id `w10_wb`, Version `1.0.0`, Packaging `war`, Name `w10_wb`; click Finish.
4. Replace pom.xml with the full file in 4-01, save it, then right-click the project → Maven → Update Project.
5. Right-click **the project** → Properties → Java Build Path → Libraries. Edit JRE System Library and select JavaSE-21 mapped to your installed JDK 21. If necessary, add the JDK through Window → Preferences → Java → Installed JREs.
6. In Properties → Java Compiler, enable project-specific settings and select compliance 21. Under Project Facets choose Java 21 and Dynamic Web Module 6.0. Under Targeted Runtimes select Tomcat 10.1. Its runtime JRE must also be JDK 21.
7. In the same project Properties window, find **Web Project Settings** in the left panel (use its search field if needed). Set Context root to `w10_wb`.
8. Open **Deployment Assembly**, also in the project's Properties window. Check the mappings below.

| Source | Deploy Path |
| --- | --- |
| src/main/webapp | / |
| Java build output | /WEB-INF/classes |
| Maven Dependencies | /WEB-INF/lib |

If the Maven Dependencies row is missing: Add… → Java Build Path Entries → Next → Maven Dependencies → Finish → Apply and Close. If the build-path entry itself is absent, first save a valid pom.xml and run Maven Update; check dependency-download errors in Problems.

**If Maven Update restores JavaSE-1.8, or “release 25 is not found” remains:** align Installed JREs, JRE System Library, Java Compiler, Project Facets and Tomcat's launch JRE to 21. Retain the explicit Java 21 properties below in pom.xml, then Maven Update → Project → Clean. The POM controls Maven's generated Eclipse settings; manually changing only the compiler page can be overwritten.

Create these folders: src/main/java/edu/week10, src/main/webapp/WEB-INF/views, and data. A simple Maven project need not generate web.xml. To add it, right-click WEB-INF → New → Other → XML → XML File, name it web.xml, and select **Create file from a template** if the XML wizard asks for a source; replace its contents with the complete web.xml below. Alternatively use New → File to create a plain file named web.xml and paste the XML. Its exact path is src/main/webapp/WEB-INF/web.xml.

Complete every source file in Step 4. JSP views belong under WEB-INF/views and are opened through Servlet URLs.

**Import option:** instead of creating files manually, download the repository ZIP, extract it, then File → Import → Maven → Existing Maven Projects → Browse to **Week10/w10-mysql**, the folder containing pom.xml → Finish. Use either manual creation or import. If an older downloaded POM uses artifactId w10, update artifactId/name to w10_wb to match this workbook and set the context explicitly; the enclosing repository folder can remain w10-mysql.

**Reference code from the Korean setup steps:**


```xml
	<properties>
	    <maven.compiler.release>21</maven.compiler.release>
	    <maven.compiler.source>21</maven.compiler.source>
	    <maven.compiler.target>21</maven.compiler.target>
	    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
	</properties>
```


```sql
   <?xml version="1.0" encoding="UTF-8"?>
   <web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
            version="6.0">

       <display-name>w10_wb MySQL Learning Portal</display-name>

       <session-config>
           <session-timeout>20</session-timeout>

           <cookie-config>
               <http-only>true</http-only>
           </cookie-config>

           <tracking-mode>COOKIE</tracking-mode>
       </session-config>

       <welcome-file-list>
           <welcome-file>index.jsp</welcome-file>
       </welcome-file-list>

   </web-app>
   
```


<details>
<summary>Screenshots — Step 2</summary>


**Checkpoint 1**

[Configuration screenshot 2 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 2**

[Configuration screenshot 3 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 3**

[Configuration screenshot 4 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 4**

[Configuration screenshot 5 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 5**

[Configuration screenshot 6 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 6**

[Configuration screenshot 7 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 7**

[Configuration screenshot 8 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 8**

[Configuration screenshot 9 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 9**

[Configuration screenshot 10 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 10**

[Configuration screenshot 11 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 11**

[Configuration screenshot 12 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 12**

[Configuration screenshot 13 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 13**

[Configuration screenshot 14 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 14**

[Configuration screenshot 15 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 15**

[Configuration screenshot 16 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 16**

[Configuration screenshot 17 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 17**

[Configuration screenshot 18 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 18**

[Configuration screenshot 19 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 19**

[Configuration screenshot 20 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 20**

[Configuration screenshot 21 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 21**

[Configuration screenshot 22 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 22**

[Configuration screenshot 23 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 23**

[Configuration screenshot 24 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 24**

[Configuration screenshot 25 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
</details>

### Step 3. Register the database environment variables

You can configure variables for Eclipse's Tomcat process or configure them in Windows before launching Eclipse. Values must reach the process that actually runs Tomcat.

1. In Eclipse open the **Servers** view. If hidden: Window → Show View → Other… → Server → Servers → Open.
2. Double-click the **Tomcat v10.1 Server at localhost** server name, rather than a project listed below it.
3. In the opened server editor's Overview → General Information, click **Open launch configuration**.
4. Select the **Environment** tab. Click New… three times and enter each Name/Value pair below. Apply the settings, then fully stop and start Tomcat.

| Name | Value |
| --- | --- |
| W10_DB_URL | jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8 |
| W10_DB_USER | week10_app |
| W10_DB_PASSWORD | 1234 |

The Name is W10_DB_URL, not the URL itself. Db.java must call required("W10_DB_URL"). Missing values or using the URL as the variable name causes the Missing environment variable error.

Alternatively run the setx commands below in Windows Command Prompt, close **all** Eclipse windows and restart Eclipse. setx updates future processes; it does not change an already-running Eclipse/Tomcat. External command-line Tomcat does not inherit Eclipse launch settings: use Step 6's setenv.bat for that route.

Match the password to the account actually configured in MySQL. Workbench is a client; installing it alone does not start MySQL or connect Java. The server, Connector/J, JDBC URL, account and table permissions are all needed. Disabled TLS and public-key retrieval in this URL are local classroom settings.

**Alternative Windows commands:**


```shell
setx W10_DB_URL "jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
setx W10_DB_USER "week10_app"
setx W10_DB_PASSWORD "1234"
```


<details>
<summary>Screenshots — Step 3</summary>


**Checkpoint 1**

[Configuration screenshot 26 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 2**

[Configuration screenshot 27 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 3**

[Configuration screenshot 28 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 4**

[Configuration screenshot 29 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 5**

[Configuration screenshot 30 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 6**

[Configuration screenshot 31 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 7**

[Configuration screenshot 32 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
</details>

### Step 4. Write the complete source

Paths below are relative to the project root. Follow pom.xml → SQL → Db/Passwords/PortalDao → Web/filter → Servlets → JSP/CSS. Both language versions share Korean UI strings for UTF-8 practice.

### 4-01. pom.xml


```xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>edu.week10</groupId>
    <artifactId>w10_wb</artifactId>
    <version>1.0.0</version>
    <packaging>war</packaging>
    <name>w10_wb</name>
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

**How to read this file.** Maven reads this project definition to select Java 21, download libraries, compile Java, and produce a WAR. The Group Id is the package's organization identifier; the Artifact Id and Name are `w10_wb` for the workbook project. `<packaging>war</packaging>` selects a web application archive. `<finalName>w10</finalName>` deliberately produces `target/w10.war`; this name can differ from the Eclipse project name.

Servlet API 6.0 and JSP API 3.1.1 use `provided`: Eclipse/compiler can resolve their types, while Tomcat supplies their runtime implementation. JSTL API, its implementation, and Connector/J are packaged into WEB-INF/lib. Explicit JSP API resolves the PageContext/JspException errors shown in the Korean workbook. The compiler and WAR plugins control compilation and archive construction. Use Maven Update after saving. Do not manually copy duplicate JARs into WEB-INF/lib.


### 4-02. data/setup.sql


```sql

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

-- Members are created through 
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


```

**Where to run it.** Execute this file in MySQL Workbench as the local administrator. It creates the application database, three related tables, three shared learning items, and the application's MySQL account and permissions.

`members` stores website members; `learning_items` stores common lesson content; `learning_progress` connects one member to one item with a status. Its composite primary key prevents duplicate progress rows for the same pair. Foreign keys require valid members and items. The database collation is case-sensitive.

`CREATE USER` creates the database connection account, not a website member. `GRANT` permits the Java program to perform the required queries. Existing accounts are not assigned a new password by CREATE USER IF NOT EXISTS; use the separate ALTER USER statement in Step 1 when necessary. This setup does not INSERT member passwords. Fresh counts are 0 members, 3 items and 0 progress rows; register members using the browser.


### 4-03. src/main/java/edu/week10/Db.java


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

**Role: open a database connection.** `Db` centralizes connection settings so every DAO method uses the same database. Its private constructor prevents unnecessary instances; call its static methods through the class name.

`open()` reads the environment variables named W10_DB_URL, W10_DB_USER and W10_DB_PASSWORD, then calls DriverManager.getConnection. The JDBC URL specifies MySQL host, port, database and connection options. The user/password are database credentials.

`required(name)` calls System.getenv(name), checks for an absent/blank value, and raises SQLException if it is missing. Pass the variable **name**, for example `required("W10_DB_URL")`, not the complete JDBC URL. Otherwise the application searches for an environment variable whose name is the URL and returns the “Missing environment variable: jdbc:mysql:...” error. Register the three values on the Tomcat launch configuration and restart Tomcat. A successful browser connection to Tomcat does not prove that this DB connection succeeds.

<details>
<summary>Configuration screenshots — Db.java</summary>


[Configuration screenshot 33 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

[Configuration screenshot 34 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
</details>


### 4-04. src/main/java/edu/week10/DatabaseLifecycle.java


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

**Role: release database-related resources when this application stops.** `@WebListener` registers the class with Tomcat. Implementing ServletContextListener provides lifecycle callbacks.

`contextDestroyed(event)` stops Connector/J's abandoned-connection cleanup thread, obtains this application's class loader, and enumerates JDBC drivers. It deregisters only drivers loaded by this web application's loader, leaving drivers belonging to other applications alone. SQLException during deregistration is recorded in the servlet context log.

Import `java.sql.Driver` for `Enumeration<Driver>`, not `com.mysql.cj.jdbc.Driver`. DriverManager.getDrivers() returns an enumeration of the JDBC interface type; the wrong automatic import causes the type mismatch shown during the lesson. This listener does not authenticate members or create tables.


### 4-05. src/main/java/edu/week10/Passwords.java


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

**Role: convert a supplied password into a stored representation and verify a later login.** Passwords are entered normally in the browser. Students do not calculate or type a hash into SQL.

`hash(password)` creates a 16-byte salt, fills it using SecureRandom, and derives a password hash using PBKDF2WithHmacSHA256 and ITERATIONS (210000). It returns four fields separated by dollar signs: algorithm label, iteration count, Base64 salt and Base64 derived bytes. Base64 represents bytes as text; it is not encryption. A random salt means the same password normally produces different stored strings on different registrations.

`verify(password, stored)` parses the stored fields, decodes the salt and hash, derives candidate bytes using the stored salt and iteration count, and compares the results. It does not recover the original password. Malformed stored values fail verification. `derive(...)` constructs the PBEKeySpec and invokes SecretKeyFactory, clears the temporary password specification, and handles cryptographic failures. Password hashing belongs on the server. Storing plaintext in the password_hash column may fit its SQL type but will not satisfy this application's hash parser and exposes passwords.

<details>
<summary>Supporting code examples — Passwords.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```sql
    pbkdf2$반복횟수$salt문자열$계산된해시문자열
    
```


```sql
    pbkdf2$210000$...salt...$...해시...
    
```

</details>


### 4-06. src/main/java/edu/week10/PortalDao.java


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

**Role: data access through JDBC.** This class does not render HTML or decide which page opens. Its static methods return Maps/Lists to the Servlets, or propagate SQLException for the Servlet to log and handle. Try-with-resources closes Connection, PreparedStatement and ResultSet.

| Method | Input and result | Processing |
| --- | --- | --- |
| authenticate(id, password) | Map containing userId/displayName/className, or null | Validate lengths, select the member using a bound ID, and verify the stored password hash. No matching member or wrong password returns null. |
| register(id, password, name, className) | No returned row | Hash the password, disable auto-commit, INSERT the member and initial NOT_STARTED progress for every item, then commit both changes together. Rollback on SQL failure prevents a partially registered account. |
| members(keyword) | List of member Maps | Empty keyword selects all; otherwise search ID, name or class with LIKE. Order results by user_id. |
| items() | List of item Maps | Select shared item ID/title/description in teaching order. |
| progress(userId) | List of personal progress Maps | LEFT JOIN common items with the selected member's progress. Missing status becomes NOT_STARTED. Map status codes to Korean display labels. |

PreparedStatement placeholders bind data separately from SQL text. In member search, escape !, % and _ so user input is treated as literal substring content, then add the surrounding wildcards. Password hashes are not included in the directory output. The userId passed to progress comes from the authenticated session, not the search box. Searching learner2 while logged in as student must not switch student's personal learning records.

<details>
<summary>Supporting code examples — PortalDao.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
public static Map<String, String> authenticate(
        String id, String password) throws SQLException

```


```txt
String sql = "SELECT user_id, display_name, class_name, password_hash "
        + "FROM members WHERE user_id = ?";

```


```txt
ps.setString(1, id);

```


```txt
if (!rs.next()
        || !Passwords.verify(password, rs.getString("password_hash"))) {
    return null;
}

```


```txt
return Map.of(
        "userId", rs.getString("user_id"),
        "displayName", rs.getString("display_name"),
        "className", rs.getString("class_name"));

```


```txt
public static void register(
        String id,
        String password,
        String name,
        String className) throws SQLException

```


```txt
String hash = Passwords.hash(password);

```


```txt
INSERT INTO members (
    user_id, display_name, class_name, password_hash
)
VALUES (?, ?, ?, ?)

```


```txt
ps.setString(1, id);
ps.setString(2, name);
ps.setString(3, className);
ps.setString(4, hash);

ps.executeUpdate();

```


```txt
INSERT INTO learning_progress (
    user_id, item_id, status
)
SELECT ?, item_id, 'NOT_STARTED'
FROM learning_items

```


```txt
con.setAutoCommit(false);

```


```txt
public static List<Map<String, String>> members(
        String keyword) throws SQLException

```


```txt
boolean search = !keyword.isBlank();

```


```txt
WHERE user_id LIKE ? ESCAPE '!'
   OR display_name LIKE ? ESCAPE '!'
   OR class_name LIKE ? ESCAPE '!'

```


```txt
String pattern = "%" + ... + "%";

```


```txt
while (rs.next()) {
    rows.add(Map.of(
            "userId", rs.getString("user_id"),
            "displayName", rs.getString("display_name"),
            "className", rs.getString("class_name")));
}

```


```txt
public static List<Map<String, Object>> items()
        throws SQLException

```


```txt
SELECT item_id, title, description
FROM learning_items
ORDER BY sort_order, item_id

```


```txt
public static List<Map<String, Object>> progress(
        String userId) throws SQLException

```


```txt
FROM learning_items i
LEFT JOIN learning_progress p
    ON i.item_id = p.item_id
   AND p.user_id = ?

```


```txt
COALESCE(p.status, 'NOT_STARTED')

```


```txt
String label = switch (status) {
    case "COMPLETED" -> "완료";
    case "IN_PROGRESS" -> "학습 중";
    default -> "미시작";
};

```


```txt
try (Connection con = Db.open();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ...
}

```

</details>


### 4-07. src/main/java/edu/week10/Web.java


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

**Role: shared web helpers.** The private constructor prevents constructing a utility object.

`csrf(session)` reads the session's csrf attribute. If absent, it creates a UUID token, stores it in the session and returns it. JSP forms send the token in a hidden input. The value is associated with the browser's session.

`validCsrf(req)` calls getSession(false), so checking a request does not create a session. It returns true only when a session exists, its token exists, and that token equals the submitted csrf parameter. Missing or wrong values fail. This token is distinct from the member's password and the session ID.

`redirect(req, resp, path)` prefixes the application's context path and calls sendRedirect. For a context of /w10_wb and a path of /login, the browser is directed to /w10_wb/login. The browser then issues a new request; request attributes do not carry over. A static helper can throw IOException to its caller.

<details>
<summary>Supporting code examples — Web.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
private Web() { }

```


```txt
Web.csrf(session);
Web.validCsrf(req);
Web.redirect(req, resp, "/login");

```


```txt
public static String csrf(HttpSession session) {
    String token = (String) session.getAttribute("csrf");

    if (token == null) {
        token = UUID.randomUUID().toString();
        session.setAttribute("csrf", token);
    }

    return token;
}

```


```txt
String token = (String) session.getAttribute("csrf");

```


```txt
token = UUID.randomUUID().toString();
session.setAttribute("csrf", token);

```


```txt
Web.csrf(req.getSession());

```


```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope.csrf}">

```


```txt
public static boolean validCsrf(HttpServletRequest req) {
    HttpSession session = req.getSession(false);

    return session != null
            && session.getAttribute("csrf") != null
            && session.getAttribute("csrf")
                    .equals(req.getParameter("csrf"));
}

```


```txt
session.getAttribute("csrf")  // 서버의 세션에 저장된 값
req.getParameter("csrf")      // 브라우저가 폼으로 제출한 값

```


```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 다시 열어 주세요.");
    return;
}

```


```txt
public static void redirect(
        HttpServletRequest req,
        HttpServletResponse resp,
        String path) throws IOException {

    resp.sendRedirect(req.getContextPath() + path);
}

```


```txt
req.getContextPath()   // "/w10_wb"

```


```txt
Web.redirect(req, resp, "/login");

```


```txt
http://localhost:8080/w10_wb/login

```

</details>


### 4-08. src/main/java/edu/week10/CommonFilter.java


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

**Role: common processing before requests reach a Servlet or JSP.** `@WebFilter("/*")` applies the filter to the application's mapped requests. doFilter receives generic request/response objects and casts them to HTTP types.

It sets UTF-8 request/response encoding and cache-related headers. Setting request encoding before reading POST parameters avoids corrupted Korean text. For protected /dashboard and /home paths it obtains the existing session without creating one and checks loginUser. An unauthenticated request is redirected to /login and returns immediately.

Authenticated requests and public routes continue through `chain.doFilter(req, resp)`. That call hands control to the next filter or target resource; omitting it would prevent the page from running. The filter does not query the password table. It does not require login for every URL: /signup, /login and /items remain accessible in this example. Session values are created by LoginServlet and removed on logout.

<details>
<summary>Supporting code examples — CommonFilter.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebFilter("/*")
public class CommonFilter implements Filter {

```


```txt
/w10_wb/signup
/w10_wb/login
/w10_wb/items
/w10_wb/dashboard
/w10_wb/style.css

```


```txt
public void doFilter(
        ServletRequest request,
        ServletResponse response,
        FilterChain chain)
        throws IOException, ServletException {

```


```txt
HttpServletRequest req = (HttpServletRequest) request;
HttpServletResponse resp = (HttpServletResponse) response;

```


```txt
req.setCharacterEncoding("UTF-8");
resp.setCharacterEncoding("UTF-8");

```


```txt
String name = req.getParameter("displayName");

```


```txt
resp.setHeader("Cache-Control", "no-store");

```


```txt
if ("/home".equals(req.getServletPath())
        || "/dashboard".equals(req.getServletPath())) {

```


```txt
HttpSession session = req.getSession(false);

```


```txt
if (session == null
        || session.getAttribute("loginUser") == null) {

```


```txt
session.setAttribute("loginUser", member.get("userId"));

```


```txt
Web.redirect(req, resp, "/login");
return;

```


```txt
http://localhost:8080/w10_wb/login

```


```txt
chain.doFilter(request, response);

```

</details>


### 4-09. src/main/java/edu/week10/SignupServlet.java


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

**Role: display registration and process its submission.** `@WebServlet("/signup")` maps the browser URL to this class; the JSP is inside WEB-INF.

`doGet` prepares a CSRF token and calls show to forward to the registration form. `doPost` first verifies the token (403 on failure), then reads userId, displayName, className, password and confirmPassword. The trim helper converts null to an empty string and removes surrounding spaces for the text fields.

Server-side rules require an ID of 4–40 letters/digits/underscores, nonblank name/class of at most 50 characters, password of 8–128 characters, and equal password confirmation. The minimum of eight is set here by `password.length() < 8`; the matching JSP minlength provides browser guidance. Change both together if revising the course rule.

Invalid values set a request error and forward to the form. PortalDao.register performs the transaction. Duplicate ID error 1062 returns the form with a message; other SQL failures are logged and return 503. Success redirects to /login?registered=1. Registration does not automatically authenticate the member. `show` must forward to /WEB-INF/views/signup.jsp, and that file must contain the registration form, not a copy of index.jsp.

<details>
<summary>Supporting code examples — SignupServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

```


```txt
@Override
protected void doGet(
        HttpServletRequest req,
        HttpServletResponse resp)
        throws ServletException, IOException {

    Web.csrf(req.getSession());
    show(req, resp);
}

```


```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 다시 열어 주세요.");
    return;
}

```


```txt
String id = trim(req.getParameter("userId"));
String name = trim(req.getParameter("displayName"));
String className = trim(req.getParameter("className"));
String password = req.getParameter("password");
String confirm = req.getParameter("confirmPassword");

```


```txt
if (!id.matches("[A-Za-z0-9_]{4,40}")
        || name.isBlank()
        || name.length() > 50
        || className.isBlank()
        || className.length() > 50
        || password == null
        || password.length() < 8
        || password.length() > 128
        || !password.equals(confirm)) {

```


```txt
req.setAttribute("error",
        "입력 조건과 비밀번호 확인을 확인하세요.");

show(req, resp);
return;

```


```txt
<c:out value="${requestScope.error}"/>

```


```txt
PortalDao.register(id, password, name, className);

```


```txt
catch (SQLException ex) {
    if (ex.getErrorCode() == 1062) {
        req.setAttribute("error",
                "이미 사용 중인 아이디입니다.");
        show(req, resp);
    } else {
        getServletContext().log(
                "Registration DB error", ex);

        resp.sendError(503,
                "DB 설정과 서버 로그를 확인하세요.");
    }
    return;
}

```


```txt
Web.redirect(req, resp, "/login?registered=1");

```


```txt
http://localhost:8080/w10_wb/login?registered=1

```


```txt
private static String trim(String value) {
    return value == null ? "" : value.trim();
}

```


```txt
private void show(
        HttpServletRequest req,
        HttpServletResponse resp)
        throws ServletException, IOException {

    req.getRequestDispatcher(
            "/WEB-INF/views/signup.jsp")
            .forward(req, resp);
}

```

</details>


### 4-10. src/main/java/edu/week10/LoginServlet.java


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

**Role: display login and create an authenticated session after verification.** doGet prepares the form's CSRF token and forwards to login.jsp. doPost validates CSRF before querying the DAO, reads the submitted ID/password, and calls PortalDao.authenticate.

If authentication returns null, a request error is set and the login form is forwarded again. Forward keeps the error available in the same request. A SQL failure is logged as Login DB error and returns 503; it must not be confused with an incorrect password.

On success the Servlet establishes/rotates the session ID, stores loginUser, displayName and className, sets the idle timeout to 20 minutes, refreshes the CSRF token, and redirects to /dashboard. Session rotation reduces session-fixation risk. The browser's JSESSIONID cookie identifies the session; the cookie does not contain the user's password.

The ID/password belong to a member created through /signup. They are different from week10_app / 1234, which Java uses to connect to MySQL. A registered=1 URL parameter is only a display hint after sign-up and never authenticates a user.

<details>
<summary>Supporting code examples — LoginServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

```


```txt
protected void doGet(
        HttpServletRequest req,
        HttpServletResponse resp)
        throws ServletException, IOException {

    Web.csrf(req.getSession());

    req.getRequestDispatcher(
            "/WEB-INF/views/login.jsp")
            .forward(req, resp);
}

```


```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 새로 열고 다시 시도하세요.");
    return;
}

```


```txt
String userId = req.getParameter("userId");
String password = req.getParameter("password");

```


```txt
<input name="userId">
<input type="password" name="password">

```


```txt
java.util.Map<String, String> member;

try {
    member = PortalDao.authenticate(userId, password);
}

```


```txt
userId      → student
displayName → JAVA 학습자
className   → JAVA A반

```


```txt
catch (SQLException ex) {
    getServletContext().log("Login DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
    return;
}

```


```txt
if (member == null) {
    req.setAttribute(
            "error", "아이디 또는 비밀번호를 확인하세요.");

    req.getRequestDispatcher(
            "/WEB-INF/views/login.jsp")
            .forward(req, resp);

    return;
}

```


```txt
<c:out value="${requestScope.error}"/>

```


```txt
HttpSession session = req.getSession();
req.changeSessionId();

```


```txt
session.setAttribute("loginUser", member.get("userId"));
session.setAttribute("displayName", member.get("displayName"));
session.setAttribute("className", member.get("className"));

```


```txt
session.setMaxInactiveInterval(20 * 60);

```


```txt
session.removeAttribute("csrf");
Web.csrf(session);

```


```txt
Web.redirect(req, resp, "/dashboard");

```


```txt
http://localhost:8080/w10_wb/dashboard

```

</details>


### 4-11. src/main/java/edu/week10/ItemsServlet.java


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

**Role: show the shared learning-item list.** `@WebServlet("/items")` maps the GET request to doGet.

The Servlet calls PortalDao.items(), places the returned list in the request attribute named items, then forwards to /WEB-INF/views/items.jsp. The JSP iterates this attribute; it should not open its own JDBC connection.

If SQL fails, the Servlet logs “Learning items DB error” with the exception and returns HTTP 503. Read the exception below that message to distinguish missing environment variables, account permissions, connection refusal or SQL/schema problems. An empty list after a successful query is a valid result and should show the JSP's empty-state text.

These are common learning items for all users, not each member's progress. This route is public in the supplied filter configuration. HTTP GET displays the list and does not change it.

<details>
<summary>Supporting code examples — ItemsServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/items

```


```txt
@WebServlet("/items")

```


```txt
PortalDao.items()

```


```txt
SELECT item_id, title, description
FROM learning_items
ORDER BY sort_order, item_id

```


```txt
List<Map<String, Object>>

```


```txt
req.setAttribute("items", PortalDao.items());

```


```txt
List<Map<String, Object>> itemList = PortalDao.items();
req.setAttribute("items", itemList);

```


```txt
req.getRequestDispatcher(
        "/WEB-INF/views/items.jsp")
        .forward(req, resp);

```


```txt
<c:forEach var="item" items="${requestScope.items}">
    <tr>
        <td><c:out value="${item.itemId}"/></td>
        <td><c:out value="${item.title}"/></td>
        <td><c:out value="${item.description}"/></td>
    </tr>
</c:forEach>

```


```txt
catch (SQLException ex) {
    getServletContext().log("Learning items DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
}

```

</details>


### 4-12. src/main/java/edu/week10/HomeServlet.java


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

**Role: prepare the member dashboard and personal progress.** Both /dashboard and /home map to doGet. CommonFilter must have checked authentication first, allowing the Servlet to read loginUser from the existing session.

The keyword parameter is trimmed; a missing value becomes an empty string. More than 80 characters returns 400. PortalDao.members(keyword) supplies either all members or matching members. The Servlet sets members, keyword and memberCount for the directory section.

It separately calls PortalDao.progress(userId) using the session member ID. Stream filters count COMPLETED and IN_PROGRESS rows; rows, total, completed and inProgress become request attributes. The not-started count is derived in the JSP. It forwards all these values to home.jsp. A database exception is logged and returns 503.

Searching affects only the member directory. For example, student searching learner2 sees learner2 in the directory but student's name and progress in the personal section. With no search term all members appear. No matches should produce a visible zero-result message, not a server error. This Servlet reads progress; it does not implement a progress-edit button.

<details>
<summary>Supporting code examples — HomeServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebServlet({"/dashboard", "/home"})
public class HomeServlet extends HttpServlet {

```


```txt
http://localhost:8080/w10_wb/dashboard
http://localhost:8080/w10_wb/home

```


```txt
String userId = (String) req.getSession(false)
        .getAttribute("loginUser");

```


```txt
userId = "student"

```


```txt
String keyword = req.getParameter("keyword");
keyword = keyword == null ? "" : keyword.trim();

```


```txt
if (keyword.length() > 80) {
    resp.sendError(400, "검색어는 80자 이내로 입력하세요.");
    return;
}

```


```txt
List<Map<String, String>> members =
        PortalDao.members(keyword);

```


```txt
req.setAttribute("members", members);
req.setAttribute("keyword", keyword);
req.setAttribute("memberCount", members.size());

```


```txt
List<Map<String, Object>> rows =
        PortalDao.progress(userId);

```


```txt
long completed = rows.stream()
        .filter(row -> "COMPLETED".equals(row.get("status")))
        .count();

```


```txt
long completed = 0;

for (Map<String, Object> row : rows) {
    if ("COMPLETED".equals(row.get("status"))) {
        completed++;
    }
}

```


```txt
long inProgress = rows.stream()
        .filter(row -> "IN_PROGRESS".equals(row.get("status")))
        .count();

```


```txt
req.setAttribute("rows", rows);
req.setAttribute("total", rows.size());
req.setAttribute("completed", completed);
req.setAttribute("inProgress", inProgress);

```


```txt
<c:out value="${requestScope.completed}"/>

```


```txt
req.getRequestDispatcher(
        "/WEB-INF/views/home.jsp")
        .forward(req, resp);

```


```txt
catch (SQLException ex) {
    getServletContext().log("Dashboard DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
}

```

</details>


### 4-13. src/main/java/edu/week10/LogoutServlet.java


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

**Role: end the current browser's authenticated session.** /logout accepts POST through doPost. The form includes the session CSRF token, which is validated before any state change. An invalid token returns 403.

After validation, the Servlet retrieves the existing session and invalidates it, removing loginUser, displayName, className and csrf together. It then redirects to /login. This is a new browser request, so refreshing the resulting login page does not resubmit the logout form.

Logout does not delete the member or learning records from MySQL. The member can log in again. After logout, direct access to /dashboard or /home is redirected by CommonFilter. A direct GET /logout returns 405 because this Servlet supplies only doPost; use the logout form rather than a normal hyperlink.

<details>
<summary>Supporting code examples — LogoutServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebServlet("/logout")

```


```txt
http://localhost:8080/w10_wb/logout

```


```txt
<form method="post"
      action="${pageContext.request.contextPath}/logout">

    <input type="hidden"
           name="csrf"
           value="${sessionScope.csrf}">

    <button type="submit">로그아웃</button>
</form>

```


```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403);
    return;
}

```


```txt
HttpSession session = req.getSession(false);

```


```txt
if (session != null) {
    session.invalidate();
}

```


```txt
Web.redirect(req, resp, "/login");

```


```txt
http://localhost:8080/w10_wb/login

```

</details>


### 4-14. src/main/java/edu/week10/EchoServlet.java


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

**Role: compare GET/POST and request parameters.** Both doGet and doPost call the same display helper, allowing the same JSP to show either request method.

The helper reads the name parameter. If it is null it uses the visitor default; an empty submitted string is distinct from null. It puts the actual HTTP method and name into request attributes and forwards to /WEB-INF/views/echo.jsp.

The JSP's forms submit a parameter called name. GET normally places it in the URL query string; POST normally sends it in the request body. POST alone does not encrypt a password or other data. This example does not access MySQL or establish login.

Forward keeps the browser address and uses the current request. This matters in the FlowServlet experiment: forwarding directly to echo.jsp does not execute EchoServlet first, so FlowServlet must set the display attributes itself.

<details>
<summary>Supporting code examples — EchoServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
@WebServlet("/echo")

```


```txt
http://localhost:8080/w10_wb/echo

```


```txt
protected void doGet(...) {
    show(req, resp);
}

```


```txt
protected void doPost(...) {
    show(req, resp);
}

```


```txt
String name = req.getParameter("name");

```


```txt
http://localhost:8080/w10_wb/echo?name=홍길동

```


```txt
name = "홍길동";

```


```txt
<input name="name">

```


```txt
req.setAttribute(
        "name", name == null ? "방문자" : name);

```


```txt
req.setAttribute("method", req.getMethod());

```


```txt
GET
POST

```


```txt
req.getRequestDispatcher(
        "/WEB-INF/views/echo.jsp")
        .forward(req, resp);

```


```txt
<p>
    요청 메서드:
    <c:out value="${requestScope.method}"/>
</p>

<p>
    이름:
    <c:out value="${requestScope.name}"/>
</p>

```


```txt
요청 메서드: GET
이름: 홍길동

```

</details>


### 4-15. src/main/java/edu/week10/FlowServlet.java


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

**Role: demonstrate forward versus redirect.** /flow sets request attributes that the target JSP can display. The code's “FORWARD experiment” method label is demonstration text; it is not an actual HTTP verb returned by getMethod.

When mode is redirect, Web.redirect sends the browser to /echo. The browser makes a new request, so the old request's name/method attributes are lost. EchoServlet executes and supplies its normal values. The address changes to /echo.

Otherwise RequestDispatcher.forward passes the current request to /WEB-INF/views/echo.jsp. The attributes remain available and the browser's /flow address remains. This target is the JSP directly, not the /echo Servlet URL.

Compare the address bar and displayed values for both links. Forward is appropriate for rendering a view with request data; redirect is useful after a successful POST when a new GET should follow. The example has no database operations.

<details>
<summary>Supporting code examples — FlowServlet.java</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
req.setAttribute("name", "요청에 저장한 값");
req.setAttribute("method", "FORWARD 실험");

```


```txt
if ("redirect".equals(req.getParameter("mode"))) {

```


```txt
Web.redirect(req, resp, "/echo");
return;

```


```txt
이름: 방문자
요청 메서드: GET

```


```txt
req.getRequestDispatcher(
        "/WEB-INF/views/echo.jsp")
        .forward(req, resp);

```


```txt
이름: 요청에 저장한 값
요청 메서드: FORWARD 실험

```

</details>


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

**Role: application deployment settings.** The XML declaration specifies UTF-8 for this file. The Jakarta namespace and version 6.0 describe a Servlet 6 application for Tomcat 10.1.

display-name is a descriptive label; it does not determine the browser context path. The session-timeout value is in **minutes**, so 20 means 20 minutes of inactivity. This differs from Java's setMaxInactiveInterval, which uses seconds. HttpOnly restricts script access to the session cookie; COOKIE tracking selects cookie-based session identification.

The welcome-file list chooses index.jsp when the application root is requested. It does not make every unknown URL a welcome-page route. Servlet/filter/listener annotations register the Java components in this project; they need not all be duplicated in web.xml.

Create the file at src/main/webapp/WEB-INF/web.xml if the simple Maven wizard did not generate it. Configure the Eclipse module Path independently. A present web.xml or extracted WAR directory alone does not prove successful application startup.

<details>
<summary>Supporting code examples — web.xml</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
w10_wb/src/main/webapp/WEB-INF/web.xml

```


```txt
<?xml version="1.0" encoding="UTF-8"?>

```


```txt
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
         version="6.0">

```


```txt
<display-name>w10_wb MySQL Learning Portal</display-name>

```


```txt
<session-config>
    <session-timeout>20</session-timeout>
</session-config>

```


```txt
<cookie-config>
    <http-only>true</http-only>
</cookie-config>

```


```txt
<tracking-mode>COOKIE</tracking-mode>

```


```txt
<welcome-file-list>
    <welcome-file>index.jsp</welcome-file>
</welcome-file-list>

```


```txt
http://localhost:8080/w10_wb/

```


```txt
@WebServlet("/login")
@WebServlet("/signup")
@WebFilter("/*")
@WebListener

```

</details>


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

**Role: the portal's public welcome screen.** The page directive sets HTML/UTF-8; the HTML head sets title, viewport and the style.css link. The context-path expression prefixes URLs so navigation still works under /w10_wb or /w10.

The header/badge identifies the course. The navigation links open the welcome page, sign-up, login, common learning list and dashboard. Cards introduce the registration → login → learning-list → progress workflow. A button-styled anchor is still a navigation link, not a form submission.

This page does not validate a password, query MySQL or create a session login. Sign-up/login functions run through their respective Servlets and JSP forms. The dashboard link is checked by CommonFilter. index.jsp must remain distinct from signup.jsp: if sign-up displays only the welcome cards, inspect the actual signup.jsp file and the SignupServlet forward path.

<details>
<summary>Supporting code examples — index.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/

```


```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

```


```txt
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

```


```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">

```


```txt
/w10_wb/style.css

```


```txt
<header>
    <span class="badge">
        JAVA APPLICATION · WEEK 10 · MySQL
    </span>
    <h1>나의 JAVA 학습 포털</h1>
</header>

```


```txt
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.context

```

</details>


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

**Role: registration input form.** This JSP renders the form forwarded by SignupServlet; it does not insert rows itself. The page directive and meta charset support Korean input/output, and the context path prefixes the stylesheet and form action.

The POST form targets /signup. Its input names must exactly match the Servlet parameters: userId, displayName, className, password and confirmPassword. The hidden csrf input sends the session token. The error block conditionally displays requestScope.error through c:out.

required, input lengths and pattern/minlength attributes help the browser guide users. The password minimum of eight is also enforced in SignupServlet, because browser validation can be bypassed. Password fields mask the display; masking is not hashing or encryption. Java's Passwords helper performs hashing on the server.

Complete the form, submit it, and expect a redirect to login with a registration-success message. Wrong confirmation or duplicate ID returns the form and must not create extra member/progress rows. Keep this actual form in signup.jsp; copying index.jsp into it removes the inputs even though the Servlet mapping is correct.

<details>
<summary>Supporting code examples — signup.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
src/main/webapp/WEB-INF/views/signup.jsp

```


```txt
http://localhost:8080/w10_wb/signup

```


```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

```


```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">

```


```txt
/w10_wb/style.css

```


```txt
<p class="error" role="alert">
    <c:out value="${requestScope.error}"/>
</p>

```


```txt
req.setAttribute("error", "이미 사용 중인 아이디입니다.");

```


```txt
<form method="post"
      action="${pageContext.request.contextPath}/signup">

```


```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope

```


```txt
<input type="password"
       name="password"
       minlength="8"
       maxlength="128"
       required>

```


```txt
<input type="password"
       name="confirmPassword"
       minlength="8"
       maxlength="128"
       required>

```


```txt
password == null
        || password.length() < 8
        || password.length() > 128

```

</details>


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

**Role: login input and feedback.** LoginServlet forwards GET requests to this JSP and forwards failed POST requests with a request error.

The registered=1 parameter condition displays a sign-up success message. This parameter controls text only and does not grant login. A nonempty requestScope.error is escaped with c:out and shown as an error message.

The POST form sends userId, password and csrf to /login. Input names must match LoginServlet. The password field masks characters on screen, and autocomplete attributes guide the browser; they do not verify credentials. LoginServlet and PortalDao perform verification.

The sample student / Java1234! account must first be registered in the web form. It is not created by the setup SQL and is unrelated to the MySQL week10_app account. Links let a new student reach registration and return to the learning example. On success, redirect opens the dashboard; on database failure inspect the logged SQLException rather than editing this JSP.

<details>
<summary>Supporting code examples — login.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/login

```


```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

```


```txt
<c:if test="${param.registered == '1'}">
    <p class="success">
        회원가입이 완료되었습니다. 로그인하세요.
    </p>
</c:if>

```


```txt
/w10_wb/login?registered=1

```


```txt
<p class="error" role="alert">
    <c:out value="${requestScope.error}"/>
</p>

```


```txt
req.setAttribute(
        "error", "아이디 또는 비밀번호를 확인하세요.");

```


```txt
<form method="post"
      action="${pageContext.request.contextPath}/login">

```


```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope.csrf}">

```


```txt
<input name="userId"
       maxlength="40"
       required
       autocomplete="username">

```


```txt
String userId = req.getParameter("userId");

```


```txt
<input type="password"
       name="password"
       maxlength="128"
       required
       autocomplete="current-password">

```


```txt
String password = req.getParameter("password");

member = PortalDao.authenticate(userId, password);

```


```txt
<button type="submit">로그인</button>

```


```txt
<a href="${pageContext.request.contextPath}/signup">
    새 계정으로 회원가입
</a>

```

</details>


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

**Role: display common learning items supplied by ItemsServlet.** requestScope.items contains a List of Maps. c:forEach loops over the list; expressions such as item.itemId, item.title and item.description read the corresponding Map keys. c:out escapes database text when rendering it into HTML.

The HTML table's headings describe the columns. A c:if empty check provides a clear message when no items are returned. A successful fresh setup normally shows three rows. Navigation uses the application context path, so the same JSP works after changing the deployment context.

There is no JDBC query in this view. ItemsServlet calls PortalDao.items and forwards the results. A 503 response occurs before normal view rendering when the DAO fails; changing table markup cannot fix missing DB variables or SELECT privileges. The list is shared course content, whereas home.jsp shows the authenticated member's individual progress.

<details>
<summary>Supporting code examples — items.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/items

```


```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

```


```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">

```


```txt
<table>
    <thead>
        <tr>
            <th>번호</th>
            <th>학습 항목</th>
            <th>설명</th>
        </tr>
    </thead>

    <tbody>
        <!-- 조회 결과를 반복 출력 -->
    </tbody>
</table>

```


```txt
<c:forEach var="item" items="${requestScope.items}">
    <tr>
        <td><c:out value="${item.itemId}"/></td>
        <td><c:out value="${item.title}"/></td>
        <td><c:out value="${item.description}"/></td>
    </tr>
</c:forEach>

```


```txt
items="${requestScope.items}"

```


```txt
req.setAttribute("items", PortalDao.items());

```


```txt
<c:out value="${item.title}"/>

```


```txt
<c:if test="${empty requestScope.items}">
    <p>등록된 학습 항목이 없습니다.</p>
</c:if>

```

</details>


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

**Role: render the member directory and the logged-in member's learning dashboard.** Session attributes identify the member and provide displayName/className. Request attributes carry the current query result, search keyword and progress counts. They have different lifetimes: request data is prepared again for each page request, while session data persists until timeout or logout.

The logout control is a POST form containing csrf. The member search form uses GET /dashboard with a keyword field, making the current search visible in the URL. An empty keyword or the all-members link shows the complete directory. c:forEach displays members and memberCount; the empty-state branch explains zero matches.

The personal section displays total, completed, inProgress and the remaining count, then loops through rows for title/statusLabel. These rows were selected with the session loginUser, so searching another member does not change this section's owner.

Use c:out for member names, classes, keywords and database titles. The JSP displays progress but does not update it; perform Step 7's controlled UPDATE in Workbench as administrator to observe changes.

<details>
<summary>Supporting code examples — home.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/dashboard

```


```txt
<h2>
    <c:out value="${sessionScope.displayName}"/>님,
    환영합니다!
</h2>

<p>
    아이디: <c:out value="${sessionScope.loginUser}"/>
    · 반: <c:out value="${sessionScope.className}"/>
</p>

```


```txt
<form method="post"
      action="${pageContext.request.contextPath}/logout">

    <input type="hidden"
           name="csrf"
           value="${sessionScope.csrf}">

    <button type="submit">로그아웃</button>
</form>

```


```txt
<form method="get"
      action="${pageContext.request.contextPath}/dashboard">

    <label>
        회원 검색 (아이디·이름·반)

        <input name="keyword"
               maxlength="80"
               value="<c:out value='${requestScope.keyword}'/>"
               placeholder="예: student 또는 JAVA A반">
    </label>

    <button type="submit">검색</button>

    <a href="${pageContext.request.contextPath}/dashboard">
        전체 목록
    </a>
</form>

```


```txt
/w10_wb/dashboard?keyword=learner2

```


```txt
String keyword = req.getParameter("keyword");

```


```txt
value="<c:out value='${requestScope.keyword}'/>"

```


```txt
<p>
    조회 결과:
    <c:out value="${requestScope.memberCount}"/>명
</p>

```


```txt
<c:forEach var="member" items="${requestScope.members}">
    <tr>
        <td><c:out value="${member.userId}"/></td>
        <td><c:out value="${member.displayName}"/></td>
        <td><c:out value="${member.className}"/></td>
    </tr>
</c:forEach>

```


```txt
<c:if test="${empty requestScope.members}">
    <p>검색 결과가 없습니다.</p>
</c:if>

```


```txt
<c:out value="${requestScope.total}"/>
<c:out value="${requestScope.completed}"/>
<c:out value="${requestScope.inProgress}"/>

```


```txt
<c:forEach var="row" items="${requestScope.rows}">
    <tr>
        <td><c:out value="${row.itemId}"/></td>
        <td><c:out value="${row.title}"/></td>
        <td><c:out value="${row.statusLabel}"/></td>
    </tr>
</c:forEach>

```

</details>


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

**Role: one output page for the request-method experiment.** The page directive, JSTL declaration and head establish UTF-8 HTML and CSS. requestScope.method and requestScope.name are the values set by EchoServlet or FlowServlet. c:out escapes these values.

The GET form and POST form both submit a name input to the /echo Servlet URL. Try changing each default value. GET exposes the query value in the address bar; POST puts the form data in the request body. Both are read through getParameter on the server. The form method attribute selects the request method; the method attribute shown on the page is a result value.

The forward and redirect links target /flow and /flow?mode=redirect. Compare the displayed values and browser address to see whether request attributes survived. The login link returns to the real application workflow. echo.jsp is stored under WEB-INF/views and should be reached through a Servlet, rather than by entering its filesystem path in the browser.

<details>
<summary>Supporting code examples — echo.jsp</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
http://localhost:8080/w10_wb/echo

```


```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

```


```txt
<p>
    요청 메서드:
    <c:out value="${requestScope.method}" />
</p>

<p>
    이름:
    <c:out value="${requestScope.name}" />
</p>

```


```txt
req.setAttribute("method", req.getMethod());
req.setAttribute("name", name == null ? "방문자" : name);

```


```txt
<form method="get"
      action="${pageContext.request.contextPath}/echo">

    <label>
        GET 이름
        <input name="name" value="홍길동">
    </label>

    <button>GET 전송</button>
</form>

```


```txt
/w10_wb/echo?name=홍길동

```


```txt
요청 메서드: GET
이름: 홍길동

```


```txt
<form method="post"
      action="${pageContext.request.contextPath}/echo">

    <label>
        POST 이름
        <input name="name" value="김학생">
    </label>

    <button>POST 전송</button>
</form>

```


```txt
요청 메서드: POST
이름: 김학생

```


```txt
String name = req.getParameter("name");

```


```txt
<a href="${pageContext.request.contextPath}/flow">
    Forward 실험
</a>

<a href="${pageContext.request.contextPath}/flow?mode=redirect">
    Redirect 실험
</a>

```


```txt
value="홍길동"
value="김학생"

```

</details>


### 4-23. src/main/webapp/style.css


```css
@charset "UTF-8";

* {
	box-sizing: border-box;
}

body {
	margin: 0;
	background: #f1f5fb;
	color: #18243c;
	font: 17px/1.65 "Malgun Gothic", system-ui, sans-serif;
}

header {
	background: #173d8f;
	color: white;
	padding: 24px max(24px, calc(( 100% - 960px)/2));
}

header h1 {
	margin: 6px 0;
}

main {
	max-width: 1008px;
	margin: 32px auto;
	padding: 0 24px;
}

.card {
	background: white;
	border: 1px solid #dce4f0;
	border-radius: 18px;
	padding: 28px;
	margin-bottom: 22px;
	box-shadow: 0 8px 24px #173d8f09;
}

.form-card {
	max-width: 600px;
	margin-left: auto;
	margin-right: auto;
}

h1, h2 {
	line-height: 1.3;
}

label {
	display: block;
	margin: 16px 0;
}

input {
	display: block;
	width: 100%;
	padding: 12px;
	border: 1px solid #a4b5ce;
	border-radius: 8px;
	font: inherit;
}

button, .button {
	display: inline-block;
	background: #245bd6;
	color: white;
	border: 0;
	border-radius: 8px;
	padding: 12px 22px;
	font: inherit;
	text-decoration: none;
	cursor: pointer;
}

a {
	color: #245bd6;
}

nav {
	margin-bottom: 24px;
	display: flex;
	gap: 20px;
	flex-wrap: wrap;
}

.error {
	color: #af1834;
}

.success {
	color: #12643b;
}

.badge {
	font-size: 14px;
	letter-spacing: .1em;
}

table {
	width: 100%;
	border-collapse: collapse;
}

td, th {
	text-align: left;
	border-bottom: 1px solid #dce4f0;
	padding: 12px;
}

.grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
	gap: 18px;
}

.metric {
	font-size: 32px;
	font-weight: bold;
	color: #173d8f;
}

footer, .muted {
	color: #576984;
}

```

**Role: shared presentation for all JSP screens.** CSS changes layout and appearance; it does not register members or query MySQL.

The UTF-8 declaration supports the file's text. The universal box-sizing rule includes padding/borders in element dimensions. body sets font, colors and spacing; header/main constrain the content region. Cards and grid selectors arrange the welcome panels. nav lays out links; form/label/input/button selectors make data-entry controls readable. The button class also styles navigation anchors.

Error and badge rules visually distinguish feedback and status. Table rules format headings, cells and row separators. Metric/status styles present progress counts. Footer styling distinguishes supporting notes. Responsive rules adjust layouts for narrow screens.

Read each selector as “which HTML elements receive these properties.” A class selector such as .card applies to elements whose class attribute contains that value. Padding is inside a box; margin is outside. The stylesheet link is context-path-aware, so inspect that URL if a page appears unstyled. Browser caching may require a refresh after editing CSS.

<details>
<summary>Supporting code examples — style.css</summary>


These excerpts illustrate the complete file above. Use the full file when creating the project; do not paste every excerpt consecutively into it.


```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">

```


```txt
선택자 {
    속성: 값;
}

```


```txt
body {
    background: #f1f5fb;
}

```


```txt
* {
    box-sizing: border-box;
}

```


```txt
body {
    margin: 0;
    background: #f1f5fb;
    color: #18243c;
    font: 17px/1.65 "Malgun Gothic", system-ui, sans-serif;
}

```


```txt
header {
    background: #173d8f;
    color: white;
    padding: 24px max(24px, calc((100% - 960px) / 2));
}

```


```txt
main {
    max-width: 1008px;
    margin: 32px auto;
    padding: 0 24px;
}

```


```txt
.card {
    background: white;
    border: 1px solid #dce4f0;
    border-radius: 18px;
    padding: 28px;
    margin-bottom: 22px;
    box-shadow: 0 8px 24px #173d8f09;
}

```


```txt
<section class="card">
    ...
</section>

```


```txt
.form-card {
    max-width: 600px;
    margin-left: auto;
    margin-right: auto;
}

```


```txt
<section class="card form-card">

```


```txt
label {
    display: block;
    margin: 16px 0;
}

input {
    display: block;
    width: 100%;
    padding: 12px;
    border: 1px solid #a4b5ce;
    border-radius: 8px;
    font: inherit;
}

```


```txt
button, .button {
    background: #245bd6;
    color: white;
    border-radius: 8px;
    padding: 12px 22px;
    cursor: pointer;
}

```


```txt
<button type="submit">가입하기</button>

<a class="button" href="...">로그인 시작</a>

```


```txt
nav {
    margin-bottom: 24px;
    display: flex;
    gap: 20px;
    flex-wrap: wrap;
}

```


```txt
.error {
    color: #af1834;
}

.success {
    color: #12643b;
}

```


```txt
footer, .muted {
    color: #576984;
}

```


```txt
table {
    width: 100%;
    border-collapse: collapse;
}

td, th {
    text-align: left;
    border-bottom: 1px solid #dce4f0;
    padding: 12px;
}

```


```txt
.grid {
    display: grid;
    grid-template-columns:
        repeat(auto-fit, minmax(200px, 1fr));
    gap: 18px;
}

```


```txt
.metric {
    font-size: 32px;
    font-weight: bold;
    color: #173d8f;
}

```

</details>


### Step 5. Run the service, register members, and verify the screens

**First inspect the actual deployment Path.** Double-click Tomcat in Servers → select the **Modules** tab at the bottom of the server editor → locate w10_wb → check its **Path**. Use /w10_wb for this workbook. If it still says /w10, edit the module path or remove/re-add the module after correcting Context root. The project label alone does not determine the URL.

1. Save all files → Maven Update → Project Clean.
2. Servers → right-click Tomcat → Add and Remove… → add w10_wb. Avoid two applications with the same context path.
3. Start Tomcat. Check Started/Synchronized and its Java 21 startup log. Open `http://localhost:8080/w10_wb/`. If your Modules Path differs, use that actual path.
4. Open `http://localhost:8080/w10_wb/signup`. A fresh database has no website members, so register before logging in. The screen must contain an actual form, not only welcome-page cards.

| ID | Password and confirmation | Name | Class |
| --- | --- | --- | --- |
| student | Java1234! | JAVA 학습자 | JAVA A반 |
| learner2 | Java1234! | 두번째 학습자 | JAVA B반 |

5. Submit student first. Expect a redirect to the login screen with a success message. In Workbench, SELECT user_id, display_name, class_name FROM members shows one member; SELECT COUNT(*) FROM learning_progress returns 3 in a fresh database. Java creates the stored password hash automatically.
6. Register learner2. Fresh counts become 2 members and 6 progress rows. If old data exists, verify an increment of one member and three rows per successful registration.
7. Test duplicate ID and mismatching confirmation. Neither failure should add rows. If student already exists, use its existing password or a new fictional ID.
8. Try student / wrong-password, then sign in with the password actually chosen at registration.
9. On /dashboard, an empty keyword shows all members. Search learner2, 두번째 학습자 or JAVA B반: only matching member rows appear. Search an absent value: the zero-result message appears. Clear the keyword or use the all-members link to restore the directory.
10. Confirm that the signed-in name and personal progress remain student's even when searching learner2. /items shows three common learning items. Both newly registered members start with **0 completed, 0 in progress, 3 not started**.
11. Log out. Direct /dashboard and /home requests must redirect to login. GET /logout returns 405; POST without a valid CSRF token returns 403.
12. Stop/start Tomcat and sign in again with the registered member. MySQL preserves the member; no SQL password INSERT is needed.

**Same Windows/Eclipse and browser checkpoints as the Korean workbook (in order):**



<details>
<summary>Screenshots — Step 5</summary>


**Checkpoint 1**

[Configuration screenshot 35 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 2**

[Configuration screenshot 36 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 3**

[Configuration screenshot 37 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 4**

[Configuration screenshot 38 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 5**

[Configuration screenshot 39 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)

**Checkpoint 6**

[Configuration screenshot 40 — Notion](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
</details>

### Step 6. Build a WAR and deploy to external Tomcat on Windows

In Eclipse, right-click the project → Run As → Maven build…. **Name** can be a descriptive label such as “w10 workbook WAR build”; **Goals** must contain `clean package`. Name labels a saved launch configuration; it is not the Maven command. Base directory must be the project folder containing pom.xml, and JRE must be JDK 21. Run and check BUILD SUCCESS and target/w10.war.

Alternatively run the build command below in Command Prompt with Maven installed. BUILD SUCCESS creates the archive; it does not start a server.

Before using an external Tomcat, stop Eclipse's Tomcat to release port 8080. Create Tomcat/bin/setenv.bat using the script below, replacing JDK/Tomcat paths with your actual installation paths. Set both JAVA_HOME and JRE_HOME so an older Java 12 setting does not take precedence. Register DB variables here as well: Eclipse's launch Environment applies only to Eclipse's Tomcat process.

With Tomcat stopped, copy target/w10.war to Tomcat/webapps/w10.war. If replacing an old extracted w10 directory, first confirm it contains deployment copies rather than files you edited directly. Preserve the original project. Start from Tomcat/bin using catalina.bat run so startup errors remain visible.

**The external WAR is named w10.war, so its default URL is `http://localhost:8080/w10/login`. Eclipse's /w10_wb Modules Path is a separate deployment setting.** Check Java 21, application startup and the 8080 connector in the console. An extracted folder does not prove that filters/listeners started. This WAR runs inside Tomcat; it is not started with java -jar w10.war.

**Build, environment script and server command — in order:**


```shell
java -version
javac -version
mvn -version
mvn clean package
```


```shell
@echo off
set "JAVA_HOME=C:\Programs\devtools\java\jdk-21.0.10.7"
set "JRE_HOME=%JAVA_HOME%"
set "W10_DB_URL=jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
set "W10_DB_USER=week10_app"
set "W10_DB_PASSWORD=1234"
```


```shell
catalina.bat run
```

### Step 7. Observe database changes

Run data/observe.sql below in Workbench as an administrator after registering both members. Refresh /items to see the changed common title. Refresh student's dashboard to see two completed items. learner2 should still show zero completed.

The application account intentionally has no UPDATE permission; the observation SQL is an administrator exercise. Use the restoration statements at the end to return the sample values. Search and refresh must not change the owner of personal learning records.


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
| w10_wb source ZIP and result table | Include pom.xml, SQL, complete source; exclude private DB credentials |

Hide passwords, hashes, and database credentials in screenshots. Record test name, URL/input, observed result, and pass/fail. Suggested weighting: behavior 50%, database/session distinction 20%, request flow explanation 20%, reproducible submission 10%.

### Troubleshooting

| Symptom | Check and recovery |
| --- | --- |
| ERR\_CONNECTION\_REFUSED | Tomcat Started, correct port, no duplicate server |
| 404 /w10_wb (Eclipse) or /w10 (external WAR) | Correct WAR/context/module; inspect deployment failures |
| 503 | Inspect the logged SQLException: verify MySQL service, javaapp_week10_portal, environment variable names/values, actual DB password, and SELECT/INSERT grants. Run SHOW GRANTS FOR 'week10_app'@'localhost' as administrator. |
| No suitable driver | Check Connector/J in WEB-INF/lib and explicit driver loading in Db.open. |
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

Revision verification: <b>26 checks passed</b> on Linux / Java 21 / Tomcat 10.1.62 / MySQL 8.0.46. Verified empty-member setup, web registration, automatic password handling, login/search, and login after DB/Tomcat restart; refreshed all nine screenshots. [Revision verification record](https://github.com/itlects/2026-2_javaapp/blob/main/Week10/w10-mysql/docs/verification-signup.json). The earlier 53-check report is retained as a baseline for the previous setup. Windows/Eclipse GUI was not directly executed.
