# mvc-examples — 12주차 강의 예제 실습 프로젝트

노션 강의자료 「3. 예제」의 코드를 직접 실행해 결과를 확인하는 프로젝트입니다. 워크북의 완성 프로젝트(mvc-board)로 넘어가기 전에 예제별로 실행해 봅니다.

## 직접 만들기 (노션 강의자료 순서)
노션 강의자료 3절은 이 프로젝트를 처음부터 만드는 순서로 되어 있습니다. 예제 1에서 프로젝트 생성 → 설정 → 예제 코드 생성 → 실행 → 원리를, 예제 2~6에서는 예제 코드 생성 → 실행 → 원리를 따라 하면 이 폴더와 같은 프로젝트가 됩니다(index.jsp만 완성본에 추가된 시작 화면). 이 폴더는 직접 만든 코드와 비교할 완성본입니다.

## 완성본 바로 실행하기
1. `database/01_schema.sql`, `02_seed.sql`을 실행해 둡니다(워크북 2단계와 같은 DB `javaapp12`).
2. `src/main/resources/db.properties`의 비밀번호를 본인 로컬 값으로 바꿉니다.
3. Eclipse → File → Import → Maven → Existing Maven Projects → `mvc-examples` 폴더 → Finish → Maven → Update Project.
4. Run As → Run on Server → Tomcat 10.1. 시작 화면: http://localhost:8080/mvc-examples/

mvc-board와 같은 Tomcat에 함께 올려도 됩니다(컨텍스트 경로가 다름).

## 예제와 파일

| 예제 | 강의자료 | 실행 방법 | 파일 |
|---|---|---|---|
| 1. Model 1 → MVC | 3.2 | `/ex1/model1.jsp?keyword=MVC`, `/ex1/mvc?keyword=MVC` | `webapp/ex1/model1.jsp` / `ex1/Ex1ListServlet`, `ex1/Ex1PostDAO`, `views/ex1/list.jsp` |
| 2. DB에서 2페이지 조회 | 3.3 | Workbench에서 `sql/ex2_page2.sql` 실행 | `sql/ex2_page2.sql` |
| 3. Page와 PostDAO | 2.5 | `PageDemo`, `DaoDemo` 우클릭 → Run As → Java Application | `ex3/PageDemo`, `ex3/DaoDemo`, `common/Page`, `common/PostDAO` |
| 4. Controller → View | 3.4 | `/ex4/list?keyword=MVC&page=2` | `ex4/Ex4ListServlet`, `views/ex4/list.jsp` |
| 5. 페이지 링크 | 3.5 | `/ex5/list?keyword=MVC&page=1` → 번호 2 클릭 | `ex5/Ex5ListServlet`, `views/ex5/list.jsp` |
| 6. 목록과 상세 | 3.6 | `/ex6/board?keyword=MVC&page=2` → 13번 → 목록으로 | `ex6/Ex6BoardServlet`, `views/ex6/list.jsp`, `views/ex6/detail.jsp` |

`common` 패키지의 `DB`, `Post`, `Page`, `PostDAO`는 mvc-board와 같은 코드입니다.
`ex1/model1.jsp`는 Model 1의 문제를 보여 주는 나쁜 예입니다. 검색어 없이 열면 `%null%`로 검색되어 0건이 나옵니다.
실행 결과 화면은 `../assets/screens/ex*.png`에 있습니다.
