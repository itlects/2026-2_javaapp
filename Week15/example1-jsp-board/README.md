# 예제 1 — JSP/Servlet 입력 검증 보완 (12주차 공지 게시판 기반)

강의 15주차 학습자료의 **예제 1 - JSP/Servlet의 제목 검증 보완**을 직접 실습하는 프로젝트입니다.
12주차 MVC 게시판(mvc-board)을 그대로 사용하며, 서버 입력 검증만 빼 둔 출발 프로젝트와 완성 프로젝트를 함께 제공합니다.

| 폴더 | 내용 |
| --- | --- |
| board-start | 출발 프로젝트 — `BoardServlet.doPost`에 서버 검증이 없고, `form.jsp`가 오류 문장과 입력값을 다시 보여 주지 않음 |
| board-complete | 완성 프로젝트 — 12주차 mvc-board와 같음(정답 비교용) |
| database | 01_schema.sql(DB·테이블·계정), 02_seed.sql(공지 23건, 빈 테이블에 1회) |

## 실행 순서

1. MySQL Workbench(root)에서 `database/01_schema.sql` → `02_seed.sql`을 실행합니다. 12주차에 이미 실행했다면 건너뜁니다.
2. Eclipse에서 File → Import → Maven → Existing Maven Projects로 `board-start`를 가져옵니다(완성본 비교 시 `board-complete`도).
3. `src/main/resources/db.properties`의 `password`를 01_schema.sql에서 정한 javaapp12 계정 암호와 같게 맞춥니다(기본값 CHANGE_ME_LOCAL).
4. 프로젝트 우클릭 → Run As → Run on Server → Tomcat 10.1을 선택하고 http://localhost:8080/board-start/board 를 엽니다.

## 실습

1. 보완 전 확인: 공지 등록 화면에서 제목에 공백만 넣고 등록하면 빈 제목 글이 저장됩니다. 개발자 도구(F12)로 maxlength를 지우고 101자를 넣으면 500 오류가 납니다.
2. 강의 자료 예제 1의 코드대로 `BoardServlet.doPost`의 `// TODO(예제 1)` 자리에 검증 코드를 넣고, `form.jsp`에 오류 문장과 입력값 표시를 추가합니다.
3. 다시 실행해 확인합니다.

| 입력 | 보완 전(board-start) | 보완 후(board-complete) |
| --- | --- | --- |
| 제목 공백 | 302, 빈 제목 글 저장 | 400, 오류 문장 표시, DB 행 수 그대로 |
| 제목 101자 | 500(DB 오류) | 400, 오류 문장 표시 |
| 제목 100자 | 저장 | 저장 |
| 오류 후 화면 | 입력값 사라짐 | 작성자·본문 입력값 유지 |

검증: Java 21, Maven 3.9, Tomcat 10.1.48에서 두 프로젝트를 WAR로 배포해 위 표의 결과를 확인했습니다(MySQL 호환 DB).
