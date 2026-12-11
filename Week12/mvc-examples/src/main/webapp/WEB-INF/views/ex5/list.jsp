<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>예제 5 · 페이지 링크</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
  <h1>예제 5 — 검색어를 유지하는 페이지 링크</h1>
  <p>총 ${total}건 · ${paging.number}/${paging.totalPages}페이지</p>
  <form method="get" action="${pageContext.request.contextPath}/ex5/list">
    <input name="keyword" value="<c:out value='${keyword}'/>">
    <input type="hidden" name="page" value="1">
    <button>검색</button>
  </form>
  <table>
    <thead><tr><th>번호</th><th>제목</th></tr></thead>
    <tbody>
    <c:forEach var="post" items="${posts}">
      <tr><td>${post.id}</td><td><c:out value="${post.title}"/></td></tr>
    </c:forEach>
    </tbody>
  </table>
  <nav>
    <c:forEach var="n" begin="${paging.start}" end="${paging.end}">
      <c:url var="pageUrl" value="/ex5/list">
        <c:param name="keyword" value="${keyword}"/>
        <c:param name="page" value="${n}"/>
      </c:url>
      <c:choose>
        <c:when test="${n == paging.number}"><strong>${n}</strong></c:when>
        <c:otherwise><a href="<c:out value='${pageUrl}'/>">${n}</a></c:otherwise>
      </c:choose>
    </c:forEach>
  </nav>
</main>
</body>
</html>
