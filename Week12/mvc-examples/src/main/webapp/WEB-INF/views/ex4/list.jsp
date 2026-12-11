<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>예제 4 · Controller → View</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
  <h1>예제 4 — Controller가 넘긴 값</h1>
  <table>
    <thead><tr><th>request 속성</th><th>JSP에서 쓴 EL</th><th>값</th></tr></thead>
    <tbody>
      <tr><td>keyword</td><td><code>&#36;{keyword}</code></td><td><c:out value="${keyword}"/></td></tr>
      <tr><td>total</td><td><code>&#36;{total}</code></td><td>${total}</td></tr>
      <tr><td>paging</td><td><code>&#36;{paging.number} / &#36;{paging.totalPages}</code></td><td>${paging.number} / ${paging.totalPages}</td></tr>
      <tr><td>paging</td><td><code>&#36;{paging.offset}</code></td><td>${paging.offset}</td></tr>
      <tr><td>posts</td><td><code>&#36;{posts.size()}</code></td><td>${posts.size()}건</td></tr>
    </tbody>
  </table>
  <h2>posts 목록</h2>
  <table>
    <thead><tr><th>번호</th><th>제목</th><th>작성자</th></tr></thead>
    <tbody>
    <c:forEach var="post" items="${posts}">
      <tr><td>${post.id}</td><td><c:out value="${post.title}"/></td><td><c:out value="${post.author}"/></td></tr>
    </c:forEach>
    </tbody>
  </table>
</main>
</body>
</html>
