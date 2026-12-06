# 12주차 평가문제


### 객관식: 각 문항에서 가장 알맞은 답 하나를 고르시오.

1. MVC에서 HTTP 입력을 읽고 화면을 선택하는 구성요소는? ① JSP ② Servlet Controller ③ DB 테이블 ④ CSS
2. Model 1 구조의 문제점으로 옳은 것은? ① Servlet이 필요 없어 확장이 쉽다 ② 화면·SQL·분기가 한 JSP에 섞여 수정과 재사용이 어렵다 ③ SQL 주입이 원천 차단된다 ④ 페이징이 자동으로 처리된다
3. request 속성을 유지하면서 JSP로 이동하는 방법은? ① forward ② redirect ③ 새 브라우저 ④ DB 재접속
4. 한 페이지 5건일 때 3페이지의 OFFSET은? ① 3 ② 5 ③ 10 ④ 15
5. 검색 결과 12건, 크기 5일 때 페이지 수는? ① 2 ② 3 ③ 5 ④ 12
6. 검색 결과의 페이지 수를 구할 COUNT 쿼리는? ① 검색 조건 없는 COUNT ② 목록과 같은 WHERE를 적용한 COUNT ③ 항상 5 ④ 현재 페이지 행 수
7. 다음 중 MVC 위반은? ① list.jsp에서 PreparedStatement 실행 ② BoardServlet이 PostDAO 호출 ③ JSP가 EL로 목록 출력 ④ PostDAO가 List<Post> 반환
8. 등록 후 redirect의 주된 목적은? ① 비밀번호 암호화 ② 새로고침으로 인한 POST 재전송 감소 ③ SQL 정렬 ④ 페이지 수 증가
9. 검색어에 &나 한글이 있어도 페이지 링크가 깨지지 않게 값을 인코딩하는 JSTL 태그는? ① c:out ② c:param ③ c:if ④ c:remove
10. BoardServlet의 case "list" 분기처럼 요청 주소를 처리 메서드에 연결하는 Spring MVC의 요소는? ① @GetMapping ② @Entity ③ @Test ④ @Value

### 단답형

11. MVC의 M, V, C를 각각 쓰고 예제의 파일 한 개씩 연결하시오.
12. total=23, pageSize=5, page=5일 때 totalPages, offset, 표시 건수를 쓰시오.
13. 페이지 링크에서 검색어를 전달하지 않으면 어떤 문제가 생기는가?
14. JSP를 WEB-INF/views에 두는 이유를 쓰시오.
15. 목록에서 page=-3, page=abc, page=999를 입력했을 때 초기 23건 기준 처리 결과를 쓰시오.

<toggle>
정답 및 해설 — 풀이 후 확인

1② 입력 검증과 화면 선택은 Controller의 역할이다. 2② Model 1은 화면·SQL·분기가 한 파일에 섞인다. 3① 동일 요청을 사용한다. 4③ (3-1)×5=10. 5② 올림하여 3. 6② 조건이 일치해야 한다. 7① View에서 SQL을 실행하면 MVC 위반이다. 8② PRG 패턴이다. 9② c:url 안의 c:param이 값을 URL 인코딩한다. 10① 요청 매핑 애너테이션이다.

11. Model=Post/PostDAO, View=list.jsp, Controller=BoardServlet. 12. 5페이지, OFFSET 20, 3건. 13. 다음 페이지에서 전체 목록으로 바뀌거나 검색 상태가 사라진다. 14. 외부 직접 접근을 막고 Controller가 전달한 데이터로 화면을 구성하기 위해서다. 15. 각각 1페이지, 1페이지, 5페이지로 보정한다.
</toggle>
