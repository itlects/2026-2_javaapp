<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>12주차 강의 예제</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main>
  <h1>12주차 강의 예제</h1>
  <p>강의자료의 예제를 직접 실행해 보는 프로젝트입니다. 예제마다 링크를 눌러 결과를 확인하세요.</p>
  <table>
    <thead><tr><th>예제</th><th>강의자료</th><th>실행</th></tr></thead>
    <tbody>
      <tr><td>예제 1. Model 1 → MVC</td><td>3.2</td>
          <td><a href="ex1/model1.jsp?keyword=MVC">Model 1 JSP</a> ·
              <a href="ex1/mvc?keyword=MVC">MVC</a></td></tr>
      <tr><td>예제 2. DB에서 2페이지 조회</td><td>3.3</td><td>Workbench에서 sql/ex2_page2.sql 실행</td></tr>
      <tr><td>예제 3. Page와 PostDAO</td><td>2.5</td><td>PageDemo · DaoDemo → Run As → Java Application</td></tr>
      <tr><td>예제 4. Controller에서 View로 전달</td><td>3.4</td>
          <td><a href="ex4/list?keyword=MVC&amp;page=2">/ex4/list?keyword=MVC&amp;page=2</a></td></tr>
      <tr><td>예제 5. 검색어를 유지하는 페이지 링크</td><td>3.5</td>
          <td><a href="ex5/list?keyword=MVC&amp;page=1">/ex5/list?keyword=MVC&amp;page=1</a></td></tr>
      <tr><td>예제 6. 목록과 상세 페이지</td><td>3.6</td>
          <td><a href="ex6/board?keyword=MVC&amp;page=2">/ex6/board?keyword=MVC&amp;page=2</a></td></tr>
    </tbody>
  </table>
</main>
</body>
</html>
