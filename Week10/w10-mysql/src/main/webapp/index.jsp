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

