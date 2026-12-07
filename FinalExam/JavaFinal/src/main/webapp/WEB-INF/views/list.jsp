<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 관리</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
    <p class="eyebrow">JAVA APPLICATION · FINAL EXAM</p>
    <h1>교육센터 회원 관리</h1>
    <p>회원 정보를 등록하고 검색·수정·삭제합니다.</p>
    <form method="get" action="${pageContext.request.contextPath}/members" class="toolbar">
        <input name="q" value="<c:out value='${q}'/>" placeholder="이름 또는 이메일 검색" aria-label="검색어">
        <button>검색</button>
        <a href="${pageContext.request.contextPath}/members">전체 보기</a>
        <a class="button" href="${pageContext.request.contextPath}/members?action=new">회원 등록</a>
    </form>
    <table>
        <thead><tr><th>번호</th><th>이름</th><th>이메일</th><th>전화번호</th><th>관리</th></tr></thead>
        <tbody>
        <%-- ▶ 3.2: 회원 행 출력과 빈 목록 안내 (관리 칸은 3.5) --%>
        </tbody>
    </table>
</main>
</body>
</html>
