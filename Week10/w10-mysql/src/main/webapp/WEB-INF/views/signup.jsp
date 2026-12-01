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

