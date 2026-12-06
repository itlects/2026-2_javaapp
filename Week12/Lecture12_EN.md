## Development Environment

|Item|This week|
|---|---|
|OS|Windows 10, 64-bit|
|Java|JDK 21, JAVA_HOME set to the JDK folder|
|IDE|Eclipse 2025-09, Enterprise Java and Web Developers|
|DB server|MySQL Community Server 8.0.46, localhost:3306|
|DB tool|MySQL Workbench 8|
|Web server|Apache Tomcat 10.1.x, run on JDK 21, port 8080|
|Web specs|Jakarta Servlet 6.0 / JSP 3.1 / JSTL 3.0|
|Build|Maven WAR, Java release 21, UTF-8|
|Libraries|Connector/J 8.0.33, JSTL API 3.0.0 and implementation 3.0.1|
|Project / URL|mvc-board / http://localhost:8080/mvc-board/board|

Tomcat 10.1 uses jakarta.servlet. Do not mix in javax.servlet examples. The DB server version and the JDBC driver version belong to different products. Libraries are downloaded through pom.xml, so the first run needs an internet connection.

Common settings: Eclipse → Window → Preferences → General → Workspace → Text file encoding UTF-8. Select JDK 21 in Java → Installed JREs. Project Properties → Java Compiler 21. MySQL uses utf8mb4.

## 1. Learning Objectives

This week covers Lect12, "Implementing a web application with the MVC structure", through a department notice board. Of the two suggested projects (board or product management), we use the board.

### How is this different from Week 11?

|Item|Week 11 (member CRUD)|Week 12 (department notice board)|
|---|---|---|
|Structure|Servlet–DAO–JSP used without naming it|The same structure named **MVC (Model 2)** and compared with Model 1|
|Request handling|action branches for create, update, delete|action branching understood as a **front controller** and mapped to Spring MVC|
|List|Name/email search (all results on one page)|**Search + pagination** (COUNT, LIMIT/OFFSET, keeping search state)|
|Screens|List and form|List, **detail**, write|
|Reviewed only|—|PreparedStatement, forward/redirect and PRG, c:out, CSRF|

- Explain the difference between Model 1 and MVC (Model 2), and move SQL out of a JSP into a Servlet and a DAO.
- Distinguish the responsibilities of JSP, Servlet and DAO, explain a request from branching to response, and map it to Spring MVC (Week 13).
- Implement title search and total count with JDBC PreparedStatement.
- Show five posts per page with LIMIT/OFFSET.
- Move between pages and the detail screen while keeping the search keyword.
- Implement Servlet input validation and redirect after create.

|Class segment|Content|Min|
|---|---|---|
|Introduction|Comparison with Week 11, finished screen|10|
|Theory|Model 1 vs MVC, request branching, search and pagination|35|
|Examples|Model 1 → MVC refactoring; reading and running SQL, DAO, Page|40|
|Practice|Connecting Servlet/JSP; checking search, detail, create; finding MVC violations|55|
|Extension task|Designing and adding author search|20|
|Assessment and wrap-up|Review questions and result check|20|

## 2. Theory

### 2.1 Model 1 and Model 2 (MVC)

In Model 1, a single JSP reads request parameters, runs SQL and prints HTML. Small screens are quick to build, but once search, pagination, detail and create are added, Java code and SQL get tangled inside the JSP and become hard to change or reuse. The same SQL is also hard to reuse on another screen.

Model 2 (MVC) splits the work into a Controller that receives requests (Servlet), a Model that handles data (DTO and DAO), and a View that only renders the screen (JSP). The Week 11 member project already had this structure. This week we give it the name MVC and walk through splitting Model 1 code into MVC.

|Item|Model 1|Model 2 (MVC)|
|---|---|---|
|Entry point|Each JSP URL directly|One Servlet (/board)|
|Where SQL lives|Scriptlets inside the JSP|DAO|
|Screen output|JSP mixed with Java code|JSP with EL/JSTL only|
|Adding features|The JSP keeps growing|Only the relevant layer file changes|
|Next step|—|Extends directly to Spring MVC in Week 13|

### 2.2 Responsibilities in MVC

|Role|Files|Responsible for|Must avoid|
|---|---|---|---|
|Model|Post.java, PostDAO.java, DB.java|Data and DB access|Printing HTML|
|View|list.jsp, detail.jsp, form.jsp|Rendering with EL/JSTL|JDBC connections, running SQL|
|Controller|BoardServlet.java|Validation, branching, calling the Model, choosing the view|Managing SQL strings directly|
|Helper|Page.java|Page calculation|DB queries|

