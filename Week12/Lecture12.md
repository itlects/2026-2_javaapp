## 개발환경 및 실행 기준

|항목|이번 주 기준|
|---|---|
|운영체제|Windows 10, 64비트|
|Java|JDK 21, JAVA_HOME은 JDK 설치 폴더|
|IDE|Eclipse 2025-09, Enterprise Java and Web Developers|
|DB 서버|MySQL Community Server 8.0.46, localhost:3306|
|DB 도구|MySQL Workbench 8|
|웹 서버|Apache Tomcat 10.1.x, JDK 21로 실행, 포트 8080|
|웹 규격|Jakarta Servlet 6.0 / JSP 3.1 / JSTL 3.0|
|빌드|Maven WAR, Java release 21, UTF-8|
|라이브러리|Connector/J 8.0.33, JSTL API 3.0.0 및 구현체 3.0.1|
|프로젝트/접속|mvc-board / http://localhost:8080/mvc-board/board|

Tomcat 10.1의 jakarta.servlet을 사용한다. javax.servlet 예제를 혼합하지 않는다. DB 서버 버전과 JDBC 드라이버 버전은 서로 다른 제품의 버전이다. 라이브러리는 pom.xml로 내려받으며 첫 실행 시 인터넷 연결이 필요하다.

공통 설정: Eclipse → Window → Preferences → General → Workspace → Text file encoding UTF-8. Java → Installed JREs에서 JDK 21 선택. 프로젝트 Properties → Java Compiler 21. MySQL은 utf8mb4를 사용한다.

## 1. 학습목표

강의계획의 Lect12 「MVC 구조를 적용한 웹 애플리케이션 구현」을 학과 공지 게시판으로 실습한다. 게시판 또는 상품관리 프로젝트 중 게시판을 선택했다.

### 11주차와 무엇이 다른가?

|구분|11주차 (회원관리 CRUD)|12주차 (학과 공지 게시판)|
|---|---|---|
|구조|Servlet–DAO–JSP 구조를 이름 없이 사용|같은 구조를 **MVC(Model 2)** 로 이름 붙여 설명하고 Model 1과 비교|
|요청 처리|action 분기로 등록·수정·삭제|action 분기를 **프론트 컨트롤러**로 이해하고 Spring MVC와 대응|
|목록|이름·이메일 검색 (전체 결과를 한 번에 표시)|**검색 + 페이징** (COUNT, LIMIT/OFFSET, 검색 조건 유지)|
|화면|목록·입력 폼|목록·**상세**·작성|
|복습으로 다루는 것|—|PreparedStatement, forward/redirect·PRG, c:out, CSRF|

- Model 1과 MVC(Model 2)의 차이를 설명하고, JSP에 섞인 SQL을 Servlet·DAO로 분리할 수 있다.
- JSP, Servlet, DAO의 책임을 구분하고, 요청 분기부터 응답까지 설명하며 13주차 Spring MVC와 대응시킬 수 있다.
- JDBC PreparedStatement로 제목 검색 및 전체 건수 조회를 구현한다.
- LIMIT/OFFSET을 사용해 한 페이지에 5건을 표시한다.
- 검색어를 유지하며 페이지 및 상세 화면을 이동한다.
- Servlet 입력 검증과 등록 후 리다이렉트를 구현한다.

|수업 구간|내용|분|
|---|---|---|
|도입|11주차와 비교, 완성 화면 확인|10|
|이론|Model 1과 MVC, 요청 분기, 검색·페이징|35|
|예제|Model 1 → MVC 리팩터링, SQL·DAO·Page 읽기 및 실행|40|
|실습|Servlet/JSP 연결, 검색·상세·등록 검증, MVC 위반 찾기|55|
|확장 과제|작성자 검색 설계·적용|20|
|평가·정리|평가문제 및 결과 점검|20|

## 2. 이론

### 2.1 Model 1과 Model 2(MVC)

