> **최신 MySQL 완성 실습 / Final MySQL workbook:** [w10-mysql](w10-mysql/README.md)
>
> 9주차 화면을 이어 회원가입·로그인·회원 전체 목록/검색·학습 목록·대시보드를 구현합니다. 프로젝트명과 Context root는 w10입니다. `w10/`은 DB 없는 기본 예제, `learning-portal/`은 이전 로그인 전용 예제이므로 이번 완성 실습은 `w10-mysql/`을 사용하세요.

# 10주차 — Servlet과 Session

Windows 10 / Eclipse Enterprise 2025-09 / JDK 21 / Tomcat 10.1 / MySQL 8.0.46 / Workbench 8.0.

- docs/lecture.md: 요청한 6개 목차, 전체 예제 코드, 객관식 10·단답형 5문항과 해설.
- docs/workbook.md: MySQL 회원 인증 학습 포털을 파일별로 만드는 튜토리얼.
- w10: DB 없는 GET/POST·Parameter·Forward/Redirect·로그인 예제.
- learning-portal: MySQL 회원 인증으로 확장한 독립 실행 프로젝트.
- data/setup.sql / test-cases.csv: 초기 DB와 14개 검증 시나리오.
- docs/report-template.md: 학습자 제출 양식.

Eclipse: Import → Maven → Existing Maven Projects → 둘 중 프로젝트 폴더 선택 → Maven Update → Tomcat 10.1 지정 → Run on Server. Context root를 각각 w10 / learning-portal로 설정합니다.

기본 URL: http://localhost:8080/w10/login
워크북 URL: http://localhost:8080/learning-portal/login
교육 계정: student / Java1234!

워크북 DB 환경변수·SQL 실행은 docs/workbook.md를 먼저 확인합니다. SHA-256 단독 해시는 수업용입니다. 회원가입·게시물 CRUD는 이번 구현 범위에 포함되지 않습니다.

## JSP 기초 보충 학습

[jsp-foundations](jsp-foundations/README.md): Actions·내장 객체·Client Request·HTTP 상태 코드·Form Processing의 이론과 전체 코드 실습. 기존 Servlet 로그인과 별도의 독립 프로젝트이며 DB가 필요하지 않습니다. [학습 시작](jsp-foundations/docs/index.md).

## Student Downloads / 학생용 다운로드

[전체 프로젝트 ZIP과 바로 실행할 WAR 다운로드](downloads/README.md) · [학생 실행 안내](START_HERE_STUDENT.md)

기본 Servlet·Session 예제의 Eclipse 프로젝트명, Maven artifactId, WAR 이름과 Context root는 모두 `w10`입니다. 실행 주소는 http://localhost:8080/w10/login 입니다. 기존 프로젝트를 이미 가져온 경우 서버에서 기존 모듈을 제거한 뒤 새 w10 폴더를 Maven 프로젝트로 가져오세요.
