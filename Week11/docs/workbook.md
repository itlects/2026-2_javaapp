## 개발환경

| 항목 | 기준 |
|---|---|
| PC·IDE | Windows 10 · Eclipse Enterprise 2025-09 |
| Java·서버 | JDK 21 · Tomcat 10.1.x |
| DB·관리 도구 | MySQL Community Server 8.0.46 · MySQL Workbench 8 |
| 프로젝트 | Maven WAR · `member-crud` · UTF-8 |
| 라이브러리 | Servlet 6.0.0 · Connector/J 9.4.0 · JSTL API 3.0.0 / 구현 3.0.1 |

**접속 주소:** `http://localhost:8080/member-crud/members`  
Servers에서 확인한 실제 Context root가 다르면 `member-crud` 부분을 그 값으로 바꿉니다. `/members`만 입력하면 앱 경로가 빠집니다.

**학습 순서:** 준비 → 전체 소스 작성 → 등록 복습 → **수정** → 검색 복습 → **삭제** → 검증.

### 10주차와 무엇이 다른가?

| 구분 | 10주차에서 학습 | 11주차에서 집중 학습 |
|---|---|---|
| 이미 익힌 기능 | 회원가입·로그인·회원 조회·검색 | 등록·조회·검색은 짧게 복습 |
| 새 핵심 | DAO로 DB 입출력 | **기존 회원 수정·선택한 회원 삭제** |
| 결과 확인 | 저장·출력된 값 확인 | **수정 전후 id 비교·삭제 후 0행 확인** |

이 워크북은 **별도 `member-crud` 프로젝트**입니다. 10주차의 `wb10`/`w10`/`learning-portal` 프로젝트에 코드를 섞지 않습니다. 10주차는 아이디·이름·반 중심이고, 11주차는 `id·name·email·phone` 구조입니다. `PortalDao`를 덮어쓰거나 10주차 DB에 이 SQL을 실행하지 마세요.

<table-of-contents />

## 구현 화면 미리보기

아래 그림은 제공 JSP·CSS의 문구와 필드를 기준으로 만든 **화면 구성 예시**입니다. DB 실행 캡처가 아닙니다. 그림의 id=3을 코드에 고정하지 말고 **본인이 등록한 회원의 실제 id**를 사용하세요.

![시작 화면: 초기 회원 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/01-list.png)

<toggle>
기존 전체 화면 모음 — 목록·등록·수정·중복 안내

<image source="notion-file-block://119fb7dc-9ddc-433b-8095-459d269f85df/c5642b63-55c6-4d5a-b3b9-de1265f9577c?space_id=9c54d494-545a-4e4a-b3fc-6d5950da8561&name=week11-crud-screens.png">
회원 목록·등록·수정·중복 이메일 안내의 구현 목표
</image>
</toggle>

## 1단계. 실행 준비

1. 11주차 프로젝트 ZIP을 내려받고 `Week11/member-crud`의 `pom.xml`을 확인합니다.
2. Workbench에서 `sql/01_schema.sql`을 관리자 계정으로 실행합니다. DB 이름은 `javaapp_week11`입니다.
3. `src/main/resources/db.properties`의 URL·계정·비밀번호를 확인합니다. **11주차는 이 파일에서 설정**하므로 10주차의 환경변수 입력을 반복하지 않습니다.
4. Eclipse에서 Import → Maven → Existing Maven Projects로 가져오고 Maven Update를 실행합니다.
5. Run on Server로 실행한 뒤 `http://localhost:8080/member-crud/members`에 접속합니다.

**완료 확인:** 김자바·이서블릿이 보이면 초기 SELECT까지 성공했습니다. 이미 실습한 DB라면 기존 회원이 더 있을 수 있습니다.

<toggle>
처음 준비하거나 실행이 안 될 때 — JDK·Tomcat·DB·Import 상세


### 준비 1. JDK·Tomcat 등록