Model 1은 JSP 하나가 요청 파라미터 읽기, SQL 실행, HTML 출력을 모두 맡는 구조다. 작은 화면은 빨리 만들 수 있지만, 검색·페이징·상세·등록이 늘어나면 JSP 안에 Java 코드와 SQL이 뒤섞여 수정과 재사용이 어렵다. 같은 SQL을 다른 화면에서 다시 쓰기도 어렵다.

Model 2(MVC)는 요청을 받는 Controller(Servlet), 데이터를 다루는 Model(DTO·DAO), 화면만 만드는 View(JSP)로 나눈다. 11주차 회원관리 프로젝트도 이미 이 구조였다. 이번 주에는 그 구조에 MVC라는 이름을 붙이고, Model 1 코드를 MVC로 나누는 과정을 직접 확인한다.

|구분|Model 1|Model 2 (MVC)|
|---|---|---|
|요청 진입|각 JSP 주소로 직접|하나의 Servlet(/board)으로|
|SQL 위치|JSP 안의 스크립틀릿|DAO|
|화면 출력|JSP (Java 코드와 섞임)|JSP (EL/JSTL만)|
|기능 추가 시|JSP가 계속 비대해짐|해당 계층 파일만 수정|
|다음 단계|—|13주차 Spring MVC로 그대로 확장|

### 2.2 MVC의 책임

|역할|실제 파일|담당|피해야 할 일|
|---|---|---|---|
|Model|Post.java, PostDAO.java, DB.java|데이터와 DB 처리|HTML 출력|
|View|list.jsp, detail.jsp, form.jsp|EL/JSTL로 화면 출력|JDBC 연결·SQL 실행|
|Controller|BoardServlet.java|입력 검증·분기·Model 호출·화면 선택|SQL 문자열 직접 관리|
|지원 객체|Page.java|페이지 계산|DB 조회|

브라우저가 /board?keyword=MVC&page=2를 요청하면 Servlet이 검색어와 페이지를 읽고 DAO로 건수를 조회한다. Page가 2페이지의 OFFSET 5를 계산한다. DAO가 글 5건을 반환하면 Servlet은 request 속성으로 전달하고 JSP로 forward한다. JSP가 HTML을 만들면 브라우저가 표시한다.

```mermaid
flowchart TD
  A["브라우저: 검색 요청"] --> B["Controller: BoardServlet"]
  B --> C["Model: PostDAO · Post · Page"]
  C <--> D["MySQL: posts"]
  C --> B
  B --> E["View: list.jsp"]
  E --> A
```

JSP는 WEB-INF/views에 두어 URL로 직접 실행할 수 없게 한다. 모든 화면 진입은 Servlet을 통한다. index.jsp의 리다이렉트 한 줄을 제외한 View에서는 스크립틀릿을 쓰지 않는다.

### 2.3 요청 분기와 프론트 컨트롤러

BoardServlet은 /board 한 주소로 들어오는 모든 요청을 받아 action 파라미터로 처리를 나눈다. 이렇게 하나의 진입점이 요청을 받아 알맞은 처리와 화면으로 보내는 구조를 프론트 컨트롤러라고 한다. Spring MVC에서는 DispatcherServlet이 이 역할을 맡고, 개발자는 분기 대신 매핑 애너테이션을 작성한다.

|요청|BoardServlet 분기|결과|13주차 Spring MVC 대응|
|---|---|---|---|
|GET /board?keyword=…&page=…|case "", "list"|list.jsp로 forward|@GetMapping("/board")|
|GET /board?action=detail&id=…|case "detail"|detail.jsp로 forward|@GetMapping("/board/{id}")|
|GET /board?action=new|case "new"|form.jsp로 forward|@GetMapping("/board/new")|
|POST /board (action=create)|doPost|/board로 redirect|@PostMapping("/board")|

|Servlet MVC (12주차)|Spring MVC (13주차)|
|---|---|
|switch(action) 분기|메서드별 @GetMapping/@PostMapping|
|req.setAttribute("posts", …)|model.addAttribute("posts", …)|
|view(req, resp, "list")|return "list";|
|PostDAO 직접 생성|스프링이 객체를 만들어 주입 (14주차 Service 계층 추가)|

