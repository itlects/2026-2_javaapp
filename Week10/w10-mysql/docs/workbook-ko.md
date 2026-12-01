# 10주차 MySQL 워크북

최신 설명과 Windows/Eclipse 설정 화면: [Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)


> 오늘의 질문: 회원가입 뒤 Tomcat을 재시작해도 같은 계정으로 로그인할 수 있을까요? 대시보드의 검색어를 비우면 어떤 회원들이 표시되어야 할까요?

[최신 완성본 ZIP 직접 다운로드](https://drive.google.com/file/d/1ZOV38jxZQrN8qaOyI_gdL3cjkUwcQ9V9/view)

# 워크북의 개요

<p />

<details>
<summary>개발환경과 완성본</summary>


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
</details>

<details>
<summary>화면과 9주차의 연결</summary>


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
</details>

<details>
<summary>예시화면</summary>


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
</details>

<p />

# 1. 학습목표

- 회원가입 폼의 POST 파라미터를 Servlet에서 검증하고 MySQL에 저장한다.
- DB 비밀번호 해시를 검증하고 Session으로 로그인 상태를 유지한다.
- GET 검색어가 없으면 전체 회원, 있으면 일치하는 회원 목록을 출력한다.
- DB 학습 목록과 로그인 회원의 학습 현황을 JSP에 출력한다.
- 실패 시 forward, 성공 시 redirect, 로그아웃 시 invalidate를 설명하고 검증한다.

<details>
<summary>2\. 이론</summary>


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
학생은 회원가입 화면에 일반 비밀번호만 입력합니다. Java가 안전한 저장 형태로 자동 변환하므로 해시 문자열을 만들거나 입력할 필요가 없습니다. [Passwords.java](http://Passwords.java)는 제공 코드를 사용하고, 이번 주에는 내부 알고리즘 구현을 필수 학습으로 다루지 않습니다.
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
</details>

<details>
<summary>3\. 예제와 요청 흐름</summary>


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
</details>

<details>
<summary>4\. 실습 및 과제 — 순서대로 따라 하기</summary>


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

<details>
<summary>단계 1. MySQL 준비 — table 생성, 사용 계정 생성</summary>


- MySQL80 서비스를 실행하고 Workbench에 기존 관리자 계정(root / 1234)으로 접속합니다. 아래 SQL 전체를 실행하세요. <b>지금은 DB·테이블·학습 항목만 준비합니다. 회원은 단계 5에서 웹 회원가입 화면으로 만듭니다. 해시 문자열을 복사하거나 입력하는 작업은 없습니다.</b>

<table header-row="true">
<colgroup>
<col width="152.9444580078125" />
<col width="254.00001525878906" />
<col width="289.00001525878906" />
</colgroup>
<tr>
<td>
계정
</td>
<td>
만드는 위치·시점
</td>
<td>
사용하는 곳
</td>
</tr>
<tr>
<td>
root / 1234
</td>
<td>
이미 사용 중인 MySQL 관리자 계정
</td>
<td>
Workbench에서 아래 SQL 실행
</td>
</tr>
<tr>
<td>
week10\_app / 1234
</td>
<td>
아래 CREATE USER 명령으로 추가 생성
</td>
<td>
Java → MySQL 연결 (프로그램실행계정)
</td>
</tr>
<tr>
<td>
student, learner2
</td>
<td>
서버 실행 후 웹 회원가입 화면에서 직접 생성
</td>
<td>
브라우저 로그인 (웹회원 계정) 
</td>
</tr>
</table>

<p>
계정을 추가합니다. 
</p>

```sql
create user if not exists  'week10_app'@'localhost' identified by '1234';
```

<p>
기존 root 계정은 바뀌지 않습니다. 이미 week10\_app 계정이 있으면 비밀번호만 1234 으로 변경해놓겠습니다. 
</p>

```sql
ALTER USER 'week10_app'@'localhost' IDENTIFIED BY '1234';
```

<p />

- 다음의 sql을 실행해서  table 을 생성합니다.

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

<p />

<p />

[설정 화면 1 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)
</details>

<details>
<summary>단계 2. Eclipse에서 Maven WAR 프로젝트 만들기</summary>


1. File → New → Other → Maven → Maven Project를 선택합니다.

[설정 화면 2 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

1. Create a simple project (skip archetype selection)를 체크합니다.
2. Group Id edu.week10, Artifact Id w10\_wb, Version 1.0.0, Packaging war, Name w10\_wb 으로 Finish합니다.

[설정 화면 3 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 4 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

3. 아래 pom.xml 전체로 교체하여 저장합니다. Project 우클릭 → Maven → Update Project를 실행합니다.

[설정 화면 5 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

4. Properties → Java Build Path → JRE System Library를 JDK 21로, Java Compiler를 21로 설정합니다.

[설정 화면 6 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 7 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 8 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

5. Properties → Project Facets에서 Java 21, Dynamic Web Module 6.0을 설정하고 Targeted Runtimes에 Tomcat 10.1을 지정합니다. Tomcat Runtime의 실행 JRE도 JDK 21이어야 합니다.

[설정 화면 9 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 10 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 11 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 12 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

<ol start="6">
<li>
Web Project Settings → Context root를 w10\_wb으로 지정합니다. 

[설정 화면 13 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)
</li>
<li>
Deployment Assembly에서 src/main/webapp → /, Java 출력 → WEB-INF/classes, Maven Dependencies → WEB-INF/lib를 확인합니다.
</li>
</ol>

[설정 화면 14 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

이 행이 없으면 다음 순서로 추가하세요.

| Source | Deploy Path |
| --- | --- |
| <b>Maven Dependencies</b> | <b><code>/WEB-INF/lib</code></b> |

1. 오른쪽 <b>Add…</b> 클릭
2. <b>Java Build Path Entries</b> 선택 → <b>Next</b>
3. <b>Maven Dependencies</b> 체크 → <b>Finish</b>
4. 표에 <code>/WEB-INF/lib</code>로 추가됐는지 확인 → <b>Apply and Close</b>

<p />

[설정 화면 15 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 16 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

<p />

<p>
<code>pom.xml</code>은 <b>Java 21</b>로 설정되어 있지만, Eclipse 프로젝트 설정 일부가 <b>Java 25</b>로 남아 있으면 eclipse 편집기는 오류를 발생합니다. 
</p>

다음 순서로 맞춰주세요.

1. <b>프로젝트 </b><b><code>w10_wb</code></b><b> 우클릭 → Properties → Java Compiler</b>
   - <b>Enable project specific settings</b> 체크
   - <b>Compiler compliance level: </b><b><code>21</code></b>
   - <b>Apply</b>
2. <b>같은 창 → Java Build Path → Libraries</b>
   - <code>JRE System Library</code> 선택 → <b>Edit…</b>
   - <b>Execution environment: </b><b><code>JavaSE-21</code></b> 선택
   - 목록에 없으면 <b>Alternate JRE</b>에서 설치한 <b>JDK 21</b> 선택
3. <b>Project Facets</b>
   - <b>Java: </b><b><code>21</code></b>
   - <b>Dynamic Web Module: </b><b><code>6.0</code></b>
   - <b>Apply and Close</b>

[설정 화면 17 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

<p>
java compiler  21 버전을 설정했으므로 properties 에서 다음 설정을 확인합니다. 
</p>

[설정 화면 18 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 19 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

7. <b>프로젝트 우클릭 → Maven → Update Project…</b>
   - <code>w10_wb</code> 체크 → <b>OK</b>
8. 상단 <b>Project → Clean… → </b><b><code>w10_wb</code></b><b> 선택 → Clean</b>

[설정 화면 20 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 21 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

maven update 실행시 java version 오류가 발생하는 경우에는 pom.xml 에 다음 설정으로 21버전을 맞춰 주세요

```sql
	<properties>
	    <maven.compiler.release>21</maven.compiler.release>
	    <maven.compiler.source>21</maven.compiler.source>
	    <maven.compiler.target>21</maven.compiler.target>
	    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
	</properties>
```

<p />

7. 폴더구조를 다음과 같이 정리합니다.
   <ul>
   <li>
   src/main/java/edu/week10
   </li>
   <li>
   src/main/webapp/WEB-INF/views, data 폴더를 만듭니다. 
   </li>
   <li>
   simple Maven 프로젝트에서는 web.xml이 자동 생성되지 않을 수 있으므로 아래 경로에 직접 만듭니다. 
   </li>
   <li>
   w10\_wb/src/main/webapp/WEB-INF/web.xml

   <ul>
   <li>
    <b>WEB-INF 우클릭 → New → Other… → XML → XML File → Next</b>를 선택합니다.
   </li>
   </ul>

   [설정 화면 22 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

   [설정 화면 23 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

   [설정 화면 24 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

   [설정 화면 25 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

   <p />

   web.xml 의 내용을 다음 코드로 변경하세요.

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
   </li>
   </ul>

<p />

8. 아래 전체 파일을 순서대로 작성합니다. 같은 이름의 기존 파일은 완성본 코드로 교체합니다.
   <ul>
   <li>
   JSP는 WEB-INF/views에 두고 브라우저에서는 Servlet URL로 접속합니다.
   </li>
   <li>
   완성본을 가져오는 경우: 

   <ul>
   <li>
   ZIP 압축 해제 → File → Import → Maven → Existing Maven Projects → 압축 해제한 w10 폴더의 pom.xml 선택 → Finish → Maven Update. 
   </li>
   <li>
   github repository 저장소에서 받으면 Week10/w10-mysql을 선택합니다. 직접 작성 방식과 Import 방식 중 하나를 사용하세요.
   </li>
   </ul>
   </li>
   </ul>
</details>

<details>
<summary>단계 3. DB 환경변수 설정</summary>


eclipse에서 환경변수를 생성해서 등록하는 방법입니다. (다만, windows- os 에서의 path,  환경변수 등록하는 경우에는 edlipse에서 하지 않아도 됩니다. )

<ul>
<li>
Eclipse Servers → Tomcat → Open launch configuration → Environment에 아래 세 변수를 등록합니다. 
</li>
<li>
또는 Windows cmd에서 다음 setx 실행 후 모든 Eclipse 창을 닫고 다시 실행합니다. setx는 현재 실행 중인 Eclipse/Tomcat에 즉시 반영되지 않습니다.
</li>
</ul>

<p />

<b>Eclipse 아래쪽의 </b><b><code>Servers</code></b><b> 탭에서 Tomcat 설정을 열면 됩니다.</b>

1. <b>Servers 탭</b>을 선택하세요.
   <p>
   보이지 않으면 상단 <b>Window → Show View → Other… → Server → Servers → Open</b>을 선택합니다.
   </p>
2. 목록의 <b><code>Tomcat v10.1 Server at localhost</code></b><b>를 더블클릭</b>하세요.
   <p>
   프로젝트 아래가 아니라 <b>서버 이름</b>을 더블클릭합니다.
   </p>
3. 가운데 열린 서버 설정의 <b>Overview → General Information</b> 영역에서 <b><code>Open launch configuration</code></b> 링크를 클릭하세요.
4. 새 창 위쪽의 <b>Environment 탭</b>을 선택합니다.
5. \*New…\*\*를 눌러 다음 세 변수를 <b>하나씩</b> 추가하세요.

[설정 화면 26 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 27 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 28 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 29 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 30 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 31 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

```shell
setx W10_DB_URL "jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8"
setx W10_DB_USER "week10_app"
setx W10_DB_PASSWORD "1234"
```

[설정 화면 32 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

<ul>
<li>
여기의 TLS 비활성화·공개키 검색 허용은 로컬 수업용입니다.  실무에서는 실무환경에 맞춰 적용해야합니다. 
</li>
<li>
비밀번호는 실제 DB 계정과 일치시킵니다. 
</li>
<li>
Workbench 설치만으로 Java가 DB에 연결되는 것은 아닙니다. MySQL 서버 실행, Connector/J, JDBC URL·계정·권한 설정을 완료한 후에 코드에서 DB를 연결합니다.
</li>
</ul>

<p />
</details>

<details>
<summary>단계 4. 전체 소스 작성</summary>


<ul>
<li>
모든 경로는 프로젝트 루트 기준입니다. 설명합니다.
</li>
<li>
pom.xml → SQL → Db, Passwords, PortalDao → Web·Filter → Servlet → JSP·CSS 순서대로 소스를 작성하겠습니다.  (앞에서 이미 설정해놓은 소스가 있으면 다음 순번으로 이동하세요) 
</li>
<li>
소스에 표시된 한글은 영어 워크북에서도 UTF-8 확인을 위해 동일하게 사용합니다.
</li>
</ul>

<details>
<summary>4-01. pom.xml</summary>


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
</details>

<details>
<summary>4-02. data/setup.sql</summary>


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
</details>

<details>
<summary>4-03. src/main/java/edu/week10/[Db.java](http://Db.java)</summary>


[설정 화면 33 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

[설정 화면 34 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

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
</details>

<details>
<summary>4-04. src/main/java/edu/week10/[DatabaseLifecycle.java](http://DatabaseLifecycle.java)</summary>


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
</details>

<details>
<summary>4-05. src/main/java/edu/week10/[Passwords.java](http://Passwords.java)</summary>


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

<p />

- hash(String password)
  - 이 메서드는 <b>입력받은 비밀번호를 DB에 저장할 해시 문자열로 만드는 함수</b>입니다.
  - 각 부분은 다음의 역할을 합니다.
    | 코드 | 의미 |
    | --- | --- |
    | <code>String password</code> | 회원가입 화면에서 입력한 비밀번호 |
    | <code>new byte[16]</code> | salt를 담을 16바이트 공간 생성 |
    | <code>new SecureRandom().nextBytes(salt)</code> | salt를 예측하기 어려운 난수로 채움 |
    | <code>derive(password, salt, ITERATIONS)</code> | 비밀번호와 salt로 PBKDF2 계산 수행 |
    | <code>Base64...encodeToString(...)</code> | 바이트 배열을 DB에 저장하기 쉬운 문자열로 변환 |

    <p>
    <b>salt는 같은 비밀번호를 사용해도 저장되는 해시가 달라지게 하는 무작위 값</b>입니다. 예를 들어 두 학생이 모두 <code>Java1234!</code>를 사용하더라도, 가입할 때 생성되는 salt가 달라 서로 다른 해시가 저장됩니다.
    </p>

    <p />

    - 반환하는 문자열의 구조

    ```sql
    pbkdf2$반복횟수$salt문자열$계산된해시문자열
    ```

    <ul>
    <li>
     예제의 <code>ITERATIONS</code>가 <code>210000</code>이므로 다음 형태가 됩니다.
    </li>
    </ul>

    <p> </p>

    ```sql
    pbkdf2$210000$...salt...$...해시...
    ```

    - <code>pbkdf2</code>: 어떤 방식으로 계산했는지 표시
    - <code>210000</code>: 계산 반복 횟수
    - <code>salt</code>: 로그인 때 같은 조건으로 다시 계산하기 위해 저장
    - 마지막 값: 비밀번호 검증에 사용할 계산 결과

    <p>
    <b>Base64는 암호화나 해시 계산이 아니라, 바이트를 문자열로 표현하는 변환</b>입니다. 실제 비밀번호 해시 계산은 <code>derive()</code>가 수행합니다.
    </p>

    <p>
    “회원가입에서 입력한 비밀번호를 그대로 저장하지 않고, 무작위 값과 함께 반복 계산한 결과를 저장합니다. 로그인할 때는 저장된 salt와 반복 횟수로 다시 계산하여 결과가 같은지 확인합니다”
    </p>
</details>

<details>
<summary>4-06. src/main/java/edu/week10/[PortalDao.java](http://PortalDao.java)</summary>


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

<p />

<p>
<code>portalDao</code>는 <b>회원가입·로그인·목록·검색에 필요한 SQL을 실행하는 클래스</b>입니다. 
</p>

DAO는 <i>Data Access Object</i>, 즉 데이터베이스에 접근하는 역할을 뜻합니다.

Servlet이 요청을 받아 <code>PortalDao</code>를 호출하고, 돌려받은 결과를 JSP에 전달합니다.

| 메서드 | 역할 | DB 처리 |
| --- | --- | --- |
| <code>authenticate(id, password)</code> | 로그인 정보 확인 | 회원 조회 <code>SELECT</code> |
| <code>register(id, password, name, className)</code> | 회원가입 | 회원·초기 학습 현황 <code>INSERT</code> |
| <code>members(keyword)</code> | 회원 전체 목록 또는 검색 | 회원 조회 <code>SELECT</code> |
| <code>items()</code> | 공통 학습 목록 조회 | 학습 항목 조회 <code>SELECT</code> |
| <code>progress(userId)</code> | 특정 회원의 학습 현황 조회 | 학습 항목·개인 상태 연결 조회 |

<p />

<details>
<summary>1\. <code>authenticate()</code> — 로그인 확인</summary>


```txt
public static Map<String, String> authenticate(
        String id, String password) throws SQLException
```

입력받은 아이디로 회원을 찾고, 비밀번호가 맞는지 확인합니다.

```txt
String sql = "SELECT user_id, display_name, class_name, password_hash "
        + "FROM members WHERE user_id = ?";
```

<code>?</code>에는 다음 코드로 아이디를 넣습니다.

```txt
ps.setString(1, id);
```

예를 들어 <code>id</code>가 <code>"student"</code>라면 <b>student 회원 한 명을 조회</b>합니다.

```txt
if (!rs.next()
        || !Passwords.verify(password, rs.getString("password_hash"))) {
    return null;
}
```

- <code>rs.next()</code>가 <code>false</code>이면 해당 회원이 없습니다.
- 회원이 있어도 <code>Passwords.verify()</code>가 <code>false</code>이면 비밀번호가 틀렸습니다.
- 두 경우 모두 <code>null</code>을 반환하여 로그인 실패를 알립니다.

성공하면 다음 정보를 반환합니다.

```txt
return Map.of(
        "userId", rs.getString("user_id"),
        "displayName", rs.getString("display_name"),
        "className", rs.getString("class_name"));
```

<code>Map</code>은 <b>항목 이름과 값을 묶은 자료</b>입니다.

| 항목 이름 | 반환값 예시 |
| --- | --- |
| <code>userId</code> | <code>student</code> |
| <code>displayName</code> | <code>JAVA 학습자</code> |
| <code>className</code> | <code>JAVA A반</code> |

<b>세션 저장은 이 메서드가 아니라, 결과를 받은 </b><b><code>LoginServlet</code></b><b>이 수행합니다.</b>

<p />

<p />
</details>

<details>
<summary>2\. <code>register()</code> — 회원가입</summary>


```txt
public static void register(
        String id,
        String password,
        String name,
        String className) throws SQLException
```

회원가입 화면에서 입력한 정보를 DB에 저장합니다.

먼저 비밀번호를 저장용 해시로 바꿉니다.

```txt
String hash = Passwords.hash(password);
```

그다음 회원정보를 저장합니다.

```txt
INSERT INTO members (
    user_id, display_name, class_name, password_hash
)
VALUES (?, ?, ?, ?)
```

각 <code>?</code>에 값을 순서대로 넣습니다.

```txt
ps.setString(1, id);
ps.setString(2, name);
ps.setString(3, className);
ps.setString(4, hash);

ps.executeUpdate();
```

회원정보 저장 후에는 <b>그 회원의 초기 학습 현황도 자동으로 생성</b>합니다.

```txt
INSERT INTO learning_progress (
    user_id, item_id, status
)
SELECT ?, item_id, 'NOT_STARTED'
FROM learning_items
```

학습 항목이 3개라면 새 회원의 학습 현황도 <b>미시작 상태로 3행</b> 만들어집니다.

이 두 저장 작업은 함께 성공해야 합니다.

```txt
con.setAutoCommit(false);
```

자동 확정을 잠시 끄고 작업을 묶습니다. 이를 <b>트랜잭션</b>이라고 합니다.

| 코드 | 의미 |
| --- | --- |
| <code>con.commit()</code> | 두 저장 작업이 모두 성공하면 최종 반영 |
| <code>con.rollback()</code> | 중간에 실패하면 이번 작업을 취소 |

따라서 회원만 저장되고 학습 현황은 빠지는 불완전한 가입을 방지합니다.

<p />
</details>

<details>
<summary>3\. <code>members()</code> — 회원 목록과 검색</summary>


```txt
public static List<Map<String, String>> members(
        String keyword) throws SQLException
```

검색어 유무에 따라 SQL을 다르게 구성합니다.

```txt
boolean search = !keyword.isBlank();
```

- 검색어가 비어 있으면 <code>search</code>는 <code>false</code>
- 검색어가 있으면 <code>search</code>는 <code>true</code>

| 입력 | 실행 동작 |
| --- | --- |
| <code>""</code> | 전체 회원 조회 |
| <code>"student"</code> | 아이디·이름·반에 student가 포함된 회원 검색 |
| <code>"JAVA A반"</code> | 아이디·이름·반에 JAVA A반이 포함된 회원 검색 |

검색할 때는 다음 조건을 붙입니다.

```txt
WHERE user_id LIKE ? ESCAPE '!'
   OR display_name LIKE ? ESCAPE '!'
   OR class_name LIKE ? ESCAPE '!'
```

검색어 양쪽에 <code>%</code>를 붙이면 <b>문자열에 검색어가 포함되는지</b> 찾습니다.

```txt
String pattern = "%" + ... + "%";
```

중간의 <code>replace()</code>는 사용자가 입력한 <code>%</code>, <code>_</code>, <code>!</code>를 검색용 특수기호가 아닌 <b>문자 자체로 찾도록 처리</b>하는 코드입니다.

조회한 회원 한 명씩을 <code>Map</code>으로 만들고 목록에 넣습니다.

```txt
while (rs.next()) {
    rows.add(Map.of(
            "userId", rs.getString("user_id"),
            "displayName", rs.getString("display_name"),
            "className", rs.getString("class_name")));
}
```

즉, <b>Map 하나는 회원 한 명, List는 여러 회원의 목록</b>입니다. 결과가 없으면 빈 목록을 반환합니다. 비밀번호와 해시는 반환하지 않습니다.

<p />
</details>

<details>
<summary>4\. <code>items()</code> — 공통 학습 목록</summary>


```txt
public static List<Map<String, Object>> items()
        throws SQLException
```

모든 학생에게 보여줄 공통 학습 항목을 조회합니다.

```txt
SELECT item_id, title, description
FROM learning_items
ORDER BY sort_order, item_id
```

조회 결과의 각 행에서 다음 정보를 꺼냅니다.

| 항목 | 예시 |
| --- | --- |
| <code>itemId</code> | <code>1</code> |
| <code>title</code> | <code>JSP 기본 구조</code> |
| <code>description</code> | <code>JSP 지시어와 화면 구성</code> |

여기서는 번호가 정수이고 제목·설명이 문자열이므로, 서로 다른 값의 종류를 담을 수 있는 <code>Map<String, Object></code>를 사용합니다.
</details>

<details>
<summary>5\. <code>progress()</code> — 로그인 회원의 학습 현황</summary>


```txt
public static List<Map<String, Object>> progress(
        String userId) throws SQLException
```

<b>공통 학습 항목에 특정 회원의 학습 상태를 연결하여 조회</b>합니다.

```txt
FROM learning_items i
LEFT JOIN learning_progress p
    ON i.item_id = p.item_id
   AND p.user_id = ?
```

- <code>i</code>: 공통 학습 항목
- <code>p</code>: 회원별 학습 현황
- <code>?</code>: 조회할 회원의 아이디

<code>LEFT JOIN</code>을 사용하므로 회원의 현황 행이 아직 없는 학습 항목도 목록에 나옵니다.

```txt
COALESCE(p.status, 'NOT_STARTED')
```

현황이 없어서 상태가 <code>NULL</code>이면 <code>NOT_STARTED</code>로 표시합니다.

DB의 상태 코드는 화면에 보여줄 한글로 바꿉니다.

```txt
String label = switch (status) {
    case "COMPLETED" -> "완료";
    case "IN_PROGRESS" -> "학습 중";
    default -> "미시작";
};
```

<b>이 메서드에 전달할 </b><b><code>userId</code></b><b>는 </b><b><code>HomeServlet</code></b><b>이 로그인 세션에서 가져옵니다.</b> 회원 검색어를 바꾸더라도 개인 학습 현황의 주인이 바뀌지 않는 이유입니다.
</details>

<details>
<summary>공통으로 사용하는 코드</summary>


```txt
try (Connection con = Db.open();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ...
}
```

| 코드 | 역할 |
| --- | --- |
| <code>Db.open()</code> | <code>week10_app</code> 계정으로 MySQL 연결 |
| <code>PreparedStatement</code> | SQL 준비 및 <code>?</code>에 입력값 바인딩 |
| <code>executeQuery()</code> | SELECT 실행, 조회 결과 반환 |
| <code>executeUpdate()</code> | INSERT·UPDATE·DELETE 실행 |
| <code>ResultSet</code> | 조회 결과를 한 행씩 읽는 객체 |
| <code>try (...)</code> | 작업 후 연결·SQL 객체·조회 결과를 자동으로 닫음 |
| <code>throws SQLException</code> | DB 오류를 호출한 Servlet에 전달 |

<p />
</details>
</details>

<details>
<summary>4-07. src/main/java/edu/week10/[Web.java](http://Web.java)</summary>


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

<p />

<details>
<summary>해설</summary>


<code>Web</code> 클래스는 <b>여러 Servlet에서 반복해서 사용하는 웹 처리 코드를 모아 둔 도우미 클래스</b>입니다. DB에 접근하는 <code>PortalDao</code>와 달리, <b>폼 제출 확인과 화면 이동</b>을 담당합니다.

<table header-row="true">
<colgroup>
<col />
<col width="335.00001525878906" />
</colgroup>
<tr>
<td>
메서드
</td>
<td>
역할
</td>
</tr>
<tr>
<td>
<code>csrf(session)</code>
</td>
<td>
폼 제출 확인용 토큰을 준비
</td>
</tr>
<tr>
<td>
<code>validCsrf(req)</code>
</td>
<td>
제출된 토큰이 세션의 토큰과 같은지 검사
</td>
</tr>
<tr>
<td>
<code>redirect(req, resp, path)</code>
</td>
<td>
프로젝트 경로를 붙여 다른 주소로 이동
</td>
</tr>
</table>

### 1. <code>private Web()</code> — 객체 생성을 막는 생성자

```txt
private Web() { }
```

<code>Web</code>은 객체를 만들 필요 없이 사용하는 클래스입니다.

```txt
Web.csrf(session);
Web.validCsrf(req);
Web.redirect(req, resp, "/login");
```

모든 메서드가 <code>static</code>이므로 이렇게 <b>클래스 이름으로 직접 호출</b>합니다. <code>private</code> 생성자는 외부에서 <code>new Web()</code>으로 객체를 만드는 것을 막습니다.

### 2. <code>csrf()</code> — 폼 제출 확인용 토큰 준비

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

먼저 세션에 저장된 <code>"csrf"</code> 값을 읽습니다.

```txt
String token = (String) session.getAttribute("csrf");
```

토큰이 없으면 새 문자열을 만들어 세션에 저장합니다.

```txt
token = UUID.randomUUID().toString();
session.setAttribute("csrf", token);
```

이미 있다면 기존 토큰을 그대로 반환합니다.

<b>토큰은 서버가 발급하는 폼 확인표</b>라고 생각하면 됩니다. 로그인·회원가입 화면을 열 때 Servlet이 다음처럼 준비합니다.

```txt
Web.csrf(req.getSession());
```

JSP에서는 토큰을 숨겨진 입력 항목에 넣습니다.

```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope.csrf}">
```

화면에는 보이지 않지만 사용자가 제출 버튼을 누르면 다른 입력값과 함께 서버로 전송됩니다.

### 3. <code>validCsrf()</code> — 제출된 토큰 검사

```txt
public static boolean validCsrf(HttpServletRequest req) {
    HttpSession session = req.getSession(false);

    return session != null
            && session.getAttribute("csrf") != null
            && session.getAttribute("csrf")
                    .equals(req.getParameter("csrf"));
}
```

다음 세 조건을 모두 확인합니다.

<table header-row="true">
<colgroup>
<col />
<col width="268.70738220214844" />
</colgroup>
<tr>
<td>
검사
</td>
<td>
의미
</td>
</tr>
<tr>
<td>
<code>session != null</code>
</td>
<td>
기존 세션이 있는가?
</td>
</tr>
<tr>
<td>
<code>session.getAttribute("csrf") != null</code>
</td>
<td>
서버가 저장한 토큰이 있는가?
</td>
</tr>
<tr>
<td>
<code>.equals(req.getParameter("csrf"))</code>
</td>
<td>
제출된 토큰이 저장한 토큰과 같은가?
</td>
</tr>
</table>

여기서 두 값의 출처를 구분해야 합니다.

```txt
session.getAttribute("csrf")  // 서버의 세션에 저장된 값
req.getParameter("csrf")      // 브라우저가 폼으로 제출한 값
```

<code>getSession(false)</code>는 <b>기존 세션만 가져오고, 없으면 새로 만들지 않고 </b><b><code>null</code></b><b>을 반환</b>합니다.

또한 <code>&&</code>는 앞 조건이 거짓이면 뒤 조건을 실행하지 않으므로, 세션이 없을 때 <code>session.getAttribute(...)</code>를 호출하는 오류를 방지합니다.

Servlet에서는 다음처럼 사용합니다.

```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 다시 열어 주세요.");
    return;
}
```

토큰이 없거나 다르면 처리를 중단합니다. <b>이 검사는 CSRF 방어를 위한 것이며, 아이디·비밀번호 확인이나 로그인 여부 검사를 대신하지 않습니다.</b>

### 4. <code>redirect()</code> — 프로젝트 경로를 붙여 이동

```txt
public static void redirect(
        HttpServletRequest req,
        HttpServletResponse resp,
        String path) throws IOException {

    resp.sendRedirect(req.getContextPath() + path);
}
```

<code>req.getContextPath()</code>는 현재 웹 프로젝트의 접속 경로를 반환합니다.

현재 설정하신 Context root가 <code>w10_wb</code>라면 다음과 같습니다.

```txt
req.getContextPath()   // "/w10_wb"
```

따라서 다음 호출은:

```txt
Web.redirect(req, resp, "/login");
```

실제로 아래 주소로 이동하도록 브라우저에 요청합니다.

```txt
http://localhost:8080/w10_wb/login
```

| 호출 | 이동 경로 |
| --- | --- |
| <code>Web.redirect(req, resp, "/login")</code> | <code>/w10_wb/login</code> |
| <code>Web.redirect(req, resp, "/dashboard")</code> | <code>/w10_wb/dashboard</code> |
| <code>Web.redirect(req, resp, "/login?registered=1")</code> | <code>/w10_wb/login?registered=1</code> |

프로젝트 경로를 코드마다 직접 쓰지 않으므로, <b>Context root를 바꿔도 같은 코드를 사용할 수 있습니다.</b> 호출할 때 <code>path</code>는 <code>"/login"</code>처럼 <code>/</code>로 시작하도록 전달합니다.

회원가입을 예로 들면 <b>폼을 열 때 </b><b><code>csrf()</code></b><b>로 토큰 준비 → 제출할 때 </b><b><code>validCsrf()</code></b><b>로 확인 → 저장 성공 후 </b><b><code>redirect()</code></b><b>로 로그인 화면 이동</b> 순서로 사용합니다.
</details>
</details>

<details>
<summary>4-08. src/main/java/edu/week10/[CommonFilter.java](http://CommonFilter.java)</summary>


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

<details>
<summary>해설</summary>


<code>CommonFilter</code>는 <b>요청이 Servlet에 도착하기 전에 공통 처리를 수행하는 클래스</b>입니다.

이번 예제에서는 세 가지 일을 합니다.

<table header-row="true">
<colgroup>
<col />
<col width="391.99998474121094" />
</colgroup>
<tr>
<td>
처리
</td>
<td>
목적
</td>
</tr>
<tr>
<td>
UTF-8 인코딩 지정
</td>
<td>
한글 입력·출력 처리
</td>
</tr>
<tr>
<td>
캐시 저장 금지
</td>
<td>
로그인 화면과 회원정보가 캐시에 남는 것을 줄임
</td>
</tr>
<tr>
<td>
로그인 여부 확인
</td>
<td>
비로그인 사용자의 대시보드 접근 차단
</td>
</tr>
</table>

### 1. <code>@WebFilter("/*")</code> — 모든 요청에 적용

```txt
@WebFilter("/*")
public class CommonFilter implements Filter {
```

<code>/*</code>는 <b>현재 웹 애플리케이션의 모든 URL 경로</b>를 의미합니다.

현재 Context root가 <code>w10_wb</code>이므로 다음 요청들도 이 필터를 거칩니다.

```txt
/w10_wb/signup
/w10_wb/login
/w10_wb/items
/w10_wb/dashboard
/w10_wb/style.css
```

<code>implements Filter</code>는 이 클래스가 Servlet 필터로 동작한다는 선언입니다. Tomcat이 필터를 등록하고 요청이 들어오면 <code>doFilter()</code>를 호출합니다.

### 2. <code>doFilter()</code>의 매개변수

```txt
public void doFilter(
        ServletRequest request,
        ServletResponse response,
        FilterChain chain)
        throws IOException, ServletException {
```

<table header-row="true">
<colgroup>
<col />
<col width="387.99998474121094" />
</colgroup>
<tr>
<td>
매개변수
</td>
<td>
의미
</td>
</tr>
<tr>
<td>
<code>request</code>
</td>
<td>
브라우저에서 들어온 요청
</td>
</tr>
<tr>
<td>
<code>response</code>
</td>
<td>
브라우저로 보낼 응답
</td>
</tr>
<tr>
<td>
<code>chain</code>
</td>
<td>
다음 필터나 요청 대상 Servlet으로 처리를 넘기는 객체
</td>
</tr>
</table>

다음 코드는 HTTP 전용 기능을 사용하기 위한 형변환입니다.

```txt
HttpServletRequest req = (HttpServletRequest) request;
HttpServletResponse resp = (HttpServletResponse) response;
```

이를 통해 세션 확인, URL 경로 확인, 응답 헤더 지정 등을 할 수 있습니다.

### 3. 한글 인코딩 지정

```txt
req.setCharacterEncoding("UTF-8");
resp.setCharacterEncoding("UTF-8");
```

- <code>req</code>: 폼으로 전송된 요청 본문을 UTF-8로 읽도록 지정합니다.
- <code>resp</code>: 문자 응답을 UTF-8로 작성하도록 지정합니다.

<b>요청 파라미터를 읽기 전에</b> 인코딩을 설정하는 것이 중요합니다. 예를 들어 Servlet에서 다음 코드를 실행하기 전에 필터가 먼저 적용됩니다.

```txt
String name = req.getParameter("displayName");
```

JSP의 <code>pageEncoding</code>과 <code>contentType</code> 설정도 함께 유지합니다. GET 주소의 한글 파라미터 해석은 Tomcat의 URL 인코딩 설정도 관련됩니다.

### 4. 브라우저에 응답 저장 금지 요청

```txt
resp.setHeader("Cache-Control", "no-store");
```

브라우저와 중간 캐시에 <b>이번 응답을 저장하지 말라고 지시</b>합니다. 로그인한 회원정보가 캐시에 남는 것을 줄이기 위한 설정입니다.

이 코드가 세션을 종료하거나 로그아웃시키는 것은 아닙니다. 로그아웃은 별도로 <code>session.invalidate()</code>로 처리합니다.

### 5. 로그인 확인이 필요한 경로 선택

```txt
if ("/home".equals(req.getServletPath())
        || "/dashboard".equals(req.getServletPath())) {
```

필터는 모든 요청에 적용되지만, <b>로그인 검사는 </b><b><code>/home</code></b><b>과 </b><b><code>/dashboard</code></b><b>에만 수행</b>합니다.

<code>getServletPath()</code>는 Context root를 제외한 경로를 반환합니다.

| 브라우저 요청 경로 | <code>getServletPath()</code> 결과 | 로그인 검사 |
| --- | --- | --- |
| <code>/w10_wb/login</code> | <code>/login</code> | 하지 않음 |
| <code>/w10_wb/signup</code> | <code>/signup</code> | 하지 않음 |
| <code>/w10_wb/items</code> | <code>/items</code> | 하지 않음 |
| <code>/w10_wb/dashboard</code> | <code>/dashboard</code> | 수행 |
| <code>/w10_wb/home</code> | <code>/home</code> | 수행 |

따라서 코드에 <code>/w10_wb/dashboard</code>라고 작성할 필요가 없습니다.

### 6. 기존 세션에서 로그인 상태 확인

```txt
HttpSession session = req.getSession(false);
```

<code>false</code>는 <b>기존 세션만 가져오고, 없으면 새로 만들지 않는다</b>는 뜻입니다.

```txt
if (session == null
        || session.getAttribute("loginUser") == null) {
```

다음 두 경우를 비로그인 상태로 판단합니다.

- 세션 자체가 없는 경우
- 세션은 있지만 <code>"loginUser"</code>가 없는 경우

로그인 화면을 열면서 CSRF 토큰용 세션이 만들어질 수도 있으므로, <b>세션이 있다는 사실만으로 로그인했다고 판단하면 안 됩니다.</b>

로그인 성공 시 <code>LoginServlet</code>이 다음 값을 저장해야 합니다.

```txt
session.setAttribute("loginUser", member.get("userId"));
```

### 7. 비로그인 사용자는 로그인 화면으로 이동

```txt
Web.redirect(req, resp, "/login");
return;
```

현재 프로젝트에서는 다음 주소로 이동합니다.

```txt
http://localhost:8080/w10_wb/login
```

뒤의 <b><code>return</code></b><b>이 중요합니다.</b> 현재 처리를 끝내서, 보호 대상인 대시보드 Servlet까지 실행되지 않게 합니다.

### 8. 통과한 요청은 다음 처리로 전달

```txt
chain.doFilter(request, response);
```

공통 처리가 끝났고 접근도 허용되었다면, 다음 필터가 있으면 그 필터로, 없으면 요청 대상 Servlet이나 리소스로 전달합니다.

예를 들어 <code>/dashboard</code> 요청은 다음처럼 동작합니다.

| 상태 | 처리 결과 |
| --- | --- |
| 로그인 전 | <code>CommonFilter</code>에서 로그인 화면으로 이동 |
| 로그인 후 | 필터 통과 → <code>HomeServlet</code> 실행 → 대시보드 출력 |

“CommonFilter는 Servlet 앞에서 한글 설정을 하고, 보호된 화면에 들어갈 때 로그인 확인을 하는 공통 관문” 입니다.
</details>
</details>

<details>
<summary>4-09. src/main/java/edu/week10/[SignupServlet.java](http://SignupServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>SignupServlet</code>은 <b>회원가입 화면을 보여주고, 제출된 입력값을 확인한 뒤 회원정보 저장을 요청하는 클래스</b>입니다.

같은 <code>/signup</code> 주소라도 요청 방식에 따라 다른 메서드가 실행됩니다.

| 사용자 동작 | 요청 | 실행 메서드 |
| --- | --- | --- |
| 회원가입 화면 열기 | <code>GET /signup</code> | <code>doGet()</code> |
| ‘가입하기’ 버튼 클릭 | <code>POST /signup</code> | <code>doPost()</code> |

현재 프로젝트에서는 <code>http://localhost:8080/w10_wb/signup</code>으로 접속합니다.

### 1. Servlet 등록

```txt
@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
```

<code>@WebServlet("/signup")</code>은 <b>이 주소의 요청을 SignupServlet이 처리한다</b>는 설정입니다.

<code>HttpServlet</code>을 상속하므로 GET과 POST 요청을 각각 <code>doGet()</code>, <code>doPost()</code>에서 처리할 수 있습니다.

### 2. <code>doGet()</code> — 회원가입 화면 열기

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

두 작업을 수행합니다.

1. <code>Web.csrf(req.getSession())</code>으로 폼 제출 확인용 토큰을 준비합니다.
2. <code>show(req, resp)</code>로 회원가입 JSP를 보여줍니다.

이 단계에서는 <b>회원정보를 DB에 저장하지 않습니다.</b>

### 3. <code>doPost()</code> — 제출된 회원정보 처리

‘가입하기’를 누르면 다음 순서로 처리합니다.

<b>토큰 검사 → 입력값 읽기 → 입력 조건 검사 → DB 저장 요청 → 결과에 따라 화면 이동</b>

먼저 토큰을 검사합니다.

```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 다시 열어 주세요.");
    return;
}
```

토큰이 없거나 올바르지 않으면 HTTP 403 응답을 보내고 종료합니다. <code>return</code> 이후에는 회원 저장 코드가 실행되지 않습니다.

다음으로 폼에서 전송한 값을 읽습니다.

```txt
String id = trim(req.getParameter("userId"));
String name = trim(req.getParameter("displayName"));
String className = trim(req.getParameter("className"));
String password = req.getParameter("password");
String confirm = req.getParameter("confirmPassword");
```

<code>getParameter()</code>의 문자열은 <b>JSP 입력 태그의 </b><b><code>name</code></b><b>과 일치</b>해야 합니다.

| JSP의 <code>name</code> | Java 변수 | 의미 |
| --- | --- | --- |
| <code>userId</code> | <code>id</code> | 아이디 |
| <code>displayName</code> | <code>name</code> | 이름 |
| <code>className</code> | <code>className</code> | 반 |
| <code>password</code> | <code>password</code> | 비밀번호 |
| <code>confirmPassword</code> | <code>confirm</code> | 비밀번호 확인 |

아이디·이름·반은 앞뒤 공백을 제거합니다. <b>비밀번호는 입력값을 임의로 바꾸지 않도록 </b><b><code>trim()</code></b><b>하지 않습니다.</b>

### 4. 입력 조건 검사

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

<code>||</code>는 <b>조건 중 하나라도 참이면</b> 전체 조건이 참이라는 뜻입니다. 여기서는 하나라도 잘못 입력했는지 검사합니다.

| 항목 | 허용 조건 |
| --- | --- |
| 아이디 | 영문·숫자·밑줄로 구성된 4\~40자 |
| 이름 | 공백만 입력할 수 없고, 최대 50자 |
| 반 | 공백만 입력할 수 없고, 최대 50자 |
| 비밀번호 | 8\~128자 |
| 비밀번호 확인 | 비밀번호와 동일 |

조건을 만족하지 않으면 오류 메시지를 요청에 저장합니다.

```txt
req.setAttribute("error",
        "입력 조건과 비밀번호 확인을 확인하세요.");

show(req, resp);
return;
```

<code>show()</code>가 같은 요청을 JSP로 전달하므로 JSP에서 다음처럼 메시지를 출력할 수 있습니다.

```txt
<c:out value="${requestScope.error}"/>
```

브라우저의 입력 제한과 별개로, <b>서버에서도 입력값을 검사</b>하는 것입니다.

### 5. <code>PortalDao.register()</code> — DB 저장 요청

```txt
PortalDao.register(id, password, name, className);
```

검사를 통과하면 <code>PortalDao</code>에 저장을 맡깁니다.

| 클래스 | 담당 |
| --- | --- |
| <code>SignupServlet</code> | 입력값 검사·성공 및 실패 처리 |
| <code>PortalDao</code> | 회원정보와 초기 학습 현황 저장 |
| <code>Passwords</code> | 비밀번호 해시 생성 |

즉, <code>SignupServlet</code>이 직접 SQL을 실행하거나 해시를 계산하는 것은 아닙니다.

### 6. DB 오류 처리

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

현재 예제에서 MySQL 오류 코드 <code>1062</code>는 <b>같은 아이디가 이미 저장되어 중복된 경우</b>를 처리하는 데 사용합니다.

- 중복 아이디: 회원가입 화면에 안내 문구 표시
- 그 밖의 DB 오류: 상세 원인은 서버 로그에 기록하고 HTTP 503 응답
- 두 경우 모두 <code>return</code>하여 성공 화면으로 이동하지 않음

### 7. 가입 성공 후 로그인 화면으로 이동

```txt
Web.redirect(req, resp, "/login?registered=1");
```

회원 저장이 성공하면 다음 주소로 이동합니다.

```txt
http://localhost:8080/w10_wb/login?registered=1
```

<code>registered=1</code>은 로그인 JSP가 \*\*“회원가입이 완료되었습니다”\*\*라는 안내를 표시하는 데 사용합니다.

가입 성공 후 redirect하므로, 이동한 로그인 화면에서 새로고침해도 회원가입 POST가 다시 제출되는 것을 줄입니다. <b>가입만으로 로그인 세션을 만들지는 않습니다. 이후 로그인해야 합니다.</b>

### 8. 보조 메서드 <code>trim()</code>과 <code>show()</code>

```txt
private static String trim(String value) {
    return value == null ? "" : value.trim();
}
```

입력값이 없으면 빈 문자열 <code>""</code>을 반환하고, 값이 있으면 앞뒤 공백을 제거합니다. 이후 <code>isBlank()</code> 등을 안전하게 호출할 수 있게 합니다.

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

회원가입 화면을 보여주는 코드를 한곳에 모았습니다. 처음 화면을 열 때와 입력 오류가 발생했을 때 모두 재사용합니다.

<p />

SignupServlet에서

“GET은 가입 양식을 보여주고, POST는 제출된 내용을 검사하여 저장하며, 성공하면 로그인 화면으로 이동한다”
</details>
</details>

<details>
<summary>4-10. src/main/java/edu/week10/[LoginServlet.java](http://LoginServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>LoginServlet</code>은 <b>로그인 화면을 보여주고, 아이디·비밀번호를 확인한 뒤 로그인 상태를 세션에 저장하는 클래스</b>입니다.

| 요청 | 실행 메서드 | 역할 |
| --- | --- | --- |
| <code>GET /login</code> | <code>doGet()</code> | 로그인 화면 표시 |
| <code>POST /login</code> | <code>doPost()</code> | 인증 처리·세션 저장·화면 이동 |

현재 설정에서는 <code>http://localhost:8080/w10_wb/login</code>으로 접속합니다.

### 1. <code>@WebServlet("/login")</code> — 요청 주소 연결

```txt
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
```

Tomcat에 <b><code>/login</code></b><b> 요청을 이 클래스가 처리한다</b>고 알려줍니다.

주소에 직접 접속하면 GET 요청, 로그인 폼의 버튼을 누르면 POST 요청으로 처리합니다.

### 2. <code>doGet()</code> — 로그인 화면 표시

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

두 작업을 수행합니다.

1. <code>Web.csrf()</code>로 폼 제출 확인용 토큰을 준비합니다.
2. <code>login.jsp</code>로 <b>forward</b>하여 로그인 화면을 출력합니다.

브라우저 주소는 <code>/w10_wb/login</code>으로 유지됩니다. 이때 세션이 생성될 수 있지만, <b>아직 인증된 로그인 상태는 아닙니다.</b>

### 3. <code>doPost()</code> — 제출된 로그인 정보 처리

전체 처리 순서는 다음과 같습니다.

<b>토큰 검사 → 입력값 읽기 → DB 인증 → 실패 처리 또는 세션 저장 → 대시보드 이동</b>

먼저 폼의 토큰을 확인합니다.

```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403, "폼을 새로 열고 다시 시도하세요.");
    return;
}
```

토큰이 올바르지 않으면 HTTP 403으로 종료합니다. 이 검사는 폼 제출을 확인하는 것이며, 비밀번호 인증과는 별개입니다.

다음으로 입력값을 읽습니다.

```txt
String userId = req.getParameter("userId");
String password = req.getParameter("password");
```

문자열 <code>"userId"</code>, <code>"password"</code>는 로그인 JSP의 입력 태그에 지정한 <b><code>name</code></b><b>과 같아야 합니다.</b>

```txt
<input name="userId">
<input type="password" name="password">
```

### 4. <code>PortalDao.authenticate()</code> — DB 회원 인증

```txt
java.util.Map<String, String> member;

try {
    member = PortalDao.authenticate(userId, password);
}
```

<code>PortalDao</code>가 DB에서 회원을 조회하고 저장된 비밀번호 해시와 비교합니다.

| 결과 | <code>member</code> 값 |
| --- | --- |
| 인증 성공 | 아이디·이름·반이 담긴 <code>Map</code> |
| 회원이 없거나 비밀번호가 틀림 | <code>null</code> |

성공 결과는 다음 정보를 담습니다.

```txt
userId      → student
displayName → JAVA 학습자
className   → JAVA A반
```

비밀번호는 결과에 포함하지 않습니다.

DB 연결이나 SQL 실행에서 문제가 생기면 다음 코드가 처리합니다.

```txt
catch (SQLException ex) {
    getServletContext().log("Login DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
    return;
}
```

<b>로그인 정보가 틀린 경우와 DB 장애를 구분</b>합니다. DB 장애의 상세 원인은 Tomcat 로그에 기록합니다.

### 5. 인증 실패 — 같은 로그인 화면으로 forward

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

오류 메시지를 <code>request</code>에 담아 JSP로 전달합니다.

로그인 JSP는 다음과 같이 출력할 수 있습니다.

```txt
<c:out value="${requestScope.error}"/>
```

<b>forward는 같은 요청을 전달하므로 요청 속성이 유지됩니다.</b> 마지막 <code>return</code>으로 성공 처리 코드가 실행되지 않게 합니다.

### 6. 인증 성공 — 세션에 회원정보 저장

```txt
HttpSession session = req.getSession();
req.changeSessionId();
```

기존 세션을 가져오고, 로그인 성공 시 <b>세션 ID를 새 값으로 변경</b>합니다. 세션의 속성은 유지하면서 인증 전후에 같은 세션 ID를 계속 사용하는 위험을 줄입니다.

그다음 로그인한 회원정보를 저장합니다.

```txt
session.setAttribute("loginUser", member.get("userId"));
session.setAttribute("displayName", member.get("displayName"));
session.setAttribute("className", member.get("className"));
```

| 세션 속성 | 저장 내용 | 사용하는 곳 |
| --- | --- | --- |
| <code>loginUser</code> | 회원 아이디 | <code>CommonFilter</code>의 로그인 검사·개인 학습 현황 조회 |
| <code>displayName</code> | 회원 이름 | 대시보드 환영 문구 |
| <code>className</code> | 회원의 반 | 대시보드 표시 |

이제 다른 요청에서도 같은 세션을 통해 로그인 상태를 확인할 수 있습니다. <b>비밀번호는 세션에 저장하지 않습니다.</b>

### 7. 세션 만료 시간과 토큰 갱신

```txt
session.setMaxInactiveInterval(20 * 60);
```

단위는 초이므로 <code>20 * 60</code>은 <b>20분</b>입니다.

로그인 후 무조건 20분 뒤 종료하는 것이 아니라, <b>해당 세션의 요청이 없는 시간이 20분을 넘으면 만료</b>되도록 설정합니다.

```txt
session.removeAttribute("csrf");
Web.csrf(session);
```

로그인 전에 사용하던 토큰을 제거하고 새 토큰을 생성합니다. 로그인 이후의 로그아웃 폼 등은 새 토큰을 사용합니다.

### 8. 대시보드로 redirect

```txt
Web.redirect(req, resp, "/dashboard");
```

브라우저에 새 요청을 보내도록 하여 다음 주소로 이동합니다.

```txt
http://localhost:8080/w10_wb/dashboard
```

새 요청이지만 로그인 정보는 세션에 있으므로 유지됩니다. <code>CommonFilter</code>는 <code>loginUser</code>를 확인하여 대시보드 접근을 허용합니다.

| 로그인 결과 | 이동 방법 | 이유 |
| --- | --- | --- |
| 실패 | <code>forward</code> | 같은 요청의 오류 메시지를 로그인 JSP에 전달 |
| 성공 | <code>redirect</code> | 새 요청으로 대시보드를 열고 로그인 POST 재제출을 줄임 |

“LoginServlet은 DB로 본인을 확인하고, 성공하면 세션에 로그인 표시를 남긴 뒤 대시보드로 보내는 담당자”
</details>
</details>

<details>
<summary>4-11. src/main/java/edu/week10/[ItemsServlet.java](http://ItemsServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>ItemsServlet</code>은 <b>MySQL에서 공통 학습 목록을 조회하고, 그 결과를 JSP에 전달하는 클래스</b>입니다.

현재 프로젝트에서는 다음 주소로 접속합니다.

```txt
http://localhost:8080/w10_wb/items
```

### 1. <code>@WebServlet("/items")</code> — 주소 연결

```txt
@WebServlet("/items")
```

<code>/items</code>로 들어오는 요청을 이 Servlet이 처리하도록 등록합니다.

브라우저에서 학습 목록 링크를 클릭하면 GET 요청이 발생하므로 <code>doGet()</code>이 실행됩니다.

### 2. <code>PortalDao.items()</code> — DB에서 목록 조회

```txt
PortalDao.items()
```

앞서 작성한 DAO 메서드를 호출합니다. DAO 내부에서는 다음 SQL을 실행합니다.

```txt
SELECT item_id, title, description
FROM learning_items
ORDER BY sort_order, item_id
```

조회 결과는 <b>여러 학습 항목을 담은 목록</b>입니다.

```txt
List<Map<String, Object>>
```

| 자료 구조 | 의미 |
| --- | --- |
| <code>Map</code> 하나 | 학습 항목 한 개: 번호·제목·설명 |
| <code>List</code> | 학습 항목 여러 개를 순서대로 담은 목록 |

회원별 완료 상태가 아니라, <b>모든 학생에게 공통으로 보여줄 학습 항목</b>을 조회합니다.

### 3. <code>setAttribute()</code> — 결과를 요청에 담기

```txt
req.setAttribute("items", PortalDao.items());
```

이 한 줄은 다음 두 작업을 합친 것입니다.

```txt
List<Map<String, Object>> itemList = PortalDao.items();
req.setAttribute("items", itemList);
```

DB에서 받은 목록을 현재 요청에 <b><code>"items"</code></b><b>라는 이름으로 저장</b>합니다. JSP가 이 이름으로 목록을 꺼내 사용합니다.

여기서 <code>setAttribute()</code>는 <b>서버가 조회한 결과를 담는 것</b>입니다. 사용자가 입력한 값을 읽는 <code>getParameter()</code>와 역할이 다릅니다.

### 4. <code>forward()</code> — JSP에 화면 출력 맡기기

```txt
req.getRequestDispatcher(
        "/WEB-INF/views/items.jsp")
        .forward(req, resp);
```

목록을 담은 <b>같은 요청을 </b><b><code>items.jsp</code></b><b>로 전달</b>합니다.

JSP에서는 다음처럼 반복해서 표의 행을 출력할 수 있습니다.

```txt
<c:forEach var="item" items="${requestScope.items}">
    <tr>
        <td><c:out value="${item.itemId}"/></td>
        <td><c:out value="${item.title}"/></td>
        <td><c:out value="${item.description}"/></td>
    </tr>
</c:forEach>
```

- <code>${requestScope.items}</code>: Servlet이 요청에 담은 전체 목록
- <code>item</code>: 반복할 때마다 꺼내는 학습 항목 한 개
- <code>${item.title}</code>: 해당 항목의 제목

<b>forward이므로 브라우저 주소는 </b><b><code>/w10_wb/items</code></b><b>로 유지됩니다.</b> <code>WEB-INF</code> 안의 JSP를 브라우저에서 직접 여는 방식이 아닙니다.

### 5. <code>catch</code> — DB 오류 처리

```txt
catch (SQLException ex) {
    getServletContext().log("Learning items DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
}
```

DB 연결이나 SQL 실행에 실패하면 다음처럼 처리합니다.

| 코드 | 역할 |
| --- | --- |
| <code>log(...)</code> | 상세 원인을 Tomcat 로그에 기록 |
| <code>sendError(503, ...)</code> | 브라우저에 오류 응답 전송 |

<b>조회 결과가 0행인 것은 DB 오류가 아닙니다.</b> 정상적으로 빈 목록을 전달하며, JSP가 “등록된 학습 항목이 없습니다.”를 표시합니다.

이번 예제에서 역할을 나누면 다음과 같습니다.

| 클래스·파일 | 담당 |
| --- | --- |
| <code>ItemsServlet</code> | 목록 조회 요청·결과 전달 |
| <code>PortalDao.items()</code> | SQL 실행 |
| <code>items.jsp</code> | 목록을 화면에 출력 |

“ItemsServlet은 DAO에서 학습 목록을 받아 JSP에 전달하는 연결 담당자”
</details>
</details>

<details>
<summary>4-12. src/main/java/edu/week10/[HomeServlet.java](http://HomeServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>HomeServlet</code>은 <b>대시보드에 필요한 데이터를 모아 JSP에 전달하는 클래스</b>입니다.

두 가지 정보를 함께 준비합니다.

- <b>회원 목록:</b> 검색어가 없으면 전체 회원, 있으면 검색 결과
- <b>개인 학습 현황:</b> 현재 로그인한 회원의 학습 기록과 완료 건수

### 1. 두 주소를 같은 Servlet에 연결

```txt
@WebServlet({"/dashboard", "/home"})
public class HomeServlet extends HttpServlet {
```

다음 두 주소가 모두 <code>HomeServlet</code>의 <code>doGet()</code>을 실행합니다.

```txt
http://localhost:8080/w10_wb/dashboard
http://localhost:8080/w10_wb/home
```

현재 코드에서는 두 주소가 같은 화면을 보여줍니다.

### 2. 세션에서 로그인 회원 아이디 읽기

```txt
String userId = (String) req.getSession(false)
        .getAttribute("loginUser");
```

<code>LoginServlet</code>이 로그인 성공 시 저장한 회원 아이디를 가져옵니다.

예를 들어 student로 로그인했다면:

```txt
userId = "student"
```

이 값은 <b>개인 학습 현황을 조회할 때 사용</b>합니다.

이 코드가 세션의 존재를 다시 검사하지 않는 이유는, 앞에서 <code>CommonFilter</code>가 <code>/dashboard</code>와 <code>/home</code>의 로그인 여부를 검사하기 때문입니다. <b>현재 구성은 그 필터가 먼저 접근을 차단한다는 전제</b>로 작성되어 있습니다.

### 3. 검색어 읽기와 정리

```txt
String keyword = req.getParameter("keyword");
keyword = keyword == null ? "" : keyword.trim();
```

회원 검색 폼에서 전달한 <code>keyword</code>를 읽습니다.

| 요청 예시 | 정리된 <code>keyword</code> |
| --- | --- |
| <code>/dashboard</code> | <code>""</code> |
| <code>/dashboard?keyword=student</code> | <code>"student"</code> |
| 검색창에 앞뒤 공백과 함께 입력 | 앞뒤 공백 제거 |

다음 코드는 검색어 길이를 제한합니다.

```txt
if (keyword.length() > 80) {
    resp.sendError(400, "검색어는 80자 이내로 입력하세요.");
    return;
}
```

80자를 넘으면 HTTP 400 응답을 보내고 처리를 끝냅니다.

### 4. 회원 전체 목록 또는 검색 결과 조회

```txt
List<Map<String, String>> members =
        PortalDao.members(keyword);
```

실제 SQL 실행은 <code>PortalDao.members()</code>가 담당합니다.

| 검색어 | DAO의 처리 |
| --- | --- |
| 빈 문자열 | 전체 회원 조회 |
| <code>student</code> | 아이디·이름·반에 student가 포함된 회원 조회 |
| 일치하는 값 없음 | 빈 목록 반환 |

결과와 검색어, 조회된 회원 수를 요청에 담습니다.

```txt
req.setAttribute("members", members);
req.setAttribute("keyword", keyword);
req.setAttribute("memberCount", members.size());
```

- <code>members</code>: 화면에 출력할 회원 목록
- <code>keyword</code>: 검색창에 다시 표시할 검색어
- <code>memberCount</code>: 검색 결과의 회원 수

<code>members.size()</code>는 목록에 담긴 회원 수입니다.

### 5. 로그인 회원의 개인 학습 현황 조회

```txt
List<Map<String, Object>> rows =
        PortalDao.progress(userId);
```

여기에는 \*\*검색어가 아니라 세션에서 가져온 <code>userId</code>\*\*를 전달합니다.

예를 들어 student가 로그인한 상태에서 learner2를 검색하면:

| 화면 영역 | 표시 대상 |
| --- | --- |
| 회원 검색 결과 | learner2 |
| 나의 학습 현황 | student |

<b>회원을 검색하는 것과 로그인한 사용자를 바꾸는 것은 별개의 동작</b>입니다.

### 6. 완료·학습 중 건수 계산

```txt
long completed = rows.stream()
        .filter(row -> "COMPLETED".equals(row.get("status")))
        .count();
```

이 코드는 다음 순서로 동작합니다.

| 코드 | 의미 |
| --- | --- |
| <code>rows.stream()</code> | 학습 기록 목록을 처리할 준비 |
| <code>filter(...)</code> | 상태가 <code>COMPLETED</code>인 기록만 선택 |
| <code>count()</code> | 선택된 기록 수 계산 |

일반적인 반복문으로 표현하면 다음과 같습니다.

```txt
long completed = 0;

for (Map<String, Object> row : rows) {
    if ("COMPLETED".equals(row.get("status"))) {
        completed++;
    }
}
```

학습 중 건수도 같은 방식입니다.

```txt
long inProgress = rows.stream()
        .filter(row -> "IN_PROGRESS".equals(row.get("status")))
        .count();
```

<code>count()</code>의 반환형이 <code>long</code>이므로 변수도 <code>long</code>으로 선언했습니다.

### 7. 대시보드 출력용 데이터를 요청에 담기

```txt
req.setAttribute("rows", rows);
req.setAttribute("total", rows.size());
req.setAttribute("completed", completed);
req.setAttribute("inProgress", inProgress);
```

이제 JSP가 사용할 데이터가 준비되었습니다.

| 요청 속성 | 화면에서 사용하는 값 |
| --- | --- |
| <code>members</code> | 회원 목록 |
| <code>keyword</code> | 검색창의 검색어 |
| <code>memberCount</code> | 조회된 회원 수 |
| <code>rows</code> | 로그인 회원의 학습 현황 목록 |
| <code>total</code> | 전체 학습 항목 수 |
| <code>completed</code> | 완료 건수 |
| <code>inProgress</code> | 학습 중 건수 |

예를 들어 JSP는 완료 건수를 다음처럼 출력합니다.

```txt
<c:out value="${requestScope.completed}"/>
```

### 8. JSP로 화면 출력 위임

```txt
req.getRequestDispatcher(
        "/WEB-INF/views/home.jsp")
        .forward(req, resp);
```

같은 요청을 <code>home.jsp</code>에 전달하므로 앞에서 저장한 요청 속성을 JSP가 사용할 수 있습니다.

<b>HomeServlet은 데이터를 준비하고, home.jsp는 화면을 그립니다.</b> 브라우저 주소는 <code>/dashboard</code> 또는 <code>/home</code>으로 유지됩니다.

DB 연결이나 조회에 실패하면 다음 코드가 실행됩니다.

```txt
catch (SQLException ex) {
    getServletContext().log("Dashboard DB error", ex);
    resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
}
```

상세 오류는 Tomcat 로그에 기록하고, 브라우저에는 HTTP 503을 보냅니다.

<p />

“HomeServlet은 회원 목록과 나의 학습 기록을 각각 조회하고, 건수를 계산해서 대시보드 JSP에 전달하는 담당자”
</details>
</details>

<details>
<summary>4-13. src/main/java/edu/week10/[LogoutServlet.java](http://LogoutServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>LogoutServlet</code>은 <b>로그인 세션을 종료하고 로그인 화면으로 이동시키는 클래스</b>입니다.

### 1. <code>@WebServlet("/logout")</code> — 로그아웃 주소 연결

```txt
@WebServlet("/logout")
```

현재 프로젝트의 로그아웃 주소는 다음과 같습니다.

```txt
http://localhost:8080/w10_wb/logout
```

이 주소로 <b>POST 요청</b>이 들어오면 <code>doPost()</code>가 실행됩니다.

### 2. <code>doPost()</code> — 로그아웃 버튼 처리

로그아웃은 로그인 상태를 변경하는 동작이므로, 이번 예제에서는 POST로 처리합니다.

대시보드 JSP의 버튼은 다음과 연결됩니다.

```txt
<form method="post"
      action="${pageContext.request.contextPath}/logout">

    <input type="hidden"
           name="csrf"
           value="${sessionScope.csrf}">

    <button type="submit">로그아웃</button>
</form>
```

버튼을 누르면 숨겨진 <code>csrf</code> 토큰도 함께 전송됩니다. 주소창에서 <code>/logout</code>을 직접 열면 GET 요청이므로, 현재 클래스에서는 로그아웃되지 않고 <b>HTTP 405</b> 응답을 받습니다.

### 3. 토큰 검사

```txt
if (!Web.validCsrf(req)) {
    resp.sendError(403);
    return;
}
```

제출된 토큰과 세션에 저장된 토큰이 같은지 검사합니다.

- 일치하면 로그아웃 처리를 계속합니다.
- 없거나 다르면 HTTP 403으로 종료합니다.

<code>return</code>이 있으므로 검사에 실패한 요청은 세션 종료 코드까지 실행되지 않습니다.

### 4. 기존 세션 가져오기

```txt
HttpSession session = req.getSession(false);
```

<code>false</code>는 <b>기존 세션만 가져오고, 세션이 없으면 새로 만들지 않는다</b>는 뜻입니다.

로그아웃하려는 상황에서 불필요한 새 세션을 만들지 않도록 합니다.

### 5. <code>invalidate()</code> — 세션 전체 무효화

```txt
if (session != null) {
    session.invalidate();
}
```

세션이 있다면 무효화합니다. 세션에 저장한 다음 값들도 모두 사용할 수 없게 됩니다.

| 세션 속성 | 내용 |
| --- | --- |
| <code>loginUser</code> | 로그인 회원 아이디 |
| <code>displayName</code> | 회원 이름 |
| <code>className</code> | 반 |
| <code>csrf</code> | 폼 제출 확인용 토큰 |

여기서 <b>로그아웃은 DB 회원정보를 삭제하는 것이 아닙니다.</b> 현재 브라우저의 로그인 상태를 종료하는 것입니다. 따라서 같은 계정으로 다시 로그인할 수 있습니다.

### 6. 로그인 화면으로 이동

```txt
Web.redirect(req, resp, "/login");
```

다음 주소로 새 요청을 보내도록 브라우저에 지시합니다.

```txt
http://localhost:8080/w10_wb/login
```

이후 <code>LoginServlet.doGet()</code>이 실행되어 로그인 화면을 보여주고 새 폼 토큰을 준비합니다.

로그아웃 후 <code>/dashboard</code>에 다시 접속하면 <b><code>CommonFilter</code></b><b>가 </b><b><code>loginUser</code></b><b>가 없는 것을 확인하여 로그인 화면으로 돌려보냅니다.</b>

| 단계 | 처리 |
| --- | --- |
| 로그아웃 버튼 클릭 | POST <code>/logout</code> |
| <code>LogoutServlet</code> | 토큰 검사 → 세션 무효화 |
| 화면 이동 | <code>/login</code>으로 redirect |
| 대시보드 재접속 | <code>CommonFilter</code>가 접근 차단 |

“LogoutServlet은 회원정보를 지우는 것이 아니라, 현재 로그인 상태가 담긴 세션을 종료하는 담당자”
</details>
</details>

<details>
<summary>4-14. src/main/java/edu/week10/[EchoServlet.java](http://EchoServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>EchoServlet</code>은 <b>브라우저가 보낸 값을 읽어서 다시 화면에 보여주는 실습용 Servlet</b>입니다. GET과 POST 요청, 파라미터, forward의 동작을 확인할 때 사용합니다.

### 1. <code>@WebServlet("/echo")</code> — 요청 주소 연결

```txt
@WebServlet("/echo")
```

현재 프로젝트에서는 다음 주소의 요청을 처리합니다.

```txt
http://localhost:8080/w10_wb/echo
```

주소창에서 직접 접속하면 GET 요청이므로 <code>doGet()</code>이 실행됩니다.

### 2. <code>doGet()</code>과 <code>doPost()</code> — 같은 처리 재사용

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

GET과 POST 모두 <code>show()</code>를 호출합니다. <b>요청 방식은 다르지만, 입력값을 읽고 화면을 보여주는 코드는 같기 때문</b>입니다.

| 요청 | 호출되는 메서드 |
| --- | --- |
| 주소창 접속·GET 폼 제출 | <code>doGet()</code> → <code>show()</code> |
| POST 폼 제출 | <code>doPost()</code> → <code>show()</code> |

<code>show()</code>는 Servlet이 직접 호출하는 보조 메서드이며, 별도의 접속 주소는 없습니다.

### 3. <code>getParameter()</code> — 브라우저가 보낸 값 읽기

```txt
String name = req.getParameter("name");
```

이름이 <b><code>name</code></b><b>인 파라미터</b>를 읽습니다.

예를 들어 다음 주소로 접속하면:

```txt
http://localhost:8080/w10_wb/echo?name=홍길동
```

변수에 다음 값이 들어옵니다.

```txt
name = "홍길동";
```

POST 폼에서도 입력 태그의 이름이 같으면 동일하게 읽습니다.

```txt
<input name="name">
```

GET 폼은 일반적으로 파라미터가 URL에 나타나고, POST 폼은 요청 본문으로 전송됩니다. <b>POST 자체가 데이터를 암호화하는 것은 아닙니다.</b>

### 4. 파라미터가 없으면 기본값 사용

```txt
req.setAttribute(
        "name", name == null ? "방문자" : name);
```

<code>조건 ? 참일 때 값 : 거짓일 때 값</code> 형태의 <b>삼항 연산자</b>입니다.

| 입력 상황 | JSP에 전달할 값 |
| --- | --- |
| <code>name</code> 파라미터 없음 | <code>"방문자"</code> |
| <code>name=홍길동</code> | <code>"홍길동"</code> |
| <code>name=</code>처럼 빈 값 전송 | <code>""</code> |

현재 코드는 <code>null</code>만 검사하므로 <b>빈 문자열까지 “방문자”로 바꾸지는 않습니다.</b>

### 5. 실제 요청 방식 저장

```txt
req.setAttribute("method", req.getMethod());
```

<code>req.getMethod()</code>는 현재 요청 방식을 반환합니다.

```txt
GET
POST
```

이를 <code>"method"</code>라는 요청 속성으로 저장하여 JSP에서 표시하도록 합니다.

여기서 두 메서드를 구분하면 다음과 같습니다.

| 메서드 | 역할 |
| --- | --- |
| <code>getParameter("name")</code> | 브라우저가 보낸 입력값 읽기 |
| <code>setAttribute("name", 값)</code> | 서버에서 JSP에 전달할 값 저장 |

### 6. <code>forward()</code> — JSP에 출력 맡기기

```txt
req.getRequestDispatcher(
        "/WEB-INF/views/echo.jsp")
        .forward(req, resp);
```

같은 요청을 <code>echo.jsp</code>에 전달합니다. JSP는 요청 속성을 다음처럼 출력합니다.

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

예를 들어 GET으로 <code>name=홍길동</code>을 보내면 화면에 다음 내용이 표시됩니다.

```txt
요청 메서드: GET
이름: 홍길동
```

브라우저 주소는 <code>/w10_wb/echo?...</code>로 유지되며, <code>WEB-INF/views/echo.jsp</code>로 바뀌지 않습니다.

\*“EchoServlet은 GET이나 POST로 받은 값을 읽어 요청 속성에 담고, JSP에서 다시 보여주는 요청·응답 관찰용 예제”
</details>
</details>

<details>
<summary>4-15. src/main/java/edu/week10/[FlowServlet.java](http://FlowServlet.java)</summary>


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

<details>
<summary>해설</summary>


<code>FlowServlet</code>은 <b>같은 값을 준비한 뒤 forward와 redirect로 이동했을 때 어떤 차이가 생기는지 확인하는 실습용 Servlet</b>입니다.

<b>1. 요청 속성 준비</b>

```txt
req.setAttribute("name", "요청에 저장한 값");
req.setAttribute("method", "FORWARD 실험");
```

현재 요청에 JSP로 전달할 값을 저장합니다. 이 값은 <b>현재 요청에 속한 데이터</b>이며, 세션이나 DB에 저장한 것이 아닙니다.

<b>2. </b><b><code>mode</code></b><b> 파라미터 확인</b>

```txt
if ("redirect".equals(req.getParameter("mode"))) {
```

주소의 <code>mode</code> 값이 <code>"redirect"</code>인지 확인합니다.

| 접속 주소 | 선택되는 처리 |
| --- | --- |
| <code>/w10_wb/flow</code> | forward |
| <code>/w10_wb/flow?mode=redirect</code> | redirect |

<code>"redirect".equals(...)</code> 형태는 <code>mode</code>가 없어 <code>null</code>이어도 안전하게 비교할 수 있습니다.

<b>3. redirect — 브라우저가 새 요청을 보냄</b>

```txt
Web.redirect(req, resp, "/echo");
return;
```

브라우저에 <code>/w10_wb/echo</code>로 다시 접속하라고 응답합니다. 브라우저가 새 GET 요청을 보내면 <code>EchoServlet</code>이 실행됩니다.

<b>새 요청이므로 앞서 저장한 </b><b><code>name</code></b><b>, </b><b><code>method</code></b><b> 요청 속성은 전달되지 않습니다.</b>

<code>EchoServlet</code>은 새 요청에서 <code>name</code> 파라미터를 찾지만 없으므로 다음 값을 JSP에 전달합니다.

```txt
이름: 방문자
요청 메서드: GET
```

<code>return</code>은 redirect 응답 후 아래의 forward 코드까지 실행되지 않도록 처리를 끝냅니다.

<b>4. forward — 같은 요청을 JSP에 전달</b>

```txt
req.getRequestDispatcher(
        "/WEB-INF/views/echo.jsp")
        .forward(req, resp);
```

<code>mode=redirect</code>가 아니면 이 코드가 실행됩니다.

브라우저에 새 요청을 시키지 않고, 서버 내부에서 <b>현재 요청을 그대로 </b><b><code>echo.jsp</code></b><b>로 전달</b>합니다. 따라서 요청 속성이 유지됩니다.

```txt
이름: 요청에 저장한 값
요청 메서드: FORWARD 실험
```

여기서 <b><code>FORWARD 실험</code></b><b>은 코드에서 넣은 표시 문자열</b>입니다. 실제 HTTP 요청 방식은 여전히 GET입니다.

또한 이 경로는 <b><code>EchoServlet</code></b><b>을 거치지 않고 JSP로 바로 전달</b>합니다.

| 비교 | forward | redirect |
| --- | --- | --- |
| 실행 주소 | <code>/w10_wb/flow</code> | <code>/w10_wb/flow?mode=redirect</code> |
| 이동 대상 | <code>echo.jsp</code> | <code>/echo</code>의 <code>EchoServlet</code> |
| 브라우저 주소 | <code>/w10_wb/flow</code> 유지 | <code>/w10_wb/echo</code>로 변경 |
| 요청 | 같은 요청 유지 | 새로운 요청 생성 |
| 기존 요청 속성 | 유지 | 전달되지 않음 |
| 표시 이름 | 요청에 저장한 값 | 방문자 |

“forward는 같은 요청을 서버 내부에서 넘기고, redirect는 브라우저가 새 요청을 보내게 한다”
</details>
</details>

<details>
<summary>4-16. src/main/webapp/WEB-INF/web.xml</summary>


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

<details>
<summary>해설</summary>


<code>web.xml</code>은 <b>웹 애플리케이션의 공통 동작을 Tomcat에 알려주는 설정 파일</b>입니다. Java 코드처럼 메서드를 실행하는 파일이 아니라, Tomcat이 애플리케이션을 시작할 때 읽는 설정입니다.

파일 위치는 다음과 같습니다.

```txt
w10_wb/src/main/webapp/WEB-INF/web.xml
```

### 1. XML 문서 선언

```txt
<?xml version="1.0" encoding="UTF-8"?>
```

이 파일이 XML 문법으로 작성되었으며, 문자 인코딩이 UTF-8임을 뜻합니다.

<b>이 설정은 </b><b><code>web.xml</code></b><b> 파일 자체의 인코딩</b>입니다. 폼 입력과 JSP 출력의 UTF-8 설정은 <code>CommonFilter</code>와 JSP에서 별도로 처리합니다.

### 2. <code><web-app></code> — 웹 애플리케이션 설정의 시작

```txt
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
         version="6.0">
```

| 속성 | 의미 |
| --- | --- |
| <code>xmlns</code> | Jakarta EE 웹 설정 문법을 사용한다는 표시 |
| <code>version="6.0"</code> | Servlet 6.0 기준의 배포 설정 |

<code>6.0</code>은 Java 버전이나 프로젝트 버전이 아닙니다. 이번 실습의 Tomcat 10.1·Jakarta Servlet 구성에 맞춘 값입니다.

### 3. <code><display-name></code> — 애플리케이션 표시 이름

```txt
<display-name>w10_wb MySQL Learning Portal</display-name>
```

애플리케이션을 식별하기 위한 표시 이름입니다.

<b>접속 주소를 결정하지는 않습니다.</b> Eclipse에서 사용하는 <code>/w10_wb</code> 주소는 <b>Web Project Settings → Context root</b>로 지정합니다.

### 4. <code><session-timeout></code> — 세션 만료 시간

```txt
<session-config>
    <session-timeout>20</session-timeout>
</session-config>
```

세션에 대한 요청이 <b>20분 동안 없으면 만료</b>되도록 설정합니다. 단위는 <b>분</b>입니다.

앞서 <code>LoginServlet</code>에 작성한 코드와 비교하면 다음과 같습니다.

| 설정 | 단위 | 적용 범위 |
| --- | --- | --- |
| <code><session-timeout>20</session-timeout></code> | 분 | 애플리케이션의 세션 기본값 |
| <code>session.setMaxInactiveInterval(20 * 60)</code> | 초 | 해당 세션의 만료 시간 |

현재는 두 설정 모두 20분으로 맞춰져 있습니다.

### 5. <code><http-only></code> — 세션 쿠키의 JavaScript 접근 제한

```txt
<cookie-config>
    <http-only>true</http-only>
</cookie-config>
```

세션 쿠키에 <b>HttpOnly 속성</b>을 적용합니다.

브라우저는 세션 쿠키를 서버에 보내지만, 페이지의 JavaScript가 <code>document.cookie</code>로 해당 쿠키를 읽는 것은 제한됩니다.

세션 쿠키는 보통 <code>JSESSIONID</code>라는 이름을 사용합니다. 비밀번호를 담는 쿠키가 아니라, <b>서버가 브라우저의 세션을 구분하는 식별자</b>입니다.

### 6. <code><tracking-mode>COOKIE</tracking-mode></code> — 쿠키로 세션 식별

```txt
<tracking-mode>COOKIE</tracking-mode>
```

세션을 식별하는 방식으로 <b>쿠키를 사용하도록 지정</b>합니다.

로그인 이후 브라우저가 세션 쿠키를 보내면, Tomcat은 해당 세션에 저장된 <code>loginUser</code> 등을 찾아 사용할 수 있습니다. 이 설정에서는 URL에 세션 ID를 붙이는 방식 대신 쿠키를 사용하므로, 브라우저가 세션 쿠키를 허용해야 로그인 상태를 이어갈 수 있습니다.

### 7. <code><welcome-file></code> — 시작 화면 지정

```txt
<welcome-file-list>
    <welcome-file>index.jsp</welcome-file>
</welcome-file-list>
```

다음처럼 파일명 없이 애플리케이션의 시작 주소에 접속했을 때 <code>index.jsp</code>를 시작 문서로 사용합니다.

```txt
http://localhost:8080/w10_wb/
```

단, <code>/login</code>, <code>/signup</code>, <code>/dashboard</code> 요청은 각각 연결된 Servlet이 처리합니다.

### 8. Servlet 등록 내용이 없는 이유

현재 Servlet과 필터는 Java 코드의 애너테이션으로 등록했습니다.

```txt
@WebServlet("/login")
@WebServlet("/signup")
@WebFilter("/*")
@WebListener
```

따라서 같은 내용을 <code>web.xml</code>에 다시 작성하지 않고, <b>세션과 시작 문서 같은 공통 설정만 모아 둔 것</b>입니다.

<p />

“web.xml은 Tomcat이 우리 웹 프로그램을 어떤 기본 규칙으로 실행할지 알려주는 설정 파일”
</details>
</details>

<details>
<summary>4-17. src/main/webapp/index.jsp</summary>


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

<details>
<summary>해설</summary>


<code>index.jsp</code>는 <b>포털의 시작 화면이자 각 기능으로 이동하는 안내 페이지</b>입니다. 현재 프로젝트에서는 다음 주소로 접속합니다.

```txt
http://localhost:8080/w10_wb/
```

<code>web.xml</code>에 <code>index.jsp</code>를 시작 문서로 지정했기 때문에 파일명을 생략해도 열립니다.

<b>① JSP와 한글 인코딩 설정</b>

```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
```

- <code>contentType</code>: 브라우저에 UTF-8 HTML로 응답합니다.
- <code>pageEncoding</code>: JSP 소스 파일을 UTF-8로 읽습니다.

```txt
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
```

JSTL의 <code>c:</code> 태그를 사용할 수 있게 하는 선언입니다. 현재 <code>index.jsp</code>에서는 실제로 사용하지 않으므로 생략해도 됩니다.

<b>② CSS 파일 연결</b>

```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">
```

<code>${pageContext.request.contextPath}</code>는 현재 애플리케이션의 경로입니다. 지금 설정에서는 <code>/w10_wb</code>가 되어 다음 CSS를 불러옵니다.

```txt
/w10_wb/style.css
```

이렇게 작성하면 프로젝트 경로가 달라져도 JSP 안의 주소를 일일이 수정하지 않아도 됩니다.

<b>③ 상단 제목</b>

```txt
<header>
    <span class="badge">
        JAVA APPLICATION · WEEK 10 · MySQL
    </span>
    <h1>나의 JAVA 학습 포털</h1>
</header>
```

포털 제목과 주차 정보를 표시합니다. <code>badge</code> 등의 <code>class</code> 이름은 <code>style.css</code>에 정의한 디자인을 적용할 때 사용합니다.

<b>④ 기능별 이동 메뉴</b>

```txt
<nav>
    <a href="${pageContext.request.contextPath}/">처음</a>
    <a href="${pageContext.request.contextPath}/signup">회원가입</a>
    <a href="${pageContext.request.context
```
</details>
</details>

<details>
<summary>4-18. src/main/webapp/WEB-INF/views/signup.jsp</summary>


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

<details>
<summary>해설</summary>


<code>signup.jsp</code>는 <b>회원가입 입력 화면을 만드는 JSP 파일</b>입니다. 사용자가 입력한 정보를 <code>SignupServlet</code>으로 전송하며, 이 JSP가 직접 DB에 저장하지는 않습니다.

파일 위치는 다음과 같습니다.

```txt
src/main/webapp/WEB-INF/views/signup.jsp
```

브라우저에서는 JSP 파일을 직접 열지 않고 다음 주소로 접속합니다.

```txt
http://localhost:8080/w10_wb/signup
```

<code>SignupServlet.doGet()</code>이 이 JSP로 forward하여 화면을 보여줍니다.

<b>1. JSP 기본 설정</b>

```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
```

| 설정 | 역할 |
| --- | --- |
| <code>contentType</code> | HTML 응답을 UTF-8로 전송 |
| <code>pageEncoding</code> | JSP 소스를 UTF-8로 읽음 |
| <code>taglib</code> | 오류 메시지를 출력할 <code><c:out></code> 등 JSTL 태그 사용 |

<b>2. CSS와 메뉴 경로</b>

```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">
```

<code>${pageContext.request.contextPath}</code>는 현재 애플리케이션 경로입니다. 지금 설정에서는 <code>/w10_wb</code>가 됩니다.

따라서 CSS 주소는 다음과 같습니다.

```txt
/w10_wb/style.css
```

회원가입·로그인 등의 메뉴도 같은 방법으로 경로를 구성합니다.

<b>3. 입력 오류 메시지 출력</b>

```txt
<p class="error" role="alert">
    <c:out value="${requestScope.error}"/>
</p>
```

<code>SignupServlet</code>에서 다음처럼 저장한 오류를 표시합니다.

```txt
req.setAttribute("error", "이미 사용 중인 아이디입니다.");
```

처음 접속했을 때는 오류 값이 없어 메시지가 표시되지 않습니다. <code><c:out></code>은 출력값의 HTML 특수문자를 이스케이프합니다.

<b>4. 회원가입 폼</b>

```txt
<form method="post"
      action="${pageContext.request.contextPath}/signup">
```

| 속성 | 의미 |
| --- | --- |
| <code>method="post"</code> | 입력값을 POST 요청 본문으로 전송 |
| <code>action="…/signup"</code> | 전송을 처리할 주소 |

‘가입하기’를 누르면 \*\*\`SignupServlet.doPost()\`\*\*가 실행됩니다. POST 자체가 데이터를 암호화하는 것은 아닙니다.

<b>5. 숨겨진 CSRF 토큰</b>

```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope
```

<p />

### 회원가입에서 비밀번호 8자리 이상을 요구하는 설정

<b><code>signup.jsp</code></b><b>와 </b><b><code>SignupServlet.java</code></b><b> 두 곳</b>에서 설정했습니다. 정확히 8자리가 아니라 <b>최소 8자, 최대 128자</b> 조건입니다.

<b>① </b><b><code>signup.jsp</code></b><b> — 브라우저에서 검사</b>

비밀번호와 비밀번호 확인 입력란의 다음 속성입니다.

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

<b>② </b><b><code>SignupServlet.java</code></b><b> — 서버에서 검사</b>

```txt
password == null
        || password.length() < 8
        || password.length() > 128
```

8자 미만이면 입력 오류로 처리합니다. 브라우저 검사를 우회한 요청도 막기 위해 서버에서 다시 확인합니다.

따라서 최소 길이를 바꾸려면 <b>JSP의 </b><b><code>minlength</code></b><b> 두 곳과 Servlet의 </b><b><code>< 8</code></b><b> 조건</b>, 화면의 안내 문구를 함께 수정해야 합니다.

이 조건은 <b>웹 회원의 비밀번호 조건 </b>입니다.
</details>
</details>

<details>
<summary>4-19. src/main/webapp/WEB-INF/views/login.jsp</summary>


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

<details>
<summary>해설</summary>


<code>login.jsp</code>는 <b>아이디와 비밀번호를 입력받고, 로그인 결과 메시지를 보여주는 화면</b>입니다. 실제 인증과 세션 저장은 <code>LoginServlet</code>이 처리합니다.

접속 주소는 다음과 같습니다.

```txt
http://localhost:8080/w10_wb/login
```

<code>LoginServlet.doGet()</code>이 요청을 받아 <code>WEB-INF/views/login.jsp</code>로 forward합니다.

<b>1. JSP와 JSTL 설정</b>

```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
```

UTF-8로 한글을 처리하고, <code><c:if></code>, <code><c:out></code> 같은 JSTL 태그를 사용하도록 선언합니다.

<b>2. 회원가입 완료 메시지</b>

```txt
<c:if test="${param.registered == '1'}">
    <p class="success">
        회원가입이 완료되었습니다. 로그인하세요.
    </p>
</c:if>
```

회원가입 성공 후 이동하는 주소는 다음과 같습니다.

```txt
/w10_wb/login?registered=1
```

<code>${param.registered}</code>는 요청 파라미터 <code>registered</code>를 읽습니다. 값이 <code>'1'</code>이면 안내 문구를 표시합니다.

이 값은 <b>완료 안내를 표시하기 위한 것이며, 로그인 성공을 의미하지 않습니다.</b>

<b>3. 로그인 실패 메시지</b>

```txt
<p class="error" role="alert">
    <c:out value="${requestScope.error}"/>
</p>
```

아이디나 비밀번호가 틀리면 <code>LoginServlet</code>이 다음 값을 저장합니다.

```txt
req.setAttribute(
        "error", "아이디 또는 비밀번호를 확인하세요.");
```

이후 같은 요청을 JSP로 forward하므로 <code>${requestScope.error}</code>로 메시지를 읽을 수 있습니다.

<code><c:out></code>은 값을 HTML 특수문자를 이스케이프하여 출력합니다. 오류 속성이 없으면 문구도 출력되지 않습니다.

<b>4. 로그인 폼</b>

```txt
<form method="post"
      action="${pageContext.request.contextPath}/login">
```

| 설정 | 의미 |
| --- | --- |
| <code>method="post"</code> | 입력값을 POST 요청 본문으로 전송 |
| <code>action="…/login"</code> | <code>LoginServlet</code>으로 제출 |
| <code>${pageContext.request.contextPath}</code> | 현재 프로젝트 경로 <code>/w10_wb</code> |

로그인 버튼을 누르면 <code>LoginServlet.doPost()</code>가 실행됩니다. <b>POST 자체가 비밀번호를 암호화하는 것은 아닙니다.</b>

<b>5. 숨겨진 CSRF 토큰</b>

```txt
<input type="hidden"
       name="csrf"
       value="${sessionScope.csrf}">
```

화면에는 보이지 않지만 폼 제출 시 토큰도 함께 전송됩니다.

- <code>${sessionScope.csrf}</code>: 서버 세션에 준비한 토큰
- <code>name="csrf"</code>: 서버가 제출값을 읽을 때 사용하는 이름

<code>LoginServlet</code>은 <code>Web.validCsrf(req)</code>로 토큰을 검사합니다. 이 검사는 비밀번호 인증과는 별개입니다.

<b>6. 아이디 입력란</b>

```txt
<input name="userId"
       maxlength="40"
       required
       autocomplete="username">
```

| 속성 | 의미 |
| --- | --- |
| <code>name="userId"</code> | Servlet에서 읽는 파라미터 이름 |
| <code>maxlength="40"</code> | 입력 길이 최대 40자 |
| <code>required</code> | 빈 값 제출 제한 |
| <code>autocomplete="username"</code> | 브라우저에 사용자 이름 입력란임을 알림 |

Servlet에서는 다음 코드로 읽습니다.

```txt
String userId = req.getParameter("userId");
```

<code>type</code>을 생략했으므로 기본 텍스트 입력란으로 표시됩니다.

<b>7. 비밀번호 입력란</b>

```txt
<input type="password"
       name="password"
       maxlength="128"
       required
       autocomplete="current-password">
```

<code>type="password"</code>는 입력한 문자를 화면에서 가려줍니다. <b>입력값을 해시로 바꾸는 기능은 아닙니다.</b>

<code>autocomplete="current-password"</code>는 기존 계정의 비밀번호를 입력하는 곳임을 브라우저에 알려줍니다.

서버에서는 입력한 비밀번호를 읽어 DAO에 전달합니다.

```txt
String password = req.getParameter("password");

member = PortalDao.authenticate(userId, password);
```

DAO가 DB에 저장된 해시와 검증합니다.

<b>8. 제출 버튼과 회원가입 링크</b>

```txt
<button type="submit">로그인</button>
```

버튼을 누르면 <code>userId</code>, <code>password</code>, <code>csrf</code>가 함께 전송됩니다.

```txt
<a href="${pageContext.request.contextPath}/signup">
    새 계정으로 회원가입
</a>
```

계정이 없는 학생은 이 링크로 이동하여 먼저 가입합니다.

| 결과 | 처리 |
| --- | --- |
| 로그인 실패 | 같은 로그인 JSP로 forward하여 오류 표시 |
| 로그인 성공 | Servlet이 세션에 회원정보 저장 후 <code>/dashboard</code>로 redirect |

“login.jsp는 입력과 안내를 담당하고, LoginServlet과 DAO가 본인 확인을 담당한다”
</details>
</details>

<details>
<summary>4-20. src/main/webapp/WEB-INF/views/items.jsp</summary>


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

<details>
<summary>해설</summary>


<code>items.jsp</code>는 <b>DB에서 조회한 공통 학습 항목을 표로 보여주는 화면</b>입니다.

역할은 다음처럼 나뉩니다.

| 구성 | 담당 |
| --- | --- |
| <code>PortalDao.items()</code> | MySQL에서 학습 항목 조회 |
| <code>ItemsServlet</code> | 조회 결과를 요청에 저장하고 JSP로 전달 |
| <code>items.jsp</code> | 전달받은 목록을 표로 출력 |

접속 주소는 다음과 같습니다.

```txt
http://localhost:8080/w10_wb/items
```

<b>1. JSP와 JSTL 설정</b>

```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
```

첫 번째 줄은 한글 처리를 위한 UTF-8 설정입니다.

두 번째 줄은 다음 JSTL 태그를 사용하기 위한 선언입니다.

| 태그 | 역할 |
| --- | --- |
| <code><c:forEach></code> | 목록을 반복 처리 |
| <code><c:out></code> | 값을 HTML 특수문자를 이스케이프하여 출력 |
| <code><c:if></code> | 조건에 따라 내용 표시 |

<b>2. 공통 디자인과 메뉴</b>

```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">
```

현재 Context root가 <code>w10_wb</code>이므로 CSS 경로는 <code>/w10_wb/style.css</code>가 됩니다.

상단 메뉴도 같은 방식으로 회원가입·로그인·대시보드 등의 Servlet 주소에 연결됩니다.

<b>3. 표의 제목 행</b>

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

| 태그 | 의미 |
| --- | --- |
| <code><table></code> | 표 전체 |
| <code><thead></code> | 제목 영역 |
| <code><tbody></code> | 데이터 영역 |
| <code><tr></code> | 한 행 |
| <code><th></code> | 제목 셀 |
| <code><td></code> | 데이터 셀 |

<b>4. 학습 목록을 한 행씩 반복 출력</b>

```txt
<c:forEach var="item" items="${requestScope.items}">
    <tr>
        <td><c:out value="${item.itemId}"/></td>
        <td><c:out value="${item.title}"/></td>
        <td><c:out value="${item.description}"/></td>
    </tr>
</c:forEach>
```

핵심은 다음 부분입니다.

```txt
items="${requestScope.items}"
```

<code>ItemsServlet</code>에서 저장한 목록을 가져옵니다.

```txt
req.setAttribute("items", PortalDao.items());
```

<code>var="item"</code>은 <b>목록에서 하나씩 꺼낸 학습 항목을 </b><b><code>item</code></b><b>이라는 이름으로 사용한다</b>는 뜻입니다.

학습 항목이 3개라면 <code><tr>...</tr></code>을 세 번 출력하여 표에 데이터 3행을 만듭니다.

| 표현식 | 출력값 예시 |
| --- | --- |
| <code>${item.itemId}</code> | <code>1</code> |
| <code>${item.title}</code> | <code>JSP 기본 구조</code> |
| <code>${item.description}</code> | <code>JSP 지시어와 화면 구성</code> |

여기서 <code>item</code>은 DAO가 만든 <code>Map</code>입니다. <code>${item.title}</code>은 그 Map에서 <b><code>"title"</code></b><b>이라는 키의 값</b>을 읽습니다.

<b>5. </b><b><code><c:out></code></b><b>을 사용하는 이유</b>

```txt
<c:out value="${item.title}"/>
```

조회된 값을 화면에 출력하면서 <code><</code>, <code>></code> 같은 문자를 이스케이프합니다.

예를 들어 제목에 <code><b>JSP</b></code>라는 문자열이 저장되어 있으면, HTML 태그로 적용하지 않고 <b>문자 그대로 표시</b>합니다.

<b>6. 목록이 비어 있을 때 안내</b>

```txt
<c:if test="${empty requestScope.items}">
    <p>등록된 학습 항목이 없습니다.</p>
</c:if>
```

<code>empty</code>는 전달된 값이 없거나 목록이 비어 있는지 검사합니다.

학습 항목이 0개이면 빈 표 아래에 안내 문구가 나옵니다. <b>데이터가 0행인 것과 DB 조회 오류는 다릅니다.</b> DB 오류는 <code>ItemsServlet</code>에서 별도로 처리합니다.

<b>7. 개인 학습 현황과의 차이</b>

| 화면 | 보여주는 내용 |
| --- | --- |
| <code>items.jsp</code> | 모든 학생에게 공통인 학습 항목·설명 |
| <code>home.jsp</code> | 로그인한 학생의 학습 상태·완료 건수 |

따라서 <code>items.jsp</code>에는 회원별 <b>완료·학습 중·미시작 상태가 표시되지 않습니다.</b>

<p />

“items.jsp는 Servlet이 전달한 학습 목록을 반복문으로 꺼내 표의 행으로 보여주는 화면”
</details>
</details>

<details>
<summary>4-21. src/main/webapp/WEB-INF/views/home.jsp</summary>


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

<details>
<summary>해설</summary>


<code>home.jsp</code>는 <b>로그인한 사용자의 대시보드를 출력하는 화면</b>입니다. 회원 검색·목록, 로그인 정보, 개인 학습 현황을 보여줍니다.

<b>DB 조회와 건수 계산은 </b><b><code>HomeServlet</code></b><b>이 수행하고, </b><b><code>home.jsp</code></b><b>는 전달받은 결과를 화면에 표시합니다.</b>

접속 주소는 다음과 같습니다.

```txt
http://localhost:8080/w10_wb/dashboard
```

<code>WEB-INF/views/home.jsp</code> 파일을 직접 요청하는 것이 아니라, <code>HomeServlet</code>을 통해 표시합니다.

<b>1. 로그인한 회원정보 표시</b>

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

<code>sessionScope</code>는 <b>세션에 저장된 값</b>을 가져옵니다. 로그인 성공 시 <code>LoginServlet</code>이 저장한 정보입니다.

| 세션 속성 | 예시 |
| --- | --- |
| <code>displayName</code> | JAVA 학습자 |
| <code>loginUser</code> | student |
| <code>className</code> | JAVA A반 |

<code><c:out></code>은 값을 출력하면서 HTML 특수문자를 이스케이프합니다.

<b>2. 로그아웃 폼</b>

```txt
<form method="post"
      action="${pageContext.request.contextPath}/logout">

    <input type="hidden"
           name="csrf"
           value="${sessionScope.csrf}">

    <button type="submit">로그아웃</button>
</form>
```

버튼을 누르면 <code>/w10_wb/logout</code>으로 POST 요청을 보냅니다.

숨겨진 <code>csrf</code> 값도 함께 보내며, <code>LogoutServlet</code>이 이를 확인한 뒤 세션을 종료합니다. <b>JSP 자체가 로그아웃을 처리하는 것은 아닙니다.</b>

<b>3. 회원 검색 폼</b>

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

검색은 데이터를 조회하는 기능이므로 GET 방식을 사용합니다.

예를 들어 <code>learner2</code>를 입력하면 다음 주소로 요청합니다.

```txt
/w10_wb/dashboard?keyword=learner2
```

<code>HomeServlet</code>이 검색어를 읽고 DAO에 조회를 요청합니다.

```txt
String keyword = req.getParameter("keyword");
```

입력창의 다음 코드는 <b>검색 후에도 검색어를 유지</b>하기 위한 것입니다.

```txt
value="<c:out value='${requestScope.keyword}'/>"
```

‘전체 목록’ 링크에는 검색어가 없으므로 모든 회원을 다시 조회합니다.

<b>4. 조회된 회원 수와 목록 출력</b>

```txt
<p>
    조회 결과:
    <c:out value="${requestScope.memberCount}"/>명
</p>
```

<code>requestScope</code>는 <b>이번 요청에서 Servlet이 저장한 값</b>을 가져옵니다.

회원 목록은 <code><c:forEach></code>로 반복 출력합니다.

```txt
<c:forEach var="member" items="${requestScope.members}">
    <tr>
        <td><c:out value="${member.userId}"/></td>
        <td><c:out value="${member.displayName}"/></td>
        <td><c:out value="${member.className}"/></td>
    </tr>
</c:forEach>
```

| 코드 | 의미 |
| --- | --- |
| <code>${requestScope.members}</code> | 조회된 전체 회원 목록 |
| <code>var="member"</code> | 반복할 때 꺼내는 회원 한 명의 변수 이름 |
| <code>${member.userId}</code> | 해당 회원의 아이디 |
| <code><tr></code> | 표의 한 행 |
| <code><td></code> | 행 안의 셀 |

회원이 두 명이면 <code><tr>...</tr></code> 부분을 두 번 출력합니다. 비밀번호와 해시는 표시하지 않습니다.

결과가 없으면 다음 안내를 보여줍니다.

```txt
<c:if test="${empty requestScope.members}">
    <p>검색 결과가 없습니다.</p>
</c:if>
```

<code>empty</code>는 값이 없거나 목록이 비었는지 확인합니다.

<b>5. 학습 현황 요약 카드</b>

```txt
<c:out value="${requestScope.total}"/>
<c:out value="${requestScope.completed}"/>
<c:out value="${requestScope.inProgress}"/>
```

<code>HomeServlet</code>이 준비한 건수를 표시합니다.

| 요청 속성 | 의미 | 신규 회원 예시 |
| --- | --- | --- |
| <code>total</code> | 전체 학습 항목 수 | 3 |
| <code>completed</code> | 완료 항목 수 | 0 |
| <code>inProgress</code> | 학습 중 항목 수 | 0 |

CSS의 <code>.grid</code>, <code>.card</code>, <code>.metric</code>이 카드 배치와 숫자 크기를 지정합니다.

<b>6. 나의 학습 현황 표</b>

```txt
<c:forEach var="row" items="${requestScope.rows}">
    <tr>
        <td><c:out value="${row.itemId}"/></td>
        <td><c:out value="${row.title}"/></td>
        <td><c:out value="${row.statusLabel}"/></td>
    </tr>
</c:forEach>
```

로그인한 회원의 학습 항목을 한 행씩 출력합니다.

- <code>itemId</code>: 학습 항목 번호
- <code>title</code>: 학습 제목
- <code>statusLabel</code>: 완료·학습 중·미시작

<b>회원 검색 결과와 개인 학습 현황은 별개입니다.</b> student로 로그인하여 learner2를 검색해도, 아래 ‘나의 학습 현황’은 계속 student의 기록입니다.

현재 페이지는 조회용이므로 <b>학습 상태를 수정하는 버튼은 없습니다.</b>

<b>7. </b><b><code>sessionScope</code></b><b>와 </b><b><code>requestScope</code></b><b> 구분</b>

| 구분 | 용도 | 이 화면의 예 |
| --- | --- | --- |
| <code>sessionScope</code> | 여러 요청에서 유지할 로그인 정보 | 회원 아이디·이름·반·CSRF 토큰 |
| <code>requestScope</code> | 이번 화면 출력에 필요한 조회 결과 | 검색어·회원 목록·학습 현황·집계 |

“home.jsp는 로그인 정보는 세션에서, 조회 결과는 요청에서 받아 대시보드로 보여주는 화면”
</details>
</details>

<details>
<summary>4-22. src/main/webapp/WEB-INF/views/echo.jsp</summary>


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

<details>
<summary>해설</summary>


<code>echo.jsp</code>는 <b>Servlet이 전달한 이름과 요청 방식을 출력하고, GET·POST·Forward·Redirect를 실험하는 화면</b>입니다.

접속 주소는 다음과 같습니다.

```txt
http://localhost:8080/w10_wb/echo
```

이 주소에서 <code>EchoServlet</code>이 먼저 실행되고, 결과를 <code>echo.jsp</code>에 전달합니다.

<b>1. JSP와 JSTL 설정</b>

```txt
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
```

첫 번째 줄은 한글 처리를 위한 UTF-8 설정입니다. 두 번째 줄은 <code><c:out></code> 같은 JSTL 태그를 사용하기 위한 선언입니다.

<b>2. Servlet이 전달한 값 출력</b>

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

<code>requestScope</code>는 <b>현재 요청에 저장된 속성</b>을 가리킵니다. <code>EchoServlet</code>에서 다음처럼 저장한 값을 출력합니다.

```txt
req.setAttribute("method", req.getMethod());
req.setAttribute("name", name == null ? "방문자" : name);
```

| JSP 표현식 | 출력 내용 |
| --- | --- |
| <code>${requestScope.method}</code> | <code>GET</code> 또는 <code>POST</code> |
| <code>${requestScope.name}</code> | 입력한 이름 또는 기본값 <code>방문자</code> |

<code><c:out></code>은 <code><</code>, <code>></code> 같은 문자를 HTML 태그로 해석하지 않도록 이스케이프하여 출력합니다.

<b>3. GET 전송 폼</b>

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

- <code>method="get"</code>: GET 방식으로 제출
- <code>action</code>: 제출할 주소
- <code>name="name"</code>: 서버가 입력값을 읽을 때 사용하는 파라미터 이름
- <code>value="홍길동"</code>: 입력창에 처음 표시할 값

버튼을 누르면 보통 다음과 같은 주소로 요청합니다.

```txt
/w10_wb/echo?name=홍길동
```

<code>EchoServlet.doGet()</code>이 실행되고 화면에는 다음 값이 표시됩니다.

```txt
요청 메서드: GET
이름: 홍길동
```

실제 주소창에서는 한글이 URL 인코딩된 형태로 표시될 수도 있습니다.

<b>4. POST 전송 폼</b>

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

POST는 입력값을 URL의 쿼리 문자열 대신 <b>요청 본문</b>으로 전송합니다.

<code>EchoServlet.doPost()</code>가 실행되고 다음 결과가 표시됩니다.

```txt
요청 메서드: POST
이름: 김학생
```

두 폼 모두 입력 태그가 <code>name="name"</code>이므로 Servlet에서는 같은 코드로 읽습니다.

```txt
String name = req.getParameter("name");
```

<b>POST 자체가 입력값을 암호화하는 것은 아닙니다.</b>

<b>5. Forward·Redirect 실험 링크</b>

```txt
<a href="${pageContext.request.contextPath}/flow">
    Forward 실험
</a>

<a href="${pageContext.request.contextPath}/flow?mode=redirect">
    Redirect 실험
</a>
```

두 링크는 <code>FlowServlet</code>으로 연결됩니다.

| 선택 | 처리 | 화면 결과 |
| --- | --- | --- |
| Forward 실험 | 요청 속성을 넣고 <code>echo.jsp</code>로 직접 forward | 이름: <code>요청에 저장한 값</code>, 메서드 표시: <code>FORWARD 실험</code> |
| Redirect 실험 | 브라우저가 <code>/echo</code>로 새 GET 요청 | 이름: <code>방문자</code>, 메서드: <code>GET</code> |

Forward에서 표시되는 <b><code>FORWARD 실험</code></b><b>은 코드가 넣은 설명 문자열</b>입니다. 실제 HTTP 요청 방식이 FORWARD라는 뜻은 아닙니다.

<b>6. 화면의 입력창 값과 결과 값은 별개</b>

결과에 다른 이름이 출력되어도 입력창은 다시 다음 기본값으로 표시됩니다.

```txt
value="홍길동"
value="김학생"
```

현재 코드는 입력창의 값을 고정해 두었기 때문입니다. 위쪽의 <b>“이름” 출력 영역</b>에서 서버가 받은 결과를 확인하면 됩니다.

또한 <code>echo.jsp</code>는 <code>WEB-INF/views</code> 아래에 있으므로 파일 주소로 직접 접속하지 않고, <b><code>/echo</code></b><b> 또는 </b><b><code>/flow</code></b><b>를 통해 실행</b>합니다.

<p />

“echo.jsp는 서버가 받은 요청을 눈으로 확인하는 실험 화면이며, DB 저장 없이 GET·POST와 화면 이동의 차이를 관찰하는 페이지”
</details>
</details>

<details>
<summary>4-23. src/main/webapp/style.css</summary>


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

<details>
<summary>해설</summary>


<code>style.css</code>는 <b>JSP 화면의 색상·글꼴·간격·배치 등을 지정하는 공통 디자인 파일</b>입니다.

회원가입이나 DB 조회를 처리하지 않고, <b>화면을 어떻게 보여줄지</b> 담당합니다. 여러 JSP가 같은 CSS를 사용하므로 포털 전체의 디자인을 통일할 수 있습니다.

<b>1. JSP에서 CSS 연결</b>

```txt
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/style.css">
```

현재 프로젝트에서는 <code>/w10_wb/style.css</code>를 읽습니다.

CSS는 보통 다음 구조로 작성합니다.

```txt
선택자 {
    속성: 값;
}
```

예를 들어:

```txt
body {
    background: #f1f5fb;
}
```

<code>body</code> 영역의 배경을 연한 회색빛 파란색으로 지정합니다.

<b>2. 전체 요소의 크기 계산</b>

```txt
* {
    box-sizing: border-box;
}
```

- 는 모든 요소를 선택합니다.

<code>border-box</code>는 지정한 너비 안에 <b>안쪽 여백과 테두리를 포함</b>하도록 합니다. 입력창에 <code>width: 100%</code>와 <code>padding</code>을 함께 적용해도 너비 계산이 쉬워집니다.

<b>3. 기본 배경·글자·글꼴</b>

```txt
body {
    margin: 0;
    background: #f1f5fb;
    color: #18243c;
    font: 17px/1.65 "Malgun Gothic", system-ui, sans-serif;
}
```

| 속성 | 의미 |
| --- | --- |
| <code>margin: 0</code> | 브라우저의 기본 바깥 여백 제거 |
| <code>background</code> | 페이지 배경색 |
| <code>color</code> | 기본 글자색 |
| <code>17px</code> | 글자 크기 |
| <code>1.65</code> | 글자 크기 대비 줄 높이 |
| 글꼴 목록 | 맑은 고딕을 우선 사용하고, 없으면 다음 글꼴 사용 |

<b>4. 상단 헤더와 본문 배치</b>

```txt
header {
    background: #173d8f;
    color: white;
    padding: 24px max(24px, calc((100% - 960px) / 2));
}
```

상단을 짙은 파란색, 글자를 흰색으로 표시합니다.

<code>padding</code>은 <b>안쪽 여백</b>입니다. 위아래는 24px, 좌우는 화면 너비에 따라 계산하되 최소 24px을 확보합니다.

```txt
main {
    max-width: 1008px;
    margin: 32px auto;
    padding: 0 24px;
}
```

본문은 최대 너비를 제한하고 가운데 배치합니다.

- <code>margin: 32px auto</code>: 위아래 바깥 여백 32px, 좌우 자동 정렬
- <code>padding: 0 24px</code>: 본문 안쪽 좌우 여백 24px

<b>5. 카드와 폼 영역</b>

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

<code>.card</code>는 <b><code>class="card"</code></b><b>인 요소</b>에 적용합니다.

```txt
<section class="card">
    ...
</section>
```

흰 배경, 둥근 모서리, 안쪽 여백, 그림자가 있는 카드 모양을 만듭니다.

```txt
.form-card {
    max-width: 600px;
    margin-left: auto;
    margin-right: auto;
}
```

로그인·회원가입 폼은 너무 넓지 않도록 최대 600px로 제한하고 가운데 놓습니다.

```txt
<section class="card form-card">
```

이렇게 클래스 두 개를 쓰면 <b>카드 디자인과 폼 너비 설정을 함께 적용</b>합니다.

<b>6. 입력 항목과 버튼</b>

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

입력 항목을 세로로 배치하고, 입력창이 부모 영역의 너비를 채우도록 합니다.

<code>font: inherit</code>는 부모 요소의 글꼴 설정을 이어받는다는 뜻입니다.

```txt
button, .button {
    background: #245bd6;
    color: white;
    border-radius: 8px;
    padding: 12px 22px;
    cursor: pointer;
}
```

두 종류의 요소에 같은 버튼 디자인을 적용합니다.

```txt
<button type="submit">가입하기</button>

<a class="button" href="...">로그인 시작</a>
```

겉모양은 비슷하지만 <b><code>button</code></b><b>은 폼 제출에 사용하고, 링크 </b><b><code>a</code></b><b>는 주소 이동에 사용</b>합니다.

<b>7. 상단 메뉴</b>

```txt
nav {
    margin-bottom: 24px;
    display: flex;
    gap: 20px;
    flex-wrap: wrap;
}
```

| 속성 | 효과 |
| --- | --- |
| <code>display: flex</code> | 메뉴를 가로 방향으로 배치 |
| <code>gap: 20px</code> | 메뉴 사이 간격 |
| <code>flex-wrap: wrap</code> | 공간이 부족하면 다음 줄로 이동 |

<b>8. 안내 문구 색상</b>

```txt
.error {
    color: #af1834;
}

.success {
    color: #12643b;
}
```

- <code>.error</code>: 로그인 실패 등의 오류를 붉은색으로 표시
- <code>.success</code>: 회원가입 완료 등의 안내를 녹색으로 표시

```txt
footer, .muted {
    color: #576984;
}
```

하단 안내와 보조 설명은 차분한 회색 계열로 표시합니다.

<b>9. 목록 표</b>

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

회원 목록과 학습 목록을 읽기 쉽게 만드는 설정입니다.

- 표 너비를 부모 영역에 맞춤
- 셀 테두리를 합쳐 표시
- 글자를 왼쪽 정렬
- 각 행 아래에 구분선 표시
- 셀 안쪽에 여백 추가

<b>10. 카드 자동 배치와 통계 숫자</b>

```txt
.grid {
    display: grid;
    grid-template-columns:
        repeat(auto-fit, minmax(200px, 1fr));
    gap: 18px;
}
```

화면 너비에 맞춰 카드 열 개수를 자동으로 조절합니다. 각 열은 최소 200px을 기준으로 배치하고, 남는 공간을 나눠 사용합니다. 화면이 좁아지면 카드가 다음 줄로 배치됩니다.

```txt
.metric {
    font-size: 32px;
    font-weight: bold;
    color: #173d8f;
}
```

대시보드의 <b>전체 학습·완료·학습 중 건수</b>를 크고 굵게 표시합니다.

<p />

“JSP가 화면의 내용과 구조를 만들고, style.css가 그 내용을 어떤 색상과 배치로 보여줄지 정한다”
</details>
</details>
</details>

<details>
<summary>단계 5. Eclipse에서 실행 → 웹 회원가입 → 로그인</summary>


서버 아래 모듈, 실제 배포 경로 <code>/w10</code> 를 즉, <b>Modules의 Path를 먼저 확인</b>하세요.

1. 하단 <b><code>Tomcat v10.1 Server at localhost</code></b><b>를 더블클릭</b>
2. 가운데 열리는 설정 화면 아래의 <b>Modules</b> 탭 선택
3. <code>w10_wb</code> 행의 <b>Path</b> 확인

[설정 화면 35 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

1. 모든 파일 저장 → Maven Update → Project Clean을 실행합니다.
2. Servers → Tomcat → Add and Remove에서 w10을 추가합니다. 같은 /w10 모듈을 중복 배포하지 않습니다.
3. 서버를 시작하고 Started·Synchronized와 실행 Java 21을 확인합니다.

<p />

처음 화면입니다

[설정 화면 36 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

4, [http://localhost:8080/w10\_wb/signup을](http://localhost:8080/w10/signup%EC%9D%84) 엽니다. <b>아직 회원이 없으므로 로그인보다 회원가입을 먼저 합니다.</b> 아래 표의 첫 번째 계정을 폼에 입력합니다. 비밀번호 확인에도 같은 값을 넣고 가입하기를 누릅니다.

| 아이디 | 비밀번호·확인 | 이름 | 반 |
| --- | --- | --- | --- |
| student | Java1234! | JAVA 학습자 | JAVA A반 |
| learner2 | Java1234! | 두번째 학습자 | JAVA B반 |

[설정 화면 37 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

<p />

5. 첫 번째 가입 성공 후 로그인 안내로 이동합니다. Workbench에서 <code>SELECT user_id, display_name, class_name FROM members;</code>를 실행하면 회원 1명, <code>SELECT COUNT(*) FROM learning_progress;</code>는 3행입니다. <b>해시를 직접 입력하지 않아도 프로그램이 자동으로 저장합니다.</b>

[설정 화면 38 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

6. 회원가입 화면을 다시 열어 두 번째 계정 learner2도 가입합니다. 새 DB 기준 회원 2명·현황 6행입니다. 기존 회원이 있으면 가입 1회 성공마다 회원 1명·현황 3행이 추가되는지 확인합니다.
7. 같은 아이디 재가입과 비밀번호 확인 불일치를 테스트합니다. 실패할 때는 행 수가 늘지 않아야 합니다. 이전 실습에서 student가 이미 있다면 기존 비밀번호로 로그인하거나 새 아이디로 가입합니다.

[설정 화면 39 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

8. student / wrong-password로 실패 문구를 확인한 뒤, <b>웹에서 가입한</b> student / Java1234!로 로그인합니다.
9. /dashboard에서 전체 회원을 확인합니다. learner2 또는 두번째 학습자 또는 JAVA B반 검색은 해당 회원 한 행, 없는 검색어는 0명 안내, 검색어를 지우거나 전체 목록을 누르면 전체 목록입니다. 로그인 이름·개인 현황은 검색과 무관하게 student의 값입니다.
10. /items에는 학습 항목 3개가 표시됩니다. <b>새로 가입한 회원은 두 계정 모두 완료 0·학습 중 0·미시작 3</b>입니다. 단계 7에서 Workbench로 상태를 바꾸기 전에는 완료 항목이 없습니다.

[설정 화면 40 — Notion](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)

11. 로그아웃 후 /dashboard와 /home 직접 접속이 로그인으로 이동하는지 확인합니다. GET /logout은 405, 토큰 없는 POST는 403입니다.
12. Tomcat Stop/Start 후 직접 가입한 계정으로 다시 로그인하여 DB 영속성을 확인합니다. DB가 회원정보를 보관하므로 SQL로 비밀번호를 다시 넣지 않습니다.
</details>

<details>
<summary>단계 6. Windows에서 WAR를 만들어 외부 Tomcat에 배포</summary>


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
</details>

<details>
<summary>단계 7. DB 변경 관찰 과제</summary>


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
</details>
</details>

<details>
<summary>제출물과 평가 기준</summary>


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
</details>

<details>
<summary>자주 발생하는 오류</summary>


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
</details>

<details>
<summary>5\. 평가문제 — 객관식 10문·단답형 5문</summary>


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

이번 개정 검증: Linux / Java 21 / Tomcat 10.1.62 / MySQL 8.0.46에서 <b>26개 항목 통과</b>. 회원 0명 시작 → 웹 회원가입 → Java 자동 비밀번호 처리 → 로그인·검색 → DB·Tomcat 재시작 후 재로그인을 확인하고 화면 9장을 새로 캡처했습니다. [개정 검증 기록](https://github.com/itlects/2026-2_javaapp/blob/main/Week10/w10-mysql/docs/verification-signup.json). 기존 53개 검증 기록은 이전 구성의 기준선으로 보관합니다. Windows/Eclipse GUI는 직접 실행하지 않았습니다.
</details>