1. Eclipse를 실행하고 <code>Window → Preferences → Java → Installed JREs → Add → Standard VM</code>에서 JDK 21 폴더를 등록한 뒤 기본값으로 선택합니다.
2. <code>Java → Compiler</code>를 21로 설정합니다. <code>General → Workspace → Text file encoding</code>은 UTF-8로 지정합니다.
3. Tomcat 10.1 Windows ZIP을 내려받아 <code>C:\dev\apache-tomcat-10.1</code>에 풉니다. <code>Window → Preferences → Server → Runtime Environments → Add → Apache Tomcat v10.1</code>에서 해당 폴더와 JDK 21을 지정합니다.
4. <code>Window → Show View → Servers</code>를 엽니다. 서버가 없으면 새 Tomcat 10.1 서버를 만들고 Runtime을 선택합니다. Tomcat 항목이 없다면 Enterprise Java and Web Developers 배포판인지 확인합니다.

### 준비 2. 데이터베이스 생성

1. Workbench에서 로컬 관리자 연결을 열고 Server 버전이 8.0.46인지 확인합니다.
2. 프로젝트 <code>sql/01_schema.sql</code>을 열어 전체 실행합니다. 전용 DB <code>javaapp_week11</code>과 로컬 실습 계정 <code>javaapp11</code>이 만들어집니다. 다른 주차 DB는 삭제하지 않습니다.
3. 결과에서 초기 회원 김자바와 이서블릿을 확인합니다. 처음 실행한 DB에서는 2행입니다. 재실행 시 같은 이메일은 추가하지 않습니다.
4. <code>src/main/resources/db.properties</code>의 URL, 사용자명, 비밀번호를 SQL 계정과 맞춥니다. 기존 동명 계정이 있다면 관리자에게 비밀번호를 확인하세요. SQL 재실행만으로 기존 계정의 비밀번호가 바뀌지는 않습니다.

### 준비 3. Eclipse에서 프로젝트 가져오기

1. ZIP 압축을 풉니다. <code>File → Import → Maven → Existing Maven Projects</code>에서 <code>Week11/member-crud</code>를 선택합니다. pom.xml이 보여야 합니다.
2. 프로젝트 우클릭 <code>Maven → Update Project</code>를 실행합니다. 최초 실행에는 Maven Central 인터넷 연결이 필요합니다.
3. <code>Properties → Java Build Path</code>에서 JRE System Library가 JavaSE-21인지 확인합니다. <code>Targeted Runtimes</code>에서 Tomcat 10.1을 선택합니다.
4. <code>Project Facets</code>는 Java 21 / Dynamic Web Module 6.0으로 확인합니다. <code>Web Project Settings</code>에서 Context root를 <code>member-crud</code>로 지정합니다. 메뉴가 없으면 Maven Update 후 확인합니다.
5. 프로젝트 우클릭 <code>Run As → Run on Server</code>로 실행하고 <code>http://localhost:8080/member-crud/members</code>를 엽니다. Servers의 Add and Remove로 앱이 추가되었는지 확인합니다.
6. 목록에 2명이 보이면 DB 연결과 SELECT까지 성공한 것입니다. 수정 후 브라우저만 새로고침하지 말고 필요 시 Servers → Publish를 실행합니다.

명령행 Maven이 설치되어 있다면 프로젝트 폴더에서 <code>mvn clean package</code>로 WAR를 생성할 수도 있습니다. 생성된 <code>target/member-crud.war</code>를 Tomcat의 webapps에 넣는 방식과 Eclipse 서버 배포 방식 중 하나만 사용하세요.


</toggle>

## 2단계. 전체 소스 작성·확인

**Import한 경우:** 파일을 다시 만들지 말고, 아래 경로와 자신의 파일을 비교합니다.  
**직접 작성하는 경우:** 빈 Maven WAR 프로젝트를 `member-crud`로 만들고 아래 12개 파일을 순서대로 작성합니다. Java 패키지는 `edu.week11`입니다. 필요한 파일만 펼쳐 전체 코드를 복사하세요.

| 기능 | 찾아볼 코드 |
|---|---|
| 수정 폼 표시 | DAO의 `findById` → Servlet의 `case "edit"` → `form.jsp` |
| 수정 저장 | DAO의 `update` → Servlet의 `action=save`에서 id 유무 분기 |
| 삭제 | `list.jsp`의 POST 폼·confirm → Servlet의 `action=delete` → DAO의 `delete` |
| 공통 | CSRF hidden 필드와 검증 코드는 유지 |

<toggle heading="h3">
2-01. pom.xml