### 2.4 검색 조건과 바인딩

```sql
SELECT COUNT(*)
FROM posts
WHERE title LIKE ? ESCAPE '!';

SELECT id, title, author, content, created_at
FROM posts
WHERE title LIKE ? ESCAPE '!'
ORDER BY id DESC
LIMIT ? OFFSET ?;
```

keyword=MVC이면 첫 번째 ?에 %MVC%를 바인딩한다. PreparedStatement는 입력을 SQL 문법이 아닌 값으로 전달한다. %, _는 LIKE의 특별 문자이므로 예제에서는 !로 이스케이프해 문자 그대로 검색한다. 전체 건수와 목록에 같은 WHERE 조건을 사용해야 페이지 수가 일치한다. 빈 검색어의 패턴 %%는 전체 목록이다. 선행 % 검색은 데이터가 커지면 일반 인덱스 활용이 어려우며 이번 실습은 소규모 데이터가 대상이다.

### 2.5 페이징의 원리와 페이지 계산

페이징은 검색 결과 전체를 한 번에 가져오지 않고, '전체 몇 건인가'와 '이번 페이지의 5건'을 따로 묻는 방법이다. 요청 하나에 SQL이 두 번 실행된다.

1. **COUNT** — 검색 조건에 맞는 전체 건수를 구한다. 페이지 수와 페이지 번호 링크를 만드는 데 쓴다.
2. **페이지 보정** — 요청한 page를 1~마지막 페이지 사이로 맞춘다.
3. **LIMIT/OFFSET 조회** — 앞에서 OFFSET개를 건너뛰고 LIMIT(5)개만 가져온다. ORDER BY가 있어야 '앞에서'의 기준이 고정된다.

![페이징 원리 — 23건을 5건씩 나누면 5페이지, 페이지별 OFFSET](assets/screens/lec_paging.png)


pageSize=5, totalPages=max(1, ceil(totalCount / 5.0)), offset=(page-1)×5다. 빈 검색 결과도 UI에서는 1/1페이지로 표시한다. page가 누락·음수·문자·범위 초과이면 Page 클래스가 유효한 범위로 보정한다.

|전체 건수|페이지 수|페이지|OFFSET|표시 건수|
|---|---|---|---|---|
|23|5|1|0|5|
|23|5|2|5|5|
|23|5|5|20|3|
|12|3|3|10|2|
|0|1|1|0|0|

ORDER BY id DESC는 순서를 고정한다. 새 글이 추가되면 다음 조회 결과는 바뀔 수 있다. GET 검색 폼은 page=1로 초기화하며, 페이지 링크에는 keyword와 page를 함께 전달한다. c:url/c:param은 한글·공백·& 등의 검색어를 URL에 맞게 인코딩한다.

#### 풀이 예제 — /board?keyword=MVC&page=2

|순서|계산·실행|결과|
|---|---|---|
|① COUNT|SELECT COUNT(*) … WHERE title LIKE '%MVC%'|12|
|② 페이지 수|ceil(12 / 5)|3|
|③ 페이지 보정|max(1, min(2, 3))|2|
|④ OFFSET|(2 − 1) × 5|5|
|⑤ 목록 조회|… ORDER BY id DESC LIMIT 5 OFFSET 5|id 13, 11, 9, 7, 5|
|⑥ 번호 링크|start=((2−1)/5)×5+1, end=min(start+4, 3)|1 [2] 3, 이전·다음|

![풀이 예제 — MVC 검색 12건의 페이지 분할과 보정 규칙](assets/screens/wb05_page.png)

![실제 실행 결과 — Page 클래스에 여러 page·건수를 넣었을 때의 계산 값](assets/screens/wb05_run.png)

이 계산을 코드로 옮긴 것이 Page 클래스다. 생성자에서 ②③을, getOffset에서 ④를, getStart/getEnd에서 ⑥을 계산한다.

