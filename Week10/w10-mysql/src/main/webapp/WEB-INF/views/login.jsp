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
    <p>초기 실습 계정: student / Java1234!</p>
    <p><a href="${pageContext.request.contextPath}/signup">새 계정으로 회원가입</a></p>
</section>

<footer>9주차의 화면을 이어서 MySQL로 구현합니다. 실습에는 가상 정보를 사용하세요.</footer>
</main>
</body>
</html>
