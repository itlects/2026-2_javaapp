<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*, edu.javaapp.ex.common.DB" %>
<%-- 예제 1 · Model 1 (나쁜 예): JSP 하나가 요청 처리, DB 연결, SQL 실행, 출력을 모두 한다.
     강의자료의 DriverManager.getConnection(url, user, pw) 대신, 비밀번호가 JSP에 들어가지 않도록 DB.open()을 썼다. --%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>예제 1 · Model 1</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body>
<main>
  <h1>Model 1 — 제목 검색</h1>
  <p>JSP 한 파일: <code>/ex1/model1.jsp</code></p>
  <form method="get"><input name="keyword"><button>검색</button></form>
  <table>
    <thead><tr><th>번호</th><th>제목</th></tr></thead>
    <tbody>
<%
  String keyword = request.getParameter("keyword");               // ① 요청 처리 (null 검사 없음)
  int rows = 0;
  try (Connection con = DB.open();                                 // ② DB 연결
       PreparedStatement ps = con.prepareStatement(
         "SELECT id, title FROM posts WHERE title LIKE ? ORDER BY id DESC")) {
    ps.setString(1, "%" + keyword + "%");                          // ③ SQL 실행
    try (ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        rows++;
%>
      <tr><td><%= rs.getInt("id") %></td><td><%= rs.getString("title") %></td></tr>
<%    }                                                            // ④ 출력 (이스케이프 없음)
    }
  }
%>
    </tbody>
  </table>
  <p>조회 건수: <%= rows %>건</p>
</main>
</body>
</html>