```java
public Page(String raw, int count) {
    totalPages = Math.max(1, (int) ((count + (long) SIZE - 1) / SIZE)); // ② 올림 나눗셈
    int requested = 1;
    try { requested = Integer.parseInt(raw); } catch (NumberFormatException ignored) { }
    number = Math.max(1, Math.min(requested, totalPages));               // ③ 보정
}
public int getOffset() { return (number - 1) * SIZE; }                   // ④
public int getStart()  { return ((number - 1) / 5) * 5 + 1; }            // ⑥ 번호 링크 5개 단위
public int getEnd()    { return Math.min(getStart() + 4, totalPages); }
```

연습: 검색어 없이 page=5이면 COUNT 23 → 5페이지 → OFFSET 20 → id 3, 2, 1(3건)이다. page=999는 5로, page=abc는 1로 보정된다.


### 2.6 요청 범위와 Servlet의 상태

request 속성은 한 번의 목록/상세 응답에 사용한다. session에는 등록 폼의 CSRF 토큰만 둔다. Servlet 인스턴스는 여러 요청이 공유하므로 검색어·Connection·목록을 인스턴스 필드에 보관하지 않는다. 예제의 DAO는 상태가 없고 JDBC 객체는 메서드 지역변수다.

<toggle>
복습 — 10·11주차에서 다룬 forward/redirect·PRG·출력 처리

forward는 같은 요청을 JSP로 넘기므로 request.setAttribute 값이 유지된다. 주소창은 /board 그대로다. redirect는 브라우저가 새 GET 요청을 보내므로 request 속성이 사라진다. 등록 POST → DB INSERT → redirect → 목록 GET을 PRG라고 하며 새로고침에 의한 중복 등록을 줄인다. 동시에 두 번 제출하는 상황까지 막는 것은 별도 과제다.

출력하는 사용자 문자열은 c:out으로 HTML 이스케이프한다. SQL 바인딩은 SQL 주입 대응이고, HTML 이스케이프는 브라우저 스크립트 실행 방지다. 입력 길이는 HTML 속성과 서버 양쪽에서 검사한다. 날짜는 DB 저장 값을 그대로 표시하며 운영 시간대 정책은 확장 주제다.
</toggle>

## 3. 예제

### 3.1 프로젝트 구성

