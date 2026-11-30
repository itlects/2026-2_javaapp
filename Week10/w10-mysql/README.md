# w10 — Week 9 screens implemented with MySQL

Final Week 10 workbook project. Maven artifact/name/context: **w10**; packaging: WAR.
Repository directory `Week10/w10-mysql`; source ZIP root `w10/`.

- Windows 10; JDK 21; Eclipse Enterprise 2025-09; Tomcat 10.1; MySQL 8.0.46; Workbench 8.
- Registration with PBKDF2 passwords; login/session/logout; shared learning list; authenticated member search/list; personal learning progress.
- `/dashboard`: no keyword = all members, keyword = ID/name/class substring matches; no password data is returned.
- New database `javaapp_week10_portal` avoids changing the earlier schema.
- Run `data/setup.sql` as local administrator; set W10_DB_URL, W10_DB_USER, W10_DB_PASSWORD for Tomcat.
- Seed web logins: student / Java1234!, learner2 / Java1234!.
- `mvn clean package`, then deploy `target/w10.war` to Tomcat; open `http://localhost:8080/w10/`.
- Existing `Week10/w10` is the no-DB basic example; `Week10/learning-portal` is the earlier login-only example. Import only the intended w10 into a workspace and deploy a single /w10 context.

Complete manual creation, Windows deployment, SQL, full source and screen-by-screen checks:

- [한글 워크북](docs/workbook-ko.md)
- [English workbook](docs/workbook-en.md)
- [Verification](docs/verification.json)

UI strings and screenshots are shared Korean examples for UTF-8 practice.