의존성을 입력한 뒤 Maven Update를 실행합니다.

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>edu.week11</groupId>
    <artifactId>member-crud</artifactId>
    <version>1.0.0</version>
    <packaging>war</packaging>
    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency>
            <groupId>jakarta.servlet</groupId>
            <artifactId>jakarta.servlet-api</artifactId>
            <version>6.0.0</version>
            <scope>provided</scope>
        </dependency>
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <version>9.4.0</version>
        </dependency>
        <dependency>
            <groupId>jakarta.servlet.jsp.jstl</groupId>
            <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
            <version>3.0.0</version>
        </dependency>
        <dependency>
            <groupId>org.glassfish.web</groupId>
            <artifactId>jakarta.servlet.jsp.jstl</artifactId>
            <version>3.0.1</version>
        </dependency>
    </dependencies>
    <build>
        <finalName>member-crud</finalName>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.13.0</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-war-plugin</artifactId>
                <version>3.4.0</version>
            </plugin>
        </plugins>
    </build>
</project>
```
</toggle>

<toggle heading="h3">
2-02. sql/01_schema.sql

Workbench 관리자 연결에서 실행합니다.

```sql
-- MySQL Workbench: 관리자 연결에서 한 번 실행합니다. 기존 DB는 삭제하지 않습니다.
CREATE DATABASE IF NOT EXISTS javaapp_week11
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER IF NOT EXISTS 'javaapp11'@'localhost' IDENTIFIED BY 'Local11!Change';
GRANT SELECT, INSERT, UPDATE, DELETE ON javaapp_week11.* TO 'javaapp11'@'localhost';
USE javaapp_week11;
CREATE TABLE IF NOT EXISTS members (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL DEFAULT '',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO members (name, email, phone)
SELECT '김자바', 'java@example.com', '010-1111-2222'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='java@example.com');
INSERT INTO members (name, email, phone)
SELECT '이서블릿', 'servlet@example.com', '010-3333-4444'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='servlet@example.com');
SELECT * FROM members ORDER BY id;
-- 이미 존재하는 계정의 비밀번호는 CREATE USER IF NOT EXISTS로 변경되지 않습니다.
```
</toggle>

<toggle heading="h3">
2-03. src/main/resources/`db.properties`

비밀번호를 바꿨다면 이 설정도 동일하게 변경합니다.

```javascript
# 로컬 수업 전용 계정. 실제 서비스 비밀정보를 이 파일에 저장하지 마세요.
db.url=jdbc:mysql://localhost:3306/javaapp_week11?connectionTimeZone=Asia/Seoul&characterEncoding=UTF-8
db.user=javaapp11
db.password=Local11!Change
```
</toggle>

<toggle heading="h3">
2-04. src/main/java/edu/week11/`Member.java`

DTO에는 SQL을 넣지 않습니다.

```java
package edu.week11;

// DTO: 요청 계층과 DB 계층 사이에서 회원 정보를 전달합니다.
public class Member {
    private long id;
    private String name;
    private String email;
    private String phone;

    public Member(long id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
```
</toggle>

<toggle heading="h3">
2-05. src/main/java/edu/week11/`DB.java`

Connection은 DAO가 try 블록에서 닫습니다.

```java
package edu.week11;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DB {
    private static final Properties CONFIG = new Properties();

    static {
        try (InputStream in = DB.class.getResourceAsStream("/db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties가 없습니다.");
            }
            CONFIG.load(in);
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DB() { }

    public static Connection open() throws SQLException {
        return DriverManager.getConnection(
            CONFIG.getProperty("db.url"),
            CONFIG.getProperty("db.user"),
            CONFIG.getProperty("db.password")
        );
    }
}
```
</toggle>

<toggle heading="h3">
2-06. src/main/java/edu/week11/`MemberDao.java`

findAll은 검색과 목록을 겸합니다. 빈 검색어는 모든 행을 조회합니다. LIKE의 %와 \_는 와일드카드로 동작합니다.

```java
package edu.week11;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDao {
    private Member map(ResultSet rs) throws SQLException {
        return new Member(rs.getLong("id"), rs.getString("name"),
            rs.getString("email"), rs.getString("phone"));
    }

    public List<Member> findAll(String keyword) throws SQLException {
        String sql = "SELECT id, name, email, phone FROM members "
            + "WHERE name LIKE ? OR email LIKE ? ORDER BY id DESC";
        List<Member> members = new ArrayList<>();
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    members.add(map(rs));
                }
            }
        }
        return members;
    }

