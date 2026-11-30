<callout icon="🎯">
오늘의 질문: 회원가입 뒤 Tomcat을 재시작해도 같은 계정으로 로그인할 수 있을까요? 대시보드의 검색어를 비우면 어떤 회원들이 표시되어야 할까요?
</callout>

[최신 완성본 ZIP 직접 다운로드](https://drive.google.com/file/d/1ZOV38jxZQrN8qaOyI_gdL3cjkUwcQ9V9/view)

## 개발환경과 완성본

<table header-row="true">
<colgroup>
<col width="244.9340362548828" />
<col width="472.00001525878906" />
</colgroup>
<tr>
<td>
항목
</td>
<td>
수업 기준
</td>
</tr>
<tr>
<td>
OS / IDE
</td>
<td>
Windows 10 / Eclipse Enterprise Java and Web Developers 2025-09
</td>
</tr>
<tr>
<td>
Java / 서버
</td>
<td>
JDK 21 / Tomcat 10.1.x / Servlet 6.0 / JSP 3.1
</td>
</tr>
<tr>
<td>
DB / 도구
</td>
<td>
MySQL Community Server 8.0.46 / Workbench 8
</td>
</tr>
<tr>
<td>
Maven
</td>
<td>
Eclipse 내장 Maven 또는 Maven 3.9.x / Packaging war
</td>
</tr>
<tr>
<td>
  • 예제명<br />  • artifactId <br />  • WAR<br />  • Context root
</td>
<td>
  • w10 <br />  • w10 <br />  • w10.war <br />  • /w10
</td>
</tr>
<tr>
<td>
저장소의 완성본 위치
</td>
<td>
Week10/w10-mysql — Import 시 프로젝트 이름은 w10
</td>
</tr>
<tr>
<td>
DB
</td>
<td>
javaapp\_week10\_portal / UTF-8(utf8mb4) / 기본 포트 3306
</td>
</tr>
<tr>
<td>
접속
</td>
<td>
[http://localhost:8080/w10/](http://localhost:8080/w10/)
</td>
</tr>
</table>

<p>
<b>이번 워크북의 완성본은 Week10/w10-mysql입니다.</b> 
</p>

<ul>
<li>
저장소의 Week10/w10은 DB 없는 기본 예제, 
</li>
<li>
Week10/learning-portal은 이전 로그인 전용 예제입니다. 
</li>
<li>
이번 실습에는 w10-mysql을 사용합니다. 
</li>
<li>
같은 Eclipse 워크스페이스에 w10 프로젝트가 이미 있으면 별도 워크스페이스를 사용하세요. 
</li>
<li>
Tomcat에는 /w10 모듈 하나만 배포합니다.
</li>
</ul>

<p>
기존 DB javaapp\_week10은 변경하지 않습니다. 
</p>

새 DB javaapp\_week10\_portal에 이름·반·PBKDF2 비밀번호 해시·학습 항목·개인 학습 현황을 저장합니다. 원문 비밀번호는 저장하거나 화면에 출력하지 않습니다.

[완성본 다운로드: 소스 ZIP·WAR·SQL·화면·한영 워크북](https://drive.google.com/drive/folders/1GQXcz8fg_u8KONSnpZHKuEK5TOznab34)

## 화면과 9주차의 연결

<ul>
<li>
9주차에서 제시한 파란 헤더, 흰색 카드, 회원가입 폼, 로그인, 학습 목록, 학습 현황 표의 구성을 이어 사용합니다. 
</li>
<li>
9주차의 회원가입은 설계 예시였으며, 이번 주에는 실제 저장 기능을 구현합니다. 
</li>
<li>
회원 대시보드는 검색어가 없으면 전체 회원 목록, 있으면 아이디·이름·반의 부분 일치 검색 결과를 출력합니다. 그 아래 나의 학습 현황은 계속 로그인한 회원의 기록만 표시합니다.
</li>
</ul>

<p />

# 예시화면

아래 이미지는 예시화면입니다.

<p />

시작 화면

![시작 화면](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/01-home.png?v=web-signup)

### 회원가입: 아이디·비밀번호·확인·이름·반

![회원가입: 아이디·비밀번호·확인·이름·반](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/02-signup.png?v=web-signup)

### 로그인

![로그인](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/03-login.png?v=web-signup)

### 로그인 실패

![로그인 실패](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/04-login-failure.png?v=web-signup)

### MySQL 학습 목록

![MySQL 학습 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/05-learning-list.png?v=web-signup)

### 검색어 없이 회원 전체 목록·개인 학습 현황

![검색어 없이 회원 전체 목록·개인 학습 현황](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/06-dashboard.png?v=web-signup)

### learner2 검색 결과

![learner2 검색 결과](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/08-member-search.png?v=web-signup)

### 일치하는 회원이 없을 때

![일치하는 회원이 없을 때](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/09-no-results.png?v=web-signup)

### 로그아웃 후 로그인 화면

![로그아웃 후 로그인 화면](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week10/w10-mysql/docs/screens/07-logout.png?v=web-signup)

<p />

# 워크북의 개요

## 1. 학습목표

- 회원가입 폼의 POST 파라미터를 Servlet에서 검증하고 MySQL에 저장한다.
- DB 비밀번호 해시를 검증하고 Session으로 로그인 상태를 유지한다.
- GET 검색어가 없으면 전체 회원, 있으면 일치하는 회원 목록을 출력한다.
- DB 학습 목록과 로그인 회원의 학습 현황을 JSP에 출력한다.
- 실패 시 forward, 성공 시 redirect, 로그아웃 시 invalidate를 설명하고 검증한다.

## 2. 이론

<table header-row="true">
<colgroup>
<col width="103.00000762939453" />
<col />
<col width="398.00001525878906" />
</colgroup>
<tr>
<td>
구성
</td>
<td>
역할
</td>
<td>
이번 예제
</td>
</tr>
<tr>
<td>
JSP
</td>
<td>
화면 출력
</td>
<td>
signup.jsp, login.jsp, items.jsp, home.jsp
</td>
</tr>
<tr>
<td>
Servlet
</td>
<td>
요청 분기·검증·화면 이동
</td>
<td>
SignupServlet, LoginServlet, ItemsServlet, HomeServlet
</td>
</tr>
<tr>
<td>
DAO / JDBC
</td>
<td>
연결·SQL 실행·결과 변환
</td>
<td>
Db, PortalDao, PreparedStatement
</td>
</tr>
<tr>
<td>
MySQL
</td>
<td>
재시작 후에도 데이터 보관
</td>
<td>
회원·학습 항목·회원별 상태
</td>
</tr>
<tr>
<td>
Session
</td>
<td>
현재 브라우저의 인증 상태
</td>
<td>
loginUser는 회원 아이디, displayName·className은 표시값
</td>
</tr>
</table>

<ul>
<li>
Maven을 사용하면 Connector/J, JSTL 등 라이브러리 버전을 pom.xml에서 관리하고 WAR에 포함할 항목을 일관되게 지정할 수 있습니다. 
</li>
<li>
Dynamic Web Project만으로도 구현할 수 있지만 직접 JAR를 구해 WEB-INF/lib에 복사하면 누락·중복·버전 혼동이 생기기 쉽습니다. 
</li>
<li>
Servlet API와 JSP API는 Tomcat이 제공하므로 provided, JSTL과 Connector/J는 WAR에 포함합니다. 
</li>
<li>
jakarta.servlet.jsp-api 3.1.1도 pom.xml에 명시하여 Eclipse의 PageContext 해석 오류를 방지합니다.
</li>
</ul>

### 테이블 관계

<table header-row="true">
<colgroup>
<col width="138.75347900390625" />
<col width="294.63890075683594" />
<col width="258.5555725097656" />
</colgroup>
<tr>
<td>
테이블
</td>
<td>
핵심 열
</td>
<td>
관계·역할
</td>
</tr>
<tr>
<td>
members
</td>
<td>
user\_id PK, display\_name, class\_name, password\_hash
</td>
<td>
회원 검색·가입·인증
</td>
</tr>
<tr>
<td>
learning\_items
</td>
<td>
item\_id PK, title, description, sort\_order
</td>
<td>
공통 학습 목록
</td>
</tr>
<tr>
<td>
learning\_progress
</td>
<td>
(user\_id, item\_id) 복합 PK, status
</td>
<td>
두 테이블을 FK로 연결한 회원별 상태
</td>
</tr>
</table>

```mermaid
erDiagram
    members ||--o{ learning_progress : has
    learning_items ||--o{ learning_progress : tracks
```

<ul>
<li>
회원가입은 회원 행 INSERT와 초기 학습 현황 INSERT를 한 트랜잭션으로 묶습니다. 하나라도 실패하면 rollback하여 불완전한 가입을 막습니다. 
</li>
<li>
학생은 회원가입 화면에 일반 비밀번호만 입력합니다. Java가 안전한 저장 형태로 자동 변환하므로 해시 문자열을 만들거나 입력할 필요가 없습니다. Passwords.java는 제공 코드를 사용하고, 이번 주에는 내부 알고리즘 구현을 필수 학습으로 다루지 않습니다.
</li>
<li>
회원 검색은 <code>GET /dashboard?keyword=...</code>입니다. 검색어를 trim한 뒤 비어 있으면 WHERE 없는 SELECT, 있으면 아이디·이름·반에 LIKE를 적용합니다. 
</li>
<li>
입력값은 PreparedStatement의 ?로 바인딩합니다. 
</li>
<li>
%·\_·!는 이 예제에서 문자 자체로 검색되도록 이스케이프합니다. 대소문자는 DB의 as\_cs 정렬 규칙에 따라 구분합니다. 
</li>
<li>
검색 결과가 0명이면 안내 문구를 표시합니다. 검색은 로그인 세션의 회원 아이디를 바꾸지 않습니다.
</li>
</ul>

회원 대시보드에 표시하는 열은 아이디·이름·반뿐입니다. 개인 학습 현황의 user\_id는 검색 파라미터가 아닌 <b>세션</b>에서 가져옵니다. JSP의 c:out은 이름·검색어·DB 제목을 HTML 문자로 이스케이프합니다.

## 3. 예제와 요청 흐름

<table header-row="true">
<colgroup>
<col width="258.9653015136719" />
<col />
<col width="229.98611450195312" />
</colgroup>
<tr>
<td>
요청
</td>
<td>
처리
</td>
<td>
이동·예상 결과
</td>
</tr>
<tr>
<td>
GET /signup
</td>
<td>
폼·CSRF 토큰 생성
</td>
<td>
signup.jsp로 forward
</td>
</tr>
<tr>
<td>
POST /signup
</td>
<td>
서버 검증·중복 검사·트랜잭션 INSERT
</td>
<td>
성공: /login?registered=1로 redirect / 실패: 폼 forward
</td>
</tr>
<tr>
<td>
GET /login
</td>
<td>
로그인 폼
</td>
<td>
login.jsp로 forward
</td>
</tr>
<tr>
<td>
POST /login
</td>
<td>
DB 조회·해시 검증
</td>
<td>
실패: 오류를 request에 담아 forward / 성공: 세션 ID 변경 후 /dashboard로 redirect
</td>
</tr>
<tr>
<td>
GET /items
</td>
<td>
공통 학습 목록 SELECT
</td>
<td>
items.jsp로 forward
</td>
</tr>
<tr>
<td>
GET /dashboard
</td>
<td>
인증 확인·회원 전체 목록·개인 상태 SELECT
</td>
<td>
home.jsp로 forward
</td>
</tr>
<tr>
<td>
GET /dashboard?keyword=learner2
</td>
<td>
회원 검색·개인 상태 SELECT
</td>
<td>
검색 결과 1명, 로그인 주체 유지
</td>
</tr>
<tr>
<td>
POST /logout
</td>
<td>
CSRF 확인·session.invalidate()
</td>
<td>
/login으로 redirect
</td>
</tr>
<tr>
<td>
GET /echo, POST /echo
</td>
<td>
name 파라미터·요청 방식 관찰
</td>
<td>
같은 JSP 출력
</td>
</tr>
<tr>
<td>
GET /flow 또는 /flow?mode=redirect
</td>
<td>
요청 속성 전달 실험
</td>
<td>
forward는 속성 유지, redirect는 새 요청
</td>
</tr>
</table>

# 실습

## 4. 실습 및 과제 — 순서대로 따라 하기

### 권장 실습 진행표 — 90분 기준

| 시간 | 활동 | 다음 단계 확인 |
| --- | --- | --- |
| 0\~10분 | 화면·요청·DB 관계 설명 | GET/POST 역할 구분 |
| 10\~25분 | DB·Maven 프로젝트 준비 | 회원 0명·학습 3행 확인 |
| 25\~55분 | 코드 작성·서버 실행 | 회원가입·로그인 성공 |
| 55\~75분 | 회원 검색·목록·현황 관찰 | 전체/검색/0건 결과 확인 |
| 75\~90분 | 로그아웃·재시작·결과 기록 | 재로그인·제출 화면 확보 |

- 시간이 부족하면 완성본 Import 후 핵심 Servlet·DAO를 순서대로 읽고 같은 검증을 수행합니다.

<p />

### 단계 1. MySQL 준비 — 회원은 아직 만들지 않습니다

MySQL80 서비스를 실행하고 Workbench에 기존 관리자 계정(root / 1234)으로 접속합니다. 아래 SQL 전체를 실행하세요. **지금은 DB·테이블·학습 항목만 준비합니다. 회원은 단계 5에서 웹 회원가입 화면으로 만듭니다. 해시 문자열을 복사하거나 입력하는 작업은 없습니다.**

| 계정 | 만드는 위치·시점 | 사용하는 곳 |
| --- | --- | --- |
| root / 1234 | 이미 사용 중인 MySQL 관리자 계정 | Workbench에서 아래 SQL 실행 |
| week10_app / 1234 | 아래 CREATE USER 명령으로 추가 생성 | Java → MySQL 연결 |
| student, learner2 | 서버 실행 후 웹 회원가입 화면에서 직접 생성 | 브라우저 로그인 |

기존 root 계정은 바뀌지 않습니다. 이미 week10_app 계정이 있으면 CREATE USER IF NOT EXISTS는 비밀번호를 바꾸지 않습니다. 이번 실습에서 1234로 맞추려면 Workbench 관리자 계정으로 다음을 한 번 실행하세요.

```sql
ALTER USER 'week10_app'@'localhost' IDENTIFIED BY '1234';
```

계정이 아직 없다면 위 ALTER는 실행하지 말고 아래 준비 SQL의 CREATE USER를 실행합니다. 비밀번호 정책 오류가 발생하면 오류 메시지를 확인합니다. 기존 회원정보는 삭제하지 않습니다.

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

**새 DB에서의 확인 결과:** 회원 0명, 학습 항목 3행, 학습 현황 0행이면 정상입니다. 이미 이전 실습을 했다면 기존 행이 남아 있어 수가 다를 수 있습니다. 삭제하지 말고 신규 가상 아이디로 가입하면 됩니다. 앱은 members·learning_progress에 SELECT/INSERT, learning_items에 SELECT를 사용합니다. 단계 7의 상태 변경 SQL은 Workbench 관리자 계정에서만 실행합니다.

### 단계 2. Eclipse에서 Maven WAR 프로젝트 만들기

1. File → New → Other → Maven → Maven Project를 선택합니다.
2. Create a simple project (skip archetype selection)를 체크합니다.
3. Group Id edu.week10, Artifact Id w10, Version 1.0.0, Packaging war, Name w10으로 Finish합니다.
4. 아래 pom.xml 전체로 교체하여 저장합니다. Project 우클릭 → Maven → Update Project를 실행합니다.
5. Properties → Java Build Path → JRE System Library를 JDK 21로, Java Compiler를 21로 설정합니다.
6. Properties → Project Facets에서 Java 21, Dynamic Web Module 6.0을 설정하고 Targeted Runtimes에 Tomcat 10.1을 지정합니다. Tomcat Runtime의 실행 JRE도 JDK 21이어야 합니다.
7. Web Project Settings → Context root를 w10으로 지정합니다. Deployment Assembly에서 src/main/webapp → /, Java 출력 → WEB-INF/classes, Maven Dependencies → WEB-INF/lib를 확인합니다.
8. src/main/java/edu/week10, src/main/webapp/WEB-INF/views, data 폴더를 만듭니다. simple Maven 프로젝트에서는 web.xml이 자동 생성되지 않을 수 있으므로 아래 경로에 직접 만듭니다.
9. 아래 전체 파일을 순서대로 작성합니다. 같은 이름의 기존 파일은 완성본 코드로 교체합니다. JSP는 WEB-INF/views에 두고 브라우저에서는 Servlet URL로 접속합니다.

<p />

<ul>
<li>
완성본을 가져오는 경우: 

- ZIP 압축 해제 → File → Import → Maven → Existing Maven Projects → 압축 해제한 w10 폴더의 pom.xml 선택 → Finish → Maven Update. 저장소에서 받으면 Week10/w10-mysql을 선택합니다. 직접 작성 방식과 Import 방식 중 하나를 사용하세요.
</li>
</ul>

### 단계 3. DB 환경변수 설정

<ul>
<li>
Eclipse Servers → Tomcat → Open launch configuration → Environment에 아래 세 변수를 등록합니다. 
</li>
<li>
또는 Windows cmd에서 다음 setx 실행 후 모든 Eclipse 창을 닫고 다시 실행합니다. setx는 현재 실행 중인 Eclipse/Tomcat에 즉시 반영되지 않습니다.
</li>
</ul>

```shell
setx W10_DB_URL "jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
setx W10_DB_USER "week10_app"
setx W10_DB_PASSWORD "1234"
```

<p />

<ul>
<li>
여기의 TLS 비활성화·공개키 검색 허용은 로컬 수업용입니다. 비밀번호는 실제 DB 계정과 일치시킵니다. 
</li>
<li>
Workbench 설치만으로 Java가 DB에 연결되는 것은 아닙니다. MySQL 서버 실행, Connector/J, JDBC URL·계정·권한이 모두 필요합니다.
</li>
</ul>

### 단계 4. 전체 소스 작성

<ul>
<li>
모든 경로는 프로젝트 루트 기준입니다. 
</li>
<li>
pom.xml → SQL → Db·Passwords·PortalDao → Web·Filter → Servlet → JSP·CSS 순서입니다. 
</li>
<li>
소스에 표시된 한글은 영어 워크북에서도 UTF-8 확인을 위해 동일하게 사용합니다.
</li>
</ul>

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

### 단계 5. Eclipse에서 실행 → 웹 회원가입 → 로그인

1. 모든 파일 저장 → Maven Update → Project Clean을 실행합니다.
2. Servers → Tomcat → Add and Remove에서 w10을 추가합니다. 같은 /w10 모듈을 중복 배포하지 않습니다.
3. 서버를 시작하고 Started·Synchronized와 실행 Java 21을 확인합니다.
4. http://localhost:8080/w10/signup을 엽니다. **아직 회원이 없으므로 로그인보다 회원가입을 먼저 합니다.** 아래 표의 첫 번째 계정을 폼에 입력합니다. 비밀번호 확인에도 같은 값을 넣고 가입하기를 누릅니다.

| 아이디 | 비밀번호·확인 | 이름 | 반 |
| --- | --- | --- | --- |
| student | Java1234! | JAVA 학습자 | JAVA A반 |
| learner2 | Java1234! | 두번째 학습자 | JAVA B반 |

5. 첫 번째 가입 성공 후 로그인 안내로 이동합니다. Workbench에서 `SELECT user_id, display_name, class_name FROM members;`를 실행하면 회원 1명, `SELECT COUNT(*) FROM learning_progress;`는 3행입니다. **해시를 직접 입력하지 않아도 프로그램이 자동으로 저장합니다.**
6. 회원가입 화면을 다시 열어 두 번째 계정 learner2도 가입합니다. 새 DB 기준 회원 2명·현황 6행입니다. 기존 회원이 있으면 가입 1회 성공마다 회원 1명·현황 3행이 추가되는지 확인합니다.
7. 같은 아이디 재가입과 비밀번호 확인 불일치를 테스트합니다. 실패할 때는 행 수가 늘지 않아야 합니다. 이전 실습에서 student가 이미 있다면 기존 비밀번호로 로그인하거나 새 아이디로 가입합니다.
8. student / wrong-password로 실패 문구를 확인한 뒤, **웹에서 가입한** student / Java1234!로 로그인합니다.
9. /dashboard에서 전체 회원을 확인합니다. learner2 또는 두번째 학습자 또는 JAVA B반 검색은 해당 회원 한 행, 없는 검색어는 0명 안내, 검색어를 지우거나 전체 목록을 누르면 전체 목록입니다. 로그인 이름·개인 현황은 검색과 무관하게 student의 값입니다.
10. /items에는 학습 항목 3개가 표시됩니다. **새로 가입한 회원은 두 계정 모두 완료 0·학습 중 0·미시작 3**입니다. 단계 7에서 Workbench로 상태를 바꾸기 전에는 완료 항목이 없습니다.
11. 로그아웃 후 /dashboard와 /home 직접 접속이 로그인으로 이동하는지 확인합니다. GET /logout은 405, 토큰 없는 POST는 403입니다.
12. Tomcat Stop/Start 후 직접 가입한 계정으로 다시 로그인하여 DB 영속성을 확인합니다. DB가 회원정보를 보관하므로 SQL로 비밀번호를 다시 넣지 않습니다.

### 단계 6. Windows에서 WAR를 만들어 외부 Tomcat에 배포

<ul>
<li>
Eclipse 프로젝트 우클릭 → Run As → Maven build...에서 <b>Name은 w10 WAR 빌드</b>처럼 구분하기 쉬운 이름으로, <b>Goals에는 clean package</b>를 입력합니다. 
</li>
<li>
Name은 실행 설정의 이름일 뿐 Maven 명령이 아닙니다. Base directory는 pom.xml이 있는 프로젝트 폴더, JRE는 JDK 21입니다. 
</li>
<li>
Run 후 BUILD SUCCESS와 target/w10.war를 확인합니다.
</li>
</ul>

<p />

명령 프롬프트에서 빌드하려면 Maven 설치 후 pom.xml 폴더에서 실행합니다.

```shell
java -version
javac -version
mvn -version
mvn clean package
```

<ul>
<li>
BUILD SUCCESS는 빌드 성공이며 서버 시작을 뜻하지 않습니다. 외부 Tomcat을 사용할 때에는 Eclipse Tomcat을 먼저 중지합니다. 
</li>
<li>
아래 경로는 예시이며 자신의 실제 JDK·Tomcat 경로로 바꿉니다. Tomcat bin/setenv.bat을 직접 만듭니다. JRE\_HOME이 예전 Java 12를 가리키는 문제를 막도록 둘 다 JDK 21로 맞춥니다.
</li>
</ul>

```shell
@echo off
set "JAVA_HOME=C:\Programs\devtools\java\jdk-21.0.10.7"
set "JRE_HOME=%JAVA_HOME%"
set "W10_DB_URL=jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
set "W10_DB_USER=week10_app"
set "W10_DB_PASSWORD=1234"
```

<ul>
<li>
Tomcat을 중지한 상태에서 target/w10.war를 Tomcat/webapps/w10.war로 복사합니다. 
</li>
<li>
재배포 전 기존 w10 풀린 폴더를 지울 경우 직접 수정한 파일이 없는 배포 복사본인지 먼저 확인합니다. 원본 프로젝트는 수정하지 않습니다. 그다음 Tomcat/bin에서 실행합니다.
</li>
</ul>

```shell
catalina.bat run
```

<ul>
<li>
콘솔의 Java 경로·배포 완료·8080 시작을 확인하고 [http://localhost:8080/w10/login에](http://localhost:8080/w10/login%EC%97%90) 접속합니다. 
</li>
<li>
WAR를 압축 해제했다는 사실만으로 애플리케이션 시작 성공을 판단하지 않습니다. 
</li>
<li>
이 프로젝트는 Tomcat에 배포하는 WAR이며 java -jar w10.war로 실행하지 않습니다.
</li>
</ul>

### 단계 7. DB 변경 관찰 과제

<ul>
<li>
Workbench 관리자 계정으로 아래 data/observe.sql을 실행합니다. /items 새로고침 시 제목 변경, student의 대시보드 새로고침 시 완료 2건을 확인합니다. 
</li>
<li>
learner2는 계속 완료 0건이어야 합니다. 파일 끝의 복원 SQL로 초기 예시 상태로 돌릴 수 있습니다.
</li>
</ul>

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

### 제출물과 평가 기준

<table header-row="true">
<colgroup>
<col width="288.00001525878906" />
<col width="397.98614501953125" />
</colgroup>
<tr>
<td>
제출
</td>
<td>
확인 기준
</td>
</tr>
<tr>
<td>
회원가입·실패·로그인 성공 화면
</td>
<td>
신규 DB 계정 인증, 중복 가입 차단
</td>
</tr>
<tr>
<td>
회원 전체 목록·검색 결과·0건 화면
</td>
<td>
빈 검색어는 전체 / 아이디·이름·반 부분 검색 / 빈 결과 안내
</td>
</tr>
<tr>
<td>
DB 학습 목록·개인 현황 화면
</td>
<td>
SQL 결과 일치, 회원 간 개인 현황 분리
</td>
</tr>
<tr>
<td>
로그아웃 후 보호 URL 결과·재시작 후 재로그인
</td>
<td>
세션 종료와 DB 저장을 구분
</td>
</tr>
<tr>
<td>
w10 소스 ZIP·실행 결과 표
</td>
<td>
pom.xml·SQL·전체 소스 포함, 개인 DB 비밀번호 제외
</td>
</tr>
</table>

화면 캡처에서 비밀번호·해시·DB 접속 비밀번호를 가립니다. 보고서에는 테스트명·실행 URL/입력값·실제 결과·통과 여부를 기록합니다. 동작 50%, DB와 세션 구분 20%, 요청 흐름 설명 20%, 재현 가능한 제출 10%로 확인합니다.

### 자주 발생하는 오류

<table header-row="true">
<colgroup>
<col />
<col width="446.00001525878906" />
</colgroup>
<tr>
<td>
현상
</td>
<td>
확인·복구
</td>
</tr>
<tr>
<td>
ERR\_CONNECTION\_REFUSED
</td>
<td>
Tomcat Started 여부·8080 포트·중복 서버 확인
</td>
</tr>
<tr>
<td>
404 /w10
</td>
<td>
올바른 WAR·Context root·모듈 추가·배포 실패 로그 확인
</td>
</tr>
<tr>
<td>
503
</td>
<td>
MySQL 실행, 새 DB명, 환경변수, 기존 DB 계정 비밀번호·INSERT 권한 확인; 상세 원인은 Tomcat logs/[localhost](http://localhost) 날짜 로그
</td>
</tr>
<tr>
<td>
No suitable driver
</td>
<td>
Connector/J가 WEB-INF/lib에 있는지 확인; [Db.open](http://Db.open)의 명시적 Driver 로딩 코드 유지
</td>
</tr>
<tr>
<td>
PageContext cannot be resolved
</td>
<td>
pom.xml의 JSP API provided 의존성, Maven Update, Tomcat Target Runtime 확인
</td>
</tr>
<tr>
<td>
UnsupportedClassVersionError
</td>
<td>
외부 Tomcat의 JAVA\_HOME/JRE\_HOME도 JDK 21로 설정
</td>
</tr>
<tr>
<td>
403
</td>
<td>
주소에서 GET으로 폼을 다시 연 뒤 제출; 토큰 없는 임의 POST 금지
</td>
</tr>
<tr>
<td>
중복 아이디
</td>
<td>
다른 가상 아이디 사용; 성공한 회원정보는 재실행해도 남음
</td>
</tr>
<tr>
<td>
검색 결과 0명
</td>
<td>
대소문자, 앞뒤 공백, 선택 DB와 저장값 확인; %·\_는 와일드카드로 처리하지 않음
</td>
</tr>
<tr>
<td>
XML 외부 리소스 다운로드 비활성 경고
</td>
<td>
Eclipse XML 검증 정책 확인; Maven 빌드 오류와 구분
</td>
</tr>
</table>

## 5. 평가문제 — 객관식 10문·단답형 5문

### 객관식

1. 회원가입 처리에 사용하는 메서드는? ① GET ② POST ③ TRACE ④ OPTIONS
2. 검색어가 비어 있을 때 출력하는 것은? ① 오류 ② 로그인 회원만 ③ 전체 회원 목록 ④ 비밀번호 목록
3. 사용자 입력을 SQL에 안전하게 전달하는 방법은? ① 문자열 연결 ② PreparedStatement 바인딩 ③ JSP에 SQL 출력 ④ URL에 SQL 입력
4. 회원가입 후 새로고침 중복 제출을 줄이는 이동은? ① include ② forward ③ redirect ④ 반복 INSERT
5. forward 후 유지되는 것은? ① 같은 request의 속성 ② DB 접속 비밀번호 ③ 다른 브라우저 세션 ④ 새 요청만 생성
6. 개인 학습 현황의 회원 아이디는 어디서 읽는가? ① 검색어 ② hidden 필드 ③ URL userId ④ 인증된 Session
7. 로그아웃에서 세션을 무효화하는 메서드는? ① getParameter ② setAttribute ③ invalidate ④ getWriter
8. 회원 행 저장 후 현황 저장이 실패하면? ① 그대로 commit ② rollback ③ JSP 삭제 ④ 비밀번호 출력
9. Tomcat이 제공하는 JSP API의 Maven scope는? ① provided ② runtime만 ③ system ④ test만
10. DB에 저장할 비밀번호 형태는? ① 원문 ② Base64 원문 ③ 아이디와 동일값 ④ salt 포함 PBKDF2 해시

### 단답형

1. 검색어를 읽는 Servlet 코드 한 줄을 쓰세요.
2. 세션에서 loginUser를 읽을 때 null인 세션을 확인해야 하는 이유는 무엇인가요?
3. 회원 전체 목록과 개인 학습 현황 조회의 WHERE 조건 차이를 설명하세요.
4. BUILD SUCCESS 뒤에도 브라우저 연결이 거부되는 원인 한 가지를 쓰세요.
5. Tomcat을 재시작한 뒤 DB 영속성을 확인하는 절차를 쓰세요.

### 정답·채점 기준

객관식: 1② 2③ 3② 4③ 5① 6④ 7③ 8② 9① 10④.<br />단답형: 1) req.getParameter("keyword"); 2) getSession(false)는 비로그인 요청에서 null일 수 있으므로 접근 전에 확인; 3) 회원 목록은 빈 검색어이면 전체 조회, 검색 시 ID·이름·반 조건, 개인 현황은 세션 user\_id로 제한; 4) Tomcat 미시작 또는 다른 포트; 5) 회원가입→DB 저장 확인→서버 재시작→동일 계정 재로그인.

## 6. 학습요약

9주차 화면에 MySQL을 연결하여 회원가입·로그인·회원 검색·학습 목록·대시보드를 구현했습니다. 검색어가 없으면 전체 회원 목록, 있으면 검색 결과를 출력합니다. DB는 회원정보와 학습 기록을 보관하고, Session은 로그인한 브라우저의 인증 상태를 나타냅니다. 검색 결과와 인증 주체는 별개입니다. Servlet이 요청을 처리하고 DAO가 SQL을 실행하며 JSP가 출력합니다. 오늘의 질문은 재시작 후 재로그인과 빈 검색어 전체 목록으로 확인합니다.

## 다운로드와 검증

- [GitHub: complete source](https://github.com/itlects/2026-2_javaapp/tree/main/Week10/w10-mysql)
- [Google Drive: Week 10](https://drive.google.com/drive/folders/1DBCr5IpCgIt9lLwWRynU7YopeV6pe-J6)

[최신 완성본 ZIP·WAR·한글/영문 워크북 다운로드](https://drive.google.com/drive/folders/1GQXcz8fg_u8KONSnpZHKuEK5TOznab34)

이번 개정 검증: Linux / Java 21 / Tomcat 10.1.62 / MySQL 8.0.46에서 **26개 항목 통과**. 회원 0명 시작 → 웹 회원가입 → Java 자동 비밀번호 처리 → 로그인·검색 → DB·Tomcat 재시작 후 재로그인을 확인하고 화면 9장을 새로 캡처했습니다. [개정 검증 기록](https://github.com/itlects/2026-2_javaapp/blob/main/Week10/w10-mysql/docs/verification-signup.json). 기존 53개 검증 기록은 이전 구성의 기준선으로 보관합니다. Windows/Eclipse GUI는 직접 실행하지 않았습니다.