When the browser requests /board?keyword=MVC&page=2, the Servlet reads the keyword and page and asks the DAO for the count. Page calculates OFFSET 5 for page 2. The DAO returns five posts, the Servlet stores them as request attributes and forwards to the JSP. The JSP builds the HTML and the browser shows it.

```mermaid
flowchart TD
  A["Browser: search request"] --> B["Controller: BoardServlet"]
  B --> C["Model: PostDAO · Post · Page"]
  C <--> D["MySQL: posts"]
  C --> B
  B --> E["View: list.jsp"]
  E --> A
```

JSPs live under WEB-INF/views so they cannot be opened directly by URL. Every screen is reached through the Servlet. Apart from the one-line redirect in index.jsp, views contain no scriptlets.

### 2.3 Request Branching and the Front Controller

BoardServlet receives every request to the single address /board and splits the work by the action parameter. A structure in which one entry point receives requests and sends them to the right handler and view is called a front controller. In Spring MVC, DispatcherServlet plays this role, and developers write mapping annotations instead of branches.

|Request|BoardServlet branch|Result|Spring MVC (Week 13)|
|---|---|---|---|
|GET /board?keyword=…&page=…|case "", "list"|forward to list.jsp|@GetMapping("/board")|
|GET /board?action=detail&id=…|case "detail"|forward to detail.jsp|@GetMapping("/board/{id}")|
|GET /board?action=new|case "new"|forward to form.jsp|@GetMapping("/board/new")|
|POST /board (action=create)|doPost|redirect to /board|@PostMapping("/board")|

|Servlet MVC (Week 12)|Spring MVC (Week 13)|
|---|---|
|switch(action) branching|@GetMapping/@PostMapping per method|
|req.setAttribute("posts", …)|model.addAttribute("posts", …)|
|view(req, resp, "list")|return "list";|
|PostDAO created directly|Spring creates and injects objects (Service layer added in Week 14)|

### 2.4 Search Conditions and Binding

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

With keyword=MVC, %MVC% is bound to the first ?. PreparedStatement passes input as a value, not as SQL syntax. % and _ are special characters in LIKE, so the example escapes them with ! to search for them literally. The count and the list must use the same WHERE condition, or the page count will not match. An empty keyword gives the pattern %%, which is the full list. A leading % makes normal indexes hard to use on large tables; this lab uses a small data set.

### 2.5 Page Calculation

pageSize=5, totalPages=max(1, ceil(totalCount / 5.0)), offset=(page-1)×5. An empty result is still shown as page 1 of 1. If page is missing, negative, non-numeric or out of range, the Page class corrects it to a valid value.

|Total|Pages|Page|OFFSET|Shown|
|---|---|---|---|---|
|23|5|1|0|5|
|23|5|2|5|5|
|23|5|5|20|3|
|12|3|3|10|2|
|0|1|1|0|0|

ORDER BY id DESC fixes the order. New posts may change the next result. The GET search form resets page to 1, and page links carry both keyword and page. c:url/c:param encode Korean text, spaces and & for the URL.

### 2.6 Request Scope and Servlet State

Request attributes serve a single list or detail response. The session holds only the CSRF token for the create form. One Servlet instance is shared by many requests, so the keyword, Connection or list must never be stored in instance fields. The example DAO is stateless and JDBC objects are local variables.

<toggle>
Review — forward/redirect, PRG and output handling from Weeks 10–11

forward passes the same request to the JSP, so request.setAttribute values are kept and the address bar still shows /board. redirect makes the browser send a new GET request, so request attributes are gone. Create POST → DB INSERT → redirect → list GET is called PRG; it reduces duplicate posts caused by refreshing. Preventing two simultaneous submissions is a separate topic.

User strings are printed with c:out for HTML escaping. SQL binding protects against SQL injection; HTML escaping prevents scripts from running in the browser. Input length is checked both in HTML attributes and on the server. Dates are shown as stored in the DB; time-zone policy is an extension topic.
</toggle>

## 3. Examples

### 3.1 Project Layout

