# 검증 기록 — 2026-12-20

- 환경: Linux, OpenJDK 21.0.13, Maven 3.9.11, Spring Boot 3.5.7.
- member-crud-start: MemberFlowTest 2개, 실패 0, 오류 0 (14주차와 동일).
- member-crud-complete: MemberFlowTest 3개, 실패 0, 오류 0.
- 검증 범위(complete): 등록·수정·삭제와 등록/수정 제목, CSRF 토큰 렌더링, 토큰 없는 POST 403, 검색(이름·이메일), 5명 단위 페이지와 q 유지, 검색 결과 없음 안내, % 검색어, page=-1·abc 400, 빈 값·형식 오류, 중복 이메일, 스크립트 이스케이프, 없는 id 404, GET 삭제 405.
- DB 자동 검증은 H2의 MySQL 호환 모드이며 MySQL 8.0.46 실서버 실행을 대체하지 않는다. Windows 10 / Eclipse 2025-09 / MySQL 8.0.46 결과는 data/test-cases.csv에 기록한다.
