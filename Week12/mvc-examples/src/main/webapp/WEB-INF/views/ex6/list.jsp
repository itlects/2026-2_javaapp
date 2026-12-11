<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>예제 6 · 목록</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
  <h1>예제 6 — 목록</h1>
  <p>총 ${total}건 · ${paging.number}/${paging.totalPages}페이지</p>
  <form method="get" action="${pageContext.request.contextPath}/ex6/board">
    <input name="keyword" value="<c:out value='${keyword}'/>">
    <input type="hidden" name="page" value="1">
    <button>검색</button>
  </form>
  <table>
    <thead><tr><th>번호</th><th>제목</th><th>작성자</th><th>작성일</th></tr></thead>
    <tbody>
    <c:forEach var="post" items="${posts}">
      <c:url var="detailUrl" value="/ex6/board">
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
    </tbody>
  </table>
  <nav>
    <c:forEach var="n" begin="${paging.start}" end="${paging.end}">
      <c:url var="pageUrl" value="/ex6/board">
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