|경로|용도|
|---|---|
|database/01_schema.sql|DB, 테이블, 최소 권한 실습 계정|
|database/02_seed.sql|초기 공지 23건|
|mvc-board/pom.xml|WAR 및 라이브러리|
|src/main/resources/db.properties|로컬 DB 연결 설정|
|src/main/java/edu/javaapp/DB.java|Connection 생성|
|Post.java, Page.java|글 데이터와 페이지 계산|
|PostDAO.java|COUNT·목록·상세·등록 SQL|
|BoardServlet.java|/board 컨트롤러|
|src/main/webapp/WEB-INF/views/*.jsp|목록·상세·작성 화면|
|src/main/webapp/style.css|공통 화면 스타일|

### 3.2 단계별 예제: Model 1 → MVC 리팩터링

아래는 설명용 나쁜 예시다. 프로젝트에 넣거나 실행하지 않는다. JSP 하나가 파라미터 읽기, DB 연결, SQL 실행, 출력을 모두 한다.

```html
<%-- list_model1.jsp : Model 1 방식 (설명용) --%>
<%@ page import="java.sql.*" %>
<%
  String keyword = request.getParameter("keyword");                 // ① 요청 처리
  try (Connection con = DriverManager.getConnection(url, user, pw); // ② DB 연결
       PreparedStatement ps = con.prepareStatement(
         "SELECT id, title FROM posts WHERE title LIKE ? ORDER BY id DESC")) {
    ps.setString(1, "%" + keyword + "%");                           // ③ SQL 실행
    ResultSet rs = ps.executeQuery();
    while (rs.next()) {
%>
  <tr><td><%= rs.getInt("id") %></td><td><%= rs.getString("title") %></td></tr>
<%  }
  }
%>
```

문제점: keyword가 없으면 "%null%"로 검색된다. 제목을 이스케이프 없이 출력한다. DB 접속 정보가 화면 파일에 있다. 여기에 COUNT와 페이징까지 넣으면 JSP가 감당하기 어려워진다.

|Model 1 코드|옮겨갈 곳 (MVC)|
|---|---|
|① request.getParameter, 빈 값 처리, 길이 검사|BoardServlet (Controller)|
|② DriverManager.getConnection|DB.java + db.properties (Model)|
|③ SQL 실행과 결과 담기|PostDAO.findAll → List<Post> (Model)|
|<%= rs.getString("title") %>|list.jsp의 c:forEach + c:out (View)|

![Model 1(JSP 하나가 모두 처리)과 Model 2(MVC: Servlet→DAO→JSP) 비교](assets/screens/lec_model12.png)

#### 같은 기능의 Model 2 코드

Model 1의 ①②③과 출력을 세 파일로 나눈 모습이다. 브라우저 화면은 같지만 코드의 위치가 다르다.

```java
// ① Controller — BoardServlet.doGet (목록 분기)
String keyword = text(req, "keyword");          // null → "" 로 보정
req.setAttribute("keyword", keyword);
req.setAttribute("posts", dao.findAll(keyword, page.getOffset()));
view(req, resp, "list");                        // JSP 선택은 Controller가
```

```java
// ②③ Model — PostDAO.findAll (DB 연결은 DB.open, 접속 정보는 db.properties)
try (Connection con = DB.open();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ps.setString(1, pattern(keyword));
    try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) posts.add(map(rs));   // ResultSet → Post 객체
    }
}
return posts;                                   // HTML을 만들지 않는다
```

```html
<%-- View — list.jsp : Java 코드·SQL 없이 EL/JSTL만 --%>
<c:forEach var="post" items="${posts}">
  <tr><td>${post.id}</td><td><c:out value="${post.title}"/></td></tr>
</c:forEach>
```

비교 포인트: Model 1에서는 기능을 바꿀 때 JSP 하나를 고치지만, Model 2에서는 SQL은 DAO, 분기·검증은 Servlet, 모양은 JSP만 고친다. 페이징을 추가해도 JSP에는 번호 링크 출력만 늘어난다.


### 3.3 단계별 예제: DB에서 2페이지 조회

Workbench에서 01_schema.sql, 02_seed.sql 순으로 실행한다. seed는 빈 테이블에서 한 번만 실행한다.

```sql
USE javaapp12;
SELECT COUNT(*) AS total FROM posts;
SELECT id, title
FROM posts
WHERE title LIKE '%MVC%'
ORDER BY id DESC
LIMIT 5 OFFSET 5;
```

기대 결과는 total=23, 검색 2페이지의 id=13,11,9,7,5다. 초기 데이터에서 홀수 번호의 제목에 MVC가 포함된다. 이미 등록한 글이 있다면 기준 결과가 달라진다.

### 3.4 단계별 예제: Controller에서 View로 전달

```java
String keyword = text(req, "keyword");
int total = dao.count(keyword);
Page page = new Page(req.getParameter("page"), total);

req.setAttribute("keyword", keyword);
req.setAttribute("total", total);
req.setAttribute("paging", page);
req.setAttribute("posts", dao.findAll(keyword, page.getOffset()));

view(req, resp, "list");
```

이 코드는 BoardServlet의 목록 분기에서 실행된다. PostDAO는 데이터를 반환하고 JSP 선택은 Controller가 수행한다. 전체 실행 소스는 하위 워크북에 파일 단위로 모두 제시한다.

### 3.5 단계별 예제: 검색어를 유지하는 페이지 링크

```jsp
<c:url var="pageUrl" value="/board">
  <c:param name="keyword" value="${keyword}"/>
  <c:param name="page" value="${n}"/>
</c:url>
<a href="<c:out value='${pageUrl}'/>">${n}</a>
```

n은 list.jsp의 c:forEach에서 제공하는 페이지 번호다. 단독 복사할 때는 반복문 내부에 넣는다. 상세 링크와 목록 복귀 링크에도 검색어와 페이지를 포함한다.

### 3.6 단계별 예제: 목록과 상세 페이지 구현

목록 → 상세 → 목록으로 돌아올 때 검색어와 페이지가 URL을 따라 계속 전달되는 것이 핵심이다.

![목록 → 상세 → 목록 복귀: keyword와 page가 URL로 전달되는 흐름](assets/screens/lec_list_detail.png)

#### (1) 목록 화면 — list.jsp

![목록 화면(실제 실행) — MVC 검색 2페이지](assets/screens/wb08_list.png)

|화면 영역|만드는 코드|사용하는 request 속성|
|---|---|---|
|"총 12건 · 2/3페이지"|`${total}`, `${paging.number}/${paging.totalPages}`|total, paging|
|검색 폼|GET form, hidden page=1, value에 c:out keyword|keyword|
|표의 행|c:forEach var="post" items="${posts}"|posts|
|제목 링크|c:url + c:param(action=detail, id, keyword, page)|post.id, keyword, paging.number|
|빈 결과|c:if test="${empty posts}"|posts|
|이전·번호·다음|c:if, c:forEach begin=start end=end, c:choose|paging|

```html
<c:forEach var="post" items="${posts}">
  <c:url var="detailUrl" value="/board">
    <c:param name="action" value="detail"/>
    <c:param name="id" value="${post.id}"/>
    <c:param name="keyword" value="${keyword}"/>
    <c:param name="page" value="${paging.number}"/>
  </c:url>
  <tr>
    <td>${post.id}</td>
    <td><a href="<c:out value='${detailUrl}'/>"><c:out value="${post.title}"/></a></td>
    <td><c:out value="${post.author}"/></td>
    <td><c:out value="${post.createdAt}"/></td>
  </tr>
</c:forEach>
<c:if test="${empty posts}">
  <tr><td colspan="4">검색 결과가 없습니다.</td></tr>
</c:if>
```

13번 제목의 링크는 /mvc-board/board?action=detail&id=13&keyword=MVC&page=2가 된다.

#### (2) 상세 분기 — BoardServlet

```java
case "detail" -> {
    int id;
    try { id = Integer.parseInt(text(req, "id")); }
    catch (NumberFormatException e) { resp.sendError(400, "글 번호는 정수여야 합니다."); return; }
    Post post = dao.find(id);                       // SELECT * FROM posts WHERE id=?
    if (post == null) { resp.sendError(404, "글이 없습니다."); return; }
    req.setAttribute("post", post);
    req.setAttribute("keyword", text(req, "keyword"));  // 복귀용 검색어
    req.setAttribute("backPage", text(req, "page"));    // 복귀용 페이지
    view(req, resp, "detail");
}
```

id가 숫자가 아니면 400, 없는 글이면 404다. 상세 화면은 목록을 다시 조회하지 않고 keyword·page 값만 넘겨 받아 복귀 링크에 쓴다.

#### (3) 상세 화면 — detail.jsp

![상세 화면(실제 실행) — 검색 2페이지에서 13번을 연 화면](assets/screens/wb09_detail.png)

![목록으로 복귀(실제 실행) — 같은 MVC 검색 2페이지](assets/screens/wb09_back.png)

```html
<h1><c:out value="${post.title}"/></h1>
<p><c:out value="${post.author}"/> · <c:out value="${post.createdAt}"/></p>
<pre class="content"><c:out value="${post.content}"/></pre>
<c:url var="backUrl" value="/board">
  <c:param name="keyword" value="${keyword}"/>
  <c:param name="page" value="${backPage}"/>
</c:url>
<a href="<c:out value='${backUrl}'/>">목록으로</a>
```

본문의 줄바꿈은 pre와 white-space: pre-wrap으로 유지하고, c:out으로 HTML을 이스케이프한다. '목록으로'는 /board?keyword=MVC&page=2를 다시 요청하므로 같은 검색 결과 2페이지가 보인다.

확인: 없는 id(999999)를 열면 404, id=abc면 400이 나오는지 확인한다. 목록 링크에서 keyword를 빼면 복귀 시 전체 목록으로 바뀌는 것도 비교해 본다.

## 4. 실습 및 과제

### 4.1 기본 실습: 공지 게시판 완성

하위 워크북의 준비 → SQL → Model → Controller → View → 실행 순서를 따른다. 각 단계의 전체 코드를 해당 경로에 저장한다. 완성본을 먼저 실행한 후 새 Maven 프로젝트에서 파일을 재작성해도 된다.

1. JDK 21과 Tomcat 10.1을 Eclipse에 등록한다.
2. MySQL 스키마와 초기 데이터를 생성한다.
3. Maven 프로젝트를 가져오고 db.properties를 설정한다.
4. /board에서 23건 및 5페이지를 확인한다.
5. MVC를 검색하고 2페이지로 이동한다.
6. 상세를 연 뒤 목록으로 돌아와 검색 상태가 유지되는지 확인한다.
7. 새 공지를 등록하고 새로고침하여 중복 등록 여부를 확인한다.
8. 없는 검색어·잘못된 page·없는 id의 처리를 확인한다.
9. 3.2의 Model 1 예시에서 MVC 위반 지점을 찾아, 각각 어느 파일로 옮겨야 하는지 표시한다.

### 4.2 제출 과제: 작성자 검색 추가

요구사항: 검색 폼에 제목/작성자 선택을 추가하고, 선택 조건에 따른 COUNT와 목록 검색이 동일하게 동작하게 한다. 페이지 링크 및 상세 복귀에서도 검색 기준을 유지한다. 입력받은 컬럼명을 SQL에 직접 연결하지 말고 title 또는 author로 서버에서 허용 목록을 적용한다.

제출물: 수정 소스, 목록/검색2페이지/상세복귀/빈결과 캡처 4장, MVC 역할표, 요청 흐름 5문장, 확인표. README에 실행 순서와 본인 변경점을 기록한다. 실제 DB 비밀번호는 제출하지 않는다.

|평가 요소|배점|확인 기준|
|---|---|---|
|MVC 분리|25|JSP에 SQL 없음, Servlet에서 DAO 호출|
|검색|20|제목·작성자 조건 및 허용 목록|
|페이징|25|COUNT 일치, 검색 조건 유지, 경계값|
|상세·등록|15|목록 복귀, 길이 검증, PRG|
|설명·실행 증거|15|캡처와 요청 흐름 설명|

선택 확장: 수정·삭제를 POST 방식으로 추가한다. 인증 및 작성자 권한 확인, CSRF, 삭제 후 마지막 페이지 보정까지 설계한다. 기본 완성본의 기능으로 표시하지 않는다.

## 5. 평가문제(객관식 및 단답형)

### 객관식: 각 문항에서 가장 알맞은 답 하나를 고르시오.

1. MVC에서 HTTP 입력을 읽고 화면을 선택하는 구성요소는? ① JSP ② Servlet Controller ③ DB 테이블 ④ CSS
2. Model 1 구조의 문제점으로 옳은 것은? ① Servlet이 필요 없어 확장이 쉽다 ② 화면·SQL·분기가 한 JSP에 섞여 수정과 재사용이 어렵다 ③ SQL 주입이 원천 차단된다 ④ 페이징이 자동으로 처리된다
3. request 속성을 유지하면서 JSP로 이동하는 방법은? ① forward ② redirect ③ 새 브라우저 ④ DB 재접속
4. 한 페이지 5건일 때 3페이지의 OFFSET은? ① 3 ② 5 ③ 10 ④ 15
5. 검색 결과 12건, 크기 5일 때 페이지 수는? ① 2 ② 3 ③ 5 ④ 12
6. 검색 결과의 페이지 수를 구할 COUNT 쿼리는? ① 검색 조건 없는 COUNT ② 목록과 같은 WHERE를 적용한 COUNT ③ 항상 5 ④ 현재 페이지 행 수
7. 다음 중 MVC 위반은? ① list.jsp에서 PreparedStatement 실행 ② BoardServlet이 PostDAO 호출 ③ JSP가 EL로 목록 출력 ④ PostDAO가 List<Post> 반환
8. 등록 후 redirect의 주된 목적은? ① 비밀번호 암호화 ② 새로고침으로 인한 POST 재전송 감소 ③ SQL 정렬 ④ 페이지 수 증가
9. 검색어에 &나 한글이 있어도 페이지 링크가 깨지지 않게 값을 인코딩하는 JSTL 태그는? ① c:out ② c:param ③ c:if ④ c:remove
10. BoardServlet의 case "list" 분기처럼 요청 주소를 처리 메서드에 연결하는 Spring MVC의 요소는? ① @GetMapping ② @Entity ③ @Test ④ @Value

### 단답형

11. MVC의 M, V, C를 각각 쓰고 예제의 파일 한 개씩 연결하시오.
12. total=23, pageSize=5, page=5일 때 totalPages, offset, 표시 건수를 쓰시오.
13. 페이지 링크에서 검색어를 전달하지 않으면 어떤 문제가 생기는가?
14. JSP를 WEB-INF/views에 두는 이유를 쓰시오.
15. 목록에서 page=-3, page=abc, page=999를 입력했을 때 초기 23건 기준 처리 결과를 쓰시오.

<toggle>
정답 및 해설 — 풀이 후 확인

1② 입력 검증과 화면 선택은 Controller의 역할이다. 2② Model 1은 화면·SQL·분기가 한 파일에 섞인다. 3① 동일 요청을 사용한다. 4③ (3-1)×5=10. 5② 올림하여 3. 6② 조건이 일치해야 한다. 7① View에서 SQL을 실행하면 MVC 위반이다. 8② PRG 패턴이다. 9② c:url 안의 c:param이 값을 URL 인코딩한다. 10① 요청 매핑 애너테이션이다.

11. Model=Post/PostDAO, View=list.jsp, Controller=BoardServlet. 12. 5페이지, OFFSET 20, 3건. 13. 다음 페이지에서 전체 목록으로 바뀌거나 검색 상태가 사라진다. 14. 외부 직접 접근을 막고 Controller가 전달한 데이터로 화면을 구성하기 위해서다. 15. 각각 1페이지, 1페이지, 5페이지로 보정한다.
</toggle>

## 6. 학습요약

MVC는 화면·요청·데이터의 책임을 분리한다. Model 1처럼 JSP 하나에 SQL과 화면을 섞지 않고, 하나의 Servlet이 요청을 받아 action으로 분기한다. Servlet은 DAO의 결과를 request 속성에 저장하고 JSP로 forward한다. DAO는 같은 검색 조건으로 COUNT와 목록을 조회한다. Page는 페이지 수와 OFFSET을 계산한다. JSP는 EL/JSTL로 화면을 만들고 페이지 링크에 검색 조건을 유지한다. 등록 후에는 redirect로 목록을 새로 요청한다.

완료 기준: 23건 목록, MVC 검색 12건, 검색 상태를 유지하는 2페이지, 상세복귀, 새 글 등록, 빈 결과와 잘못된 페이지 처리까지 직접 설명하고 재현할 수 있다.

다음 주(13주차)에는 같은 구조를 Spring MVC의 Controller·View·Mapping으로 구현한다. 이번 주의 switch(action) 분기가 @GetMapping으로, req.setAttribute가 model.addAttribute로 바뀐다.

공식 참고: [Tomcat 10.1 문서](https://tomcat.apache.org/tomcat-10.1-doc/), [Tomcat 10.1 마이그레이션](https://tomcat.apache.org/migration-10.1.html), [Connector/J Maven 설정](https://dev.mysql.com/doc/connector-j/en/connector-j-installing-maven.html).