    public Member findById(long id) throws SQLException {
        String sql = "SELECT id, name, email, phone FROM members WHERE id=?";
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public int insert(Member m) throws SQLException {
        String sql = "INSERT INTO members(name, email, phone) VALUES (?, ?, ?)";
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getPhone());
            return ps.executeUpdate();
        }
    }

    public int update(Member m) throws SQLException {
        String sql = "UPDATE members SET name=?, email=?, phone=? WHERE id=?";
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getPhone());
            ps.setLong(4, m.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(long id) throws SQLException {
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement("DELETE FROM members WHERE id=?")) {
            ps.setLong(1, id);
            return ps.executeUpdate();
        }
    }
}
```
</toggle>

<toggle heading="h3">
2-07. src/main/java/edu/week11/`MemberServlet.java`

모든 변경 요청은 토큰을 검사합니다. 수정/삭제 대상이 없으면 404를 반환합니다.

```java
package edu.week11;

import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/members")
public class MemberServlet extends HttpServlet {
    private final MemberDao dao = new MemberDao();

    private String value(HttpServletRequest req, String key) {
        String text = req.getParameter(key);
        return text == null ? "" : text.trim();
    }

    private long id(HttpServletRequest req) {
        long id = Long.parseLong(value(req, "id"));
        if (id <= 0) {
            throw new IllegalArgumentException("잘못된 회원 번호");
        }
        return id;
    }

    private void token(HttpServletRequest req) {
        HttpSession session = req.getSession();
        if (session.getAttribute("csrf") == null) {
            session.setAttribute("csrf", UUID.randomUUID().toString());
        }
    }

