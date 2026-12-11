<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>예제 1 · MVC</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
  <%-- 예제 1 · View: model1.jsp의 ④(출력)를 옮긴 곳. Java 코드와 SQL 없이 EL/JSTL만 쓴다. --%>
  <h1>MVC — 제목 검색</h1>
  <p>Controller: <code>Ex1ListServlet</code> → Model: <code>Ex1PostDAO</code> → View: <code>ex1/list.jsp</code></p>
  <form method="get"><input name="keyword" value="<c:out value='${keyword}'/>"><button>검색</button></form>
  <table>
    <thead><tr><th>번호</th><th>제목</th></tr></thead>
    <tbody>
    <c:forEach var="post" items="${posts}">
      <tr><td>${post.id}</td><td><c:out value="${post.title}"/></td></tr>
    </c:forEach>
    </tbody>
  </table>
  <p>조회 건수: ${posts.size()}건</p>
</main>
</body>
</html>
