# 실행 설명서 — Week15 회원 주소록 (member-crud 1.1.0)

| 항목 | 내용 |
| --- | --- |
| 프로젝트 | 14주차 member-crud를 15주차에 보완한 완성본 |
| JDK / IDE | JDK 21 / Eclipse IDE for Enterprise Java and Web Developers 2025-09 |
| DB | MySQL 8.0.46, localhost:3306, 데이터베이스 javaapp14 |
| SQL 실행 순서 | ../database/01_setup.sql → 02_seed.sql → 03_more_seed.sql (이미 14주차에 실행했다면 03만) |
| 환경변수 | DB_USER(기본값 javaapp14), DB_PASSWORD (값은 이 문서에 적지 않음) |
| 실행 | Eclipse에서 MemberApplication → Run As → Java Application |
| 접속 URL | http://localhost:8080/members |
| 자동 테스트 | Run As → Maven test (H2 MySQL 호환 모드, 3개) |

## 15주차에 보완한 기능

| 결함 | 보완 내용 | 수정 파일 |
| --- | --- | --- |
| D01 검색 없음 | 이름·이메일 검색, 결과 없음 안내 | MemberDao, MemberService, MemberController, list.html |
| D02 페이징 없음 | 5명씩 표시, 총 인원·페이지, 이동 시 검색어 유지 | MemberPage, MemberDao, list.html |
| D03 CSRF 보호 없음 | Spring Security 추가, 토큰 없는 POST는 403 | pom.xml, WebSecurity |
| D04 화면 제목·가입일 | 회원 등록/회원 수정 제목 구분, 가입일 표시 | Member, MemberController, form.html, list.html |

## 남아 있는 제한사항

- 로그인과 사용자별 권한은 없다(수업용 개인 PC 실행).
- DB가 멈추면 기본 오류 화면이 보인다.