    private void form(HttpServletRequest req, HttpServletResponse resp, Member m)
            throws ServletException, IOException {
        req.setAttribute("member", m);
        req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Cache-Control", "no-store");
        token(req);
        try {
            switch (value(req, "action")) {
                case "new" -> form(req, resp, new Member(0, "", "", ""));
                case "edit" -> {
                    Member m = dao.findById(id(req));
                    if (m == null) {
                        resp.sendError(404);
                    } else {
                        form(req, resp, m);
                    }
                }
                case "", "list" -> {
                    String q = value(req, "q");
                    req.setAttribute("q", q);
                    req.setAttribute("members", dao.findAll(q));
                    req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
                }
                default -> resp.sendError(400);
            }
        } catch (IllegalArgumentException e) {
            resp.sendError(400);
        } catch (SQLException e) {
            throw new ServletException("회원 조회 실패: 서버 로그와 DB 설정을 확인하세요.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession(false);
        if (session == null || !value(req, "csrf").equals(session.getAttribute("csrf"))) {
            resp.sendError(403);
            return;
        }
        String action = value(req, "action");
        Member m = null;
        try {
            if (action.equals("delete")) {
                if (dao.delete(id(req)) == 0) {
                    resp.sendError(404);
                    return;
                }
            } else if (action.equals("save")) {
                long memberId = value(req, "id").isEmpty() ? 0 : id(req);
                m = new Member(memberId, value(req, "name"),
                    value(req, "email"), value(req, "phone"));
                if (m.getName().isEmpty() || m.getName().length() > 50
                        || m.getEmail().length() > 120
                        || !m.getEmail().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                        || !m.getPhone().matches("[0-9+() -]{0,20}")) {
                    resp.setStatus(400);
                    req.setAttribute("error", "이름(1~50자), 이메일(120자 이하), 전화번호(20자 이하)를 확인하세요.");
                    form(req, resp, m);
                    return;
                }
                int count = memberId == 0 ? dao.insert(m) : dao.update(m);
                if (count == 0) {
                    resp.sendError(404);
                    return;
                }
            } else {
                resp.sendError(400);
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/members");
        } catch (IllegalArgumentException e) {
            resp.sendError(400);
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062 && m != null) {
                resp.setStatus(409);
                req.setAttribute("error", "이미 등록된 이메일입니다. 다른 이메일을 입력하세요.");
                form(req, resp, m);
            } else {
                throw new ServletException("회원 변경 실패: 서버 로그를 확인하세요.", e);
            }
        }
    }
}
```
</toggle>

<toggle heading="h3">
2-08. src/main/webapp/WEB-INF/views/list.jsp

폼의 action은 contextPath를 포함해 배포 경로 변경에 대응합니다.

```html
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 관리</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
    <p class="eyebrow">JAVA APPLICATION · WEEK 11</p>
    <h1>교육센터 회원 관리</h1>
    <p>회원 정보를 등록하고 검색·수정·삭제합니다.</p>
    <form method="get" action="${pageContext.request.contextPath}/members" class="toolbar">
        <input name="q" value="<c:out value='${q}'/>" placeholder="이름 또는 이메일 검색" aria-label="검색어">
        <button>검색</button>
        <a href="${pageContext.request.contextPath}/members">전체 보기</a>
        <a class="button" href="${pageContext.request.contextPath}/members?action=new">회원 등록</a>
    </form>
    <table>
        <thead><tr><th>번호</th><th>이름</th><th>이메일</th><th>전화번호</th><th>관리</th></tr></thead>
        <tbody>
        <c:forEach var="m" items="${members}">
            <tr>
                <td><c:out value="${m.id}"/></td>
                <td><c:out value="${m.name}"/></td>
                <td><c:out value="${m.email}"/></td>
                <td><c:out value="${m.phone}"/></td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/members?action=edit&amp;id=${m.id}">수정</a>
                    <form method="post" action="${pageContext.request.contextPath}/members"
                          onsubmit="return confirm('이 회원을 삭제할까요?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${m.id}">
                        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
                        <button class="danger">삭제</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty members}">
            <tr><td colspan="5">조회된 회원이 없습니다.</td></tr>
        </c:if>
        </tbody>
    </table>
</main>
</body>
</html>
```
</toggle>

<toggle heading="h3">
2-09. src/main/webapp/WEB-INF/views/form.jsp

입력 오류가 나도 member 속성으로 입력값을 유지합니다.

```html
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 입력</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="narrow">
    <p class="eyebrow">MEMBER INFORMATION</p>
    <h1>${member.id == 0 ? '회원 등록' : '회원 수정'}</h1>
    <p class="error" role="alert"><c:out value="${error}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/members">
        <input type="hidden" name="action" value="save">
        <c:if test="${member.id != 0}">
            <input type="hidden" name="id" value="${member.id}">
        </c:if>
        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
        <label>이름
            <input name="name" value="<c:out value='${member.name}'/>" maxlength="50" required>
        </label>
        <label>이메일
            <input type="email" name="email" value="<c:out value='${member.email}'/>" maxlength="120" required>
        </label>
        <label>전화번호
            <input name="phone" value="<c:out value='${member.phone}'/>" maxlength="20" placeholder="010-1234-5678">
        </label>
        <button>저장</button>
        <a href="${pageContext.request.contextPath}/members">목록으로</a>
    </form>
</main>
</body>
</html>
```
</toggle>

<toggle heading="h3">
2-10. src/main/webapp/index.jsp

루트 URL로 들어오면 목록으로 이동합니다.

```html
<%@ page contentType="text/html; charset=UTF-8" %>
<% response.sendRedirect(request.getContextPath() + "/members"); %>
```
</toggle>

<toggle heading="h3">
2-11. src/main/webapp/WEB-INF/web.xml

Servlet은 annotation으로 매핑하므로 web.xml에 중복 등록하지 않습니다.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee" version="6.0">
    <display-name>Week11 Member CRUD</display-name>
    <welcome-file-list>
        <welcome-file>index.jsp</welcome-file>
    </welcome-file-list>
    <session-config>
        <cookie-config><http-only>true</http-only></cookie-config>
    </session-config>
</web-app>
```
</toggle>

<toggle heading="h3">
2-12. src/main/webapp/style.css

CSS 저장 후 브라우저 강력 새로고침으로 적용을 확인합니다.

```css
* { box-sizing: border-box; }
body { margin: 0; background: #f1f5f9; color: #172b4d; font-family: "Malgun Gothic", sans-serif; }
main { max-width: 1080px; margin: 60px auto; padding: 36px; background: white; border-radius: 18px; box-shadow: 0 12px 40px #17345612; }
main.narrow { max-width: 600px; }
.eyebrow { color: #267c80; font-size: 12px; letter-spacing: 2px; font-weight: bold; }
h1 { font-size: 30px; }
.toolbar, .actions { display: flex; align-items: center; gap: 12px; }
.toolbar { margin: 30px 0; flex-wrap: wrap; }
input { padding: 12px; border: 1px solid #b9c6d4; border-radius: 6px; font: inherit; }
button, .button { padding: 11px 18px; border: 0; border-radius: 6px; background: #146b70; color: white; cursor: pointer; font: inherit; text-decoration: none; }
a { color: #146b70; }
table { width: 100%; border-collapse: collapse; }
th, td { text-align: left; padding: 16px 12px; border-bottom: 1px solid #e2e8f0; }
th { background: #f1f5f9; }
label { display: block; margin: 24px 0; }
label input { display: block; width: 100%; margin-top: 8px; }
.danger { background: #fff1f2; color: #b4233a; padding: 6px 12px; }
.error { color: #b4233a; }
@media(max-width: 700px) { main { margin: 12px; padding: 18px; overflow-x: auto; } }
```
</toggle>


모든 파일을 저장하고 Maven Update → Servers의 Publish를 실행합니다. 다음 단계부터 화면을 보며 기능을 확인합니다.

## 3단계. 등록·조회 복습

### 3-1. 회원 등록

목록의 **회원 등록**을 누르고 다음 값을 입력합니다.

| 필드 | 입력값 |
|---|---|
| 이름 | 박학생 |
| 이메일 | `park@example.com` |
| 전화번호 | `010-5555-6666` |

![회원 등록: 박학생 입력](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/02-register.png)

### 3-2. 저장 결과 확인

**저장**을 누릅니다. 목록에서 박학생의 id를 기록하고, 이 id를 이후 수정·삭제에 계속 사용합니다. 같은 이메일이 이미 있다면 기존 박학생 행을 사용하세요.

![등록 결과: 박학생이 목록에 추가됨](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/03-registered.png)

```sql
SELECT id, name, email, phone
FROM javaapp_week11.members
WHERE email = 'park@example.com';
```

**완료 기준:** 웹과 DB의 이름·이메일·전화번호·id가 일치합니다.

## 4단계. 핵심 — 회원 수정

### 4-1. 수정할 회원의 기존 값 불러오기

1. **박학생 행의 수정**을 누릅니다.
2. 주소의 `action=edit&id=...`에서 본인의 id가 전달되는지 봅니다.
3. 이름·이메일·전화번호가 입력 폼에 미리 표시되는지 확인합니다.

![수정 전: 기존 회원 값이 표시된 폼](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/04-edit.png)

**코드 확인 위치:** `MemberServlet.doGet`의 `case "edit"` → `dao.findById(id(req))`. 조회된 DTO가 `form.jsp`의 `${member.name}` 등에 표시됩니다.

### 4-2. 같은 회원의 전화번호 변경

1. 이름과 이메일은 그대로 두고 전화번호만 `010-9999-0000`으로 바꿉니다.
2. **저장**을 누릅니다.
3. 목록에서 **id가 그대로인지**, 회원이 추가되지 않았는지, 전화번호가 바뀌었는지 확인합니다.

![수정 후: 같은 id의 전화번호만 변경](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/05-updated.png)

### 4-3. 수정 코드에서 세 군데 확인

| 위치 | 역할 |
|---|---|
| `form.jsp`의 hidden id | 수정 대상 id를 POST에 포함 |
| Servlet의 `memberId == 0 ? dao.insert(m) : dao.update(m)` | 신규 등록과 기존 회원 수정 구분 |
| DAO의 `ps.setLong(4, m.getId())` | UPDATE의 WHERE 대상 지정 |

```java
// MemberDao.update 내부의 핵심 — 전체 메서드는 2단계 참고
String sql = "UPDATE members SET name=?, email=?, phone=? WHERE id=?";
// 1: 이름, 2: 이메일, 3: 전화번호, 4: 수정할 회원 id
```

### 4-4. DB 결과 확인

3단계의 SELECT를 다시 실행합니다. **같은 id이고 phone만 변경**되어야 합니다. 결과를 수정 전/후 표에 기록합니다.

| 항목 | 수정 전 | 수정 후 |
|---|---|---|
| id | 실제 id 기록 | 같은 id |
| email | `park@example.com` | 같은 이메일 |
| phone | `010-5555-6666` | `010-9999-0000` |

## 5단계. 검색 복습

삭제하기 전에 검색을 확인합니다.

1. 검색창에 `park@`를 넣고 **검색**을 누릅니다. 박학생만 표시되는지 확인합니다.
2. `없는회원XYZ`를 검색합니다. 안내 문구가 나오는지 확인합니다.
3. **전체 보기**를 눌러 전체 목록으로 돌아옵니다.

![검색 예시: park@가 포함된 회원](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/08-search.png)

![검색 결과가 없을 때의 안내](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/09-empty.png)

## 6단계. 핵심 — 회원 삭제

### 6-1. 먼저 취소하기

1. 전체 목록에서 **박학생 행의 삭제**를 누릅니다.
2. “이 회원을 삭제할까요?” 확인창에서 **취소**를 선택합니다.
3. 박학생 행이 남아 있는지 확인합니다. DB에서 같은 이메일을 조회하면 여전히 1행이어야 합니다.

![삭제 확인창: 취소와 확인의 차이](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/06-delete-confirm.png)

확인창 모양과 버튼 순서는 브라우저마다 다를 수 있습니다. 취소 시에는 폼 제출을 중단합니다.

### 6-2. 확인하여 삭제하기

1. 다시 박학생 행의 **삭제**를 누르고 이번에는 **확인**을 선택합니다.
2. 목록에서 박학생 행이 사라졌는지 확인합니다.
3. Workbench에서 3단계의 SELECT를 다시 실행합니다. 결과는 **0행**이어야 합니다.

![삭제 후: 선택한 박학생 행만 사라진 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/07-deleted.png)

### 6-3. 삭제 코드에서 세 군데 확인

| 위치 | 역할 |
|---|---|
| `list.jsp`의 `onsubmit="return confirm(...)"` | 취소 시 전송 중단 |
| hidden `action=delete`, `id`, `csrf` | 삭제 작업·대상·토큰을 POST로 전달 |
| DAO의 `DELETE FROM members WHERE id=?` | 선택한 id의 회원만 삭제 |

```java
// MemberDao.delete 내부의 핵심
PreparedStatement ps = con.prepareStatement(
    "DELETE FROM members WHERE id=?");
ps.setLong(1, id);
// 실제 코드에서는 try-with-resources로 자원을 닫습니다.
```

**완료 기준:** 취소하면 회원 유지, 확인하면 해당 회원만 삭제. 다른 회원은 그대로 남습니다. 번호가 중간에 비는 것은 정상입니다.

## 7단계. 입력 오류 확인

회원 등록 화면에서 이름 `중복확인`, 이메일 `java@example.com`, 전화번호 `010-7777-8888`을 입력하고 저장합니다. 초기 회원과 이메일이 같으므로 오류 안내가 나와야 합니다.

![중복 이메일: 오류 안내와 입력값 유지](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week11/docs/screens/10-duplicate.png)

| 실험 | 예상 결과 |
|---|---|
| 기존 이메일로 등록 | 오류 안내, 입력값 유지, 새 회원 생성 안 됨 |
| 이름을 비우고 저장 | 필수 입력 안내 |
| `?action=edit&id=abc`로 접속 | HTTP 400 |
| `?action=edit&id=999999999`로 접속 | 해당 id가 없다면 HTTP 404 |

<toggle>
선택 검증 — POST·출력·토큰

- `?action=delete&id=번호`로 GET 접근: 400, 삭제되지 않음.
- 이름에 `<b>테스트</b>`를 등록: 태그가 적용되지 않고 글자 그대로 출력.
- CSRF hidden 필드를 제거한 POST: 403.
- 상태 코드는 개발자도구 Network에서 확인. 테스트 회원은 실험 후 삭제.
</toggle>

## 8단계. 실습 결과 제출

**제출물:** 프로젝트 ZIP(`target` 제외)과 결과보고서. 아래 표는 본인의 화면과 SELECT 결과를 보고 작성합니다.

| 확인 항목 | 실제 실행 결과 |
|---|---|
| 수정한 회원 id | |
| 수정 전 전화번호 | |
| 수정 후 전화번호 | |
| 수정 전후 id가 같은가? | |
| 삭제 취소 후 SELECT 행 수 | |
| 삭제 확인 후 SELECT 행 수 | |
| 중복 이메일 입력 시 표시된 문구 | |

**첨부 화면:** 수정 전·수정 후·삭제 확인·삭제 후, Workbench의 SELECT 결과. 학번·성명과 사용 환경을 적습니다. 실제 개인정보와 개인 비밀번호는 제외합니다.

<toggle>
추가 복습 질문·심화 과제

- DTO와 DAO의 역할은 무엇인가?
- 저장 후 redirect하는 이유는 무엇인가?
- `WHERE id=?`가 빠지면 어떤 문제가 생기는가?
- Connection을 Servlet 필드로 공유하지 않는 이유는 무엇인가?
- 심화: `created_at`을 DTO와 SELECT에 추가하고 목록에 표시하기. 기존 CRUD도 다시 확인하기.
</toggle>

<toggle>
실행 오류가 있을 때만 펼치기

<table header-row="true">
<colgroup>
<col />
<col width="408" />
</colgroup>
<tr>
<td>
증상
</td>
<td>
확인 및 해결
</td>
</tr>
<tr>
<td>
404 /member-crud/members
</td>
<td>
앱이 서버에 추가되었는지, Context root와 @WebServlet 경로 확인
</td>
</tr>
<tr>
<td>
javax.servlet 관련 컴파일 오류
</td>
<td>
import를 jakarta.servlet로 통일, Tomcat 10.1 Runtime 확인
</td>
</tr>
<tr>
<td>
JRE 21 오류 / class version 오류
</td>
<td>
Eclipse 실행 JDK와 서버 Runtime JDK를 모두 21로 지정
</td>
</tr>
<tr>
<td>
Driver 클래스 없음
</td>
<td>
Maven Update, Deployment Assembly의 Maven Dependencies, WAR의 WEB-INF/lib 확인
</td>
</tr>
<tr>
<td>
Communications link failure
</td>
<td>
MySQL80 서비스, 3306 포트, db.url 확인
</td>
</tr>
<tr>
<td>
Access denied
</td>
<td>
[db.properties](http://db.properties)와 SQL 계정/비밀번호/호스트 확인
</td>
</tr>
<tr>
<td>
Public Key Retrieval is not allowed
</td>
<td>
로컬 실습 계정 연결 설정 확인. 로컬에서만 db.url 끝에 &allowPublicKeyRetrieval=true&sslMode=DISABLED를 추가하여 재배포할 수 있음. 외부 서버에서는 TLS 설정 사용
</td>
</tr>
<tr>
<td>
Table doesn't exist
</td>
<td>
javaapp\_week11 선택 및 01\_schema.sql 실행 확인
</td>
</tr>
<tr>
<td>
JSTL 태그를 못 찾음
</td>
<td>
jakarta.tags.core URI와 JSTL API/구현 두 의존성 확인
</td>
</tr>
<tr>
<td>
한글 깨짐
</td>
<td>
파일 UTF-8, JSP page 지시자, 요청 파라미터 읽기 전 setCharacterEncoding 확인
</td>
</tr>
<tr>
<td>
403
</td>
<td>
같은 브라우저에서 입력화면을 다시 열어 CSRF 토큰과 세션 재발급
</td>
</tr>
<tr>
<td>
409
</td>
<td>
중복 이메일을 고친 뒤 다시 저장
</td>
</tr>
<tr>
<td>
Maven 다운로드 실패
</td>
<td>
네트워크와 프록시 설정 확인 후 Maven Update. 이것은 Java 코드 오류와 구분
</td>
</tr>
</table>
</toggle>

## 자료와 프로젝트

<mention url="https://app.notion.com/p/412b2e6bf807801aa5ccce44158a4e0e">11주차 강의자료</mention>

- [GitHub Week11](https://github.com/itlects/2026-2_javaapp/tree/main/Week11)
- [Drive 자료 폴더](https://drive.google.com/drive/folders/1XAqkB-R_ZUeos06J5yQNNOZSAU2HqoI9)
- [프로젝트 ZIP](https://drive.google.com/file/d/10dXeDe3epESZrhC_rTzWPlIdEmixGNgu/view)
<toggle>
교수자 참고 — 기존 검증 범위

기존 기록상 Java 21 컴파일과 Tomcat 10.1.61 입력화면·입력검증 등 10개 검사는 통과했습니다. MySQL CRUD 전체와 Maven WAR 빌드, Windows/Eclipse 실행은 당시 환경 제한으로 미검증입니다. 아래 이미지는 **소스의 문구·필드·색상을 기준으로 만든 화면 구성 예시**이며 DB 실행 증거가 아닙니다. 실제 수업 결과는 Workbench 조회로 확인합니다.
</toggle>