|Path|Purpose|
|---|---|
|database/01_schema.sql|DB, table, least-privilege lab account|
|database/02_seed.sql|23 initial notices|
|mvc-board/pom.xml|WAR and libraries|
|src/main/resources/db.properties|Local DB connection settings|
|src/main/java/edu/javaapp/DB.java|Creates Connections|
|Post.java, Page.java|Post data and page calculation|
|PostDAO.java|COUNT, list, detail and insert SQL|
|BoardServlet.java|/board controller|
|src/main/webapp/WEB-INF/views/*.jsp|List, detail and write screens|
|src/main/webapp/style.css|Shared styles|

### 3.2 Step-by-step: Model 1 → MVC Refactoring

The code below is a bad example for explanation only. Do not add it to the project or run it. One JSP reads parameters, connects to the DB, runs SQL and prints output.

```html
<%-- list_model1.jsp : Model 1 style (for explanation) --%>
<%@ page import="java.sql.*" %>
<%
  String keyword = request.getParameter("keyword");                 // ① request handling
  try (Connection con = DriverManager.getConnection(url, user, pw); // ② DB connection
       PreparedStatement ps = con.prepareStatement(
         "SELECT id, title FROM posts WHERE title LIKE ? ORDER BY id DESC")) {
    ps.setString(1, "%" + keyword + "%");                           // ③ SQL execution
    ResultSet rs = ps.executeQuery();
    while (rs.next()) {
%>
  <tr><td><%= rs.getInt("id") %></td><td><%= rs.getString("title") %></td></tr>
<%  }
  }
%>
```

Problems: without a keyword it searches for "%null%". Titles are printed without escaping. DB credentials sit in a view file. Adding COUNT and pagination here would make the JSP unmanageable.

|Model 1 code|Where it moves (MVC)|
|---|---|
|① request.getParameter, empty-value handling, length checks|BoardServlet (Controller)|
|② DriverManager.getConnection|DB.java + db.properties (Model)|
|③ Running SQL and collecting results|PostDAO.findAll → List<Post> (Model)|
|<%= rs.getString("title") %>|c:forEach + c:out in list.jsp (View)|

### 3.3 Step-by-step: Page 2 in the DB

Run 01_schema.sql and then 02_seed.sql in Workbench. Run the seed only once on an empty table.

```sql
USE javaapp12;
SELECT COUNT(*) AS total FROM posts;
SELECT id, title
FROM posts
WHERE title LIKE '%MVC%'
ORDER BY id DESC
LIMIT 5 OFFSET 5;
```

Expected: total=23, and page 2 of the search shows ids 13, 11, 9, 7, 5. In the seed data, odd-numbered titles contain MVC. If you have already added posts, the results will differ.

### 3.4 Step-by-step: From Controller to View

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

This runs in the list branch of BoardServlet. PostDAO returns data; the Controller chooses the JSP. The complete source is given file by file in the workbook.

### 3.5 Step-by-step: Page Links that Keep the Keyword

```html
<c:url var="pageUrl" value="/board">
  <c:param name="keyword" value="${keyword}"/>
  <c:param name="page" value="${n}"/>
</c:url>
<a href="<c:out value='${pageUrl}'/>">${n}</a>
```

n is the page number supplied by c:forEach in list.jsp; if you copy this alone, put it inside the loop. Detail links and back-to-list links also carry the keyword and page.

## 4. Practice and Assignment

### 4.1 Basic Practice: Finish the Notice Board

Follow the workbook order: setup → SQL → Model → Controller → View → run. Save the full code of each step at its path. You may run the finished project first and then rewrite the files in a new Maven project.

1. Register JDK 21 and Tomcat 10.1 in Eclipse.
2. Create the MySQL schema and seed data.
3. Import the Maven project and set db.properties.
4. Check 23 posts and 5 pages at /board.
5. Search for MVC and move to page 2.
6. Open a detail page, return to the list and check that the search is kept.
7. Add a notice, refresh, and check for duplicates.
8. Check handling of a missing keyword, an invalid page and a missing id.
9. In the Model 1 example in 3.2, mark each MVC violation and the file it should move to.

### 4.2 Assignment: Add Author Search

Requirements: add a title/author choice to the search form, and make COUNT and the list search work identically for the chosen condition. Keep the search criteria in page links and when returning from the detail page. Do not concatenate the received column name into SQL; allow only title or author on the server (allow list).

Submit: modified source, four screenshots (list / search page 2 / back from detail / empty result), MVC role table, five-sentence request flow, check table. Record run steps and your changes in README. Do not submit your real DB password.

|Criterion|Points|Check|
|---|---|---|
|MVC separation|25|No SQL in JSP, DAO called from Servlet|
|Search|20|Title/author conditions and allow list|
|Pagination|25|Matching COUNT, kept search state, boundary values|
|Detail and create|15|Back to list, length validation, PRG|
|Explanation and evidence|15|Screenshots and request-flow explanation|

Optional extension: add update and delete via POST. Design authentication and author permission checks, CSRF, and last-page correction after delete. Do not present these as features of the base project.

## 5. Review Questions (Multiple Choice and Short Answer)

### Multiple choice: choose the best answer.

1. Which component reads HTTP input and chooses the screen in MVC? ① JSP ② Servlet Controller ③ DB table ④ CSS
2. Which is a problem of the Model 1 structure? ① No Servlet is needed, so it scales easily ② Screen, SQL and branching are mixed in one JSP, making changes and reuse hard ③ SQL injection is impossible ④ Pagination is automatic
3. How do you move to a JSP while keeping request attributes? ① forward ② redirect ③ new browser ④ DB reconnect
4. With 5 posts per page, what is the OFFSET of page 3? ① 3 ② 5 ③ 10 ④ 15
5. With 12 results and page size 5, how many pages are there? ① 2 ② 3 ③ 5 ④ 12
6. Which COUNT query gives the page count of a search result? ① COUNT without the search condition ② COUNT with the same WHERE as the list ③ Always 5 ④ Rows on the current page
7. Which is an MVC violation? ① Running a PreparedStatement in list.jsp ② BoardServlet calling PostDAO ③ JSP printing the list with EL ④ PostDAO returning List<Post>
8. What is the main purpose of redirecting after create? ① Encrypting passwords ② Reducing POST resubmission on refresh ③ Sorting SQL ④ Increasing page count
9. Which JSTL tag encodes values so page links do not break when the keyword contains & or Korean text? ① c:out ② c:param ③ c:if ④ c:remove
10. Which Spring MVC element connects a request address to a handler method, like BoardServlet's case "list"? ① @GetMapping ② @Entity ③ @Test ④ @Value

### Short answer

11. Write M, V and C, and link each to one file from the example.
12. With total=23, pageSize=5, page=5, give totalPages, offset and the number of rows shown.
13. What goes wrong if page links do not pass the keyword?
14. Why are JSPs placed under WEB-INF/views?
15. With the initial 23 posts, what happens for page=-3, page=abc and page=999?

<toggle>
Answers and explanations — check after solving

1② Validation and choosing the screen are the Controller's job. 2② Model 1 mixes screen, SQL and branching in one file. 3① forward uses the same request. 4③ (3-1)×5=10. 5② Rounded up to 3. 6② The conditions must match. 7① Running SQL in the View violates MVC. 8② The PRG pattern. 9② c:param inside c:url URL-encodes the value. 10① It is a request-mapping annotation.

11. Model=Post/PostDAO, View=list.jsp, Controller=BoardServlet. 12. 5 pages, OFFSET 20, 3 rows. 13. The next page shows the full list and the search state is lost. 14. To block direct access and build the screen only from data passed by the Controller. 15. They are corrected to page 1, page 1 and page 5.
</toggle>

## 6. Learning Summary

MVC separates the responsibilities of screen, request and data. Instead of mixing SQL and screen in one JSP as in Model 1, one Servlet receives requests and branches by action. The Servlet stores DAO results as request attributes and forwards to the JSP. The DAO runs COUNT and the list with the same search condition. Page calculates the page count and OFFSET. The JSP builds the screen with EL/JSTL and keeps the search condition in page links. After create, a redirect requests the list again.

Done when you can explain and reproduce: a 23-post list, 12 MVC search results, page 2 with search kept, return from detail, a new post, an empty result and invalid page handling.

Next week (Week 13) builds the same structure with Spring MVC's Controller, View and Mapping. This week's switch(action) becomes @GetMapping, and req.setAttribute becomes model.addAttribute.

Official references: [Tomcat 10.1 docs](https://tomcat.apache.org/tomcat-10.1-doc/), [Tomcat 10.1 migration](https://tomcat.apache.org/migration-10.1.html), [Connector/J Maven setup](https://dev.mysql.com/doc/connector-j/en/connector-j-installing-maven.html).
