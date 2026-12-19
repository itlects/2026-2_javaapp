# Week15 — 보강주간: 14주차 회원 주소록 보완·완성

15주차는 14주차 Spring + MySQL 회원 주소록(member-crud)을 이어받아 미완성 기능을 보완하고 다른 PC에서 다시 실행되는 상태로 완성한다.

- member-crud-start/: 14주차 member-crud 그대로(출발점, 1.0.0)
- member-crud-complete/: 15주차 보완 완성본(1.1.0) — 검색·페이징, CSRF 보호, 등록/수정 제목·가입일, 실행 설명서
- database/: 01_setup.sql, 02_seed.sql(14주차와 동일), 03_more_seed.sql(페이징 확인용 5명 추가)
- data/: defects.csv(D01~D04), test-cases.csv(T01~T17), submission-checklist.md
- assets/: 보완 전·후 화면 캡처
- docs/workbook.md: 단계별 보완 튜토리얼(노션 워크북과 같은 내용)

내려받기: 저장소 ZIP https://github.com/itlects/2026-2_javaapp/archive/refs/heads/main.zip → 압축을 풀고 Week15/member-crud-start를 Eclipse에서 Existing Maven Projects로 가져온다.

실행: (14주차 DB가 없다면 01·02 실행) → 03_more_seed.sql → 환경변수 DB_PASSWORD 설정 → MemberApplication 실행 → http://localhost:8080/members.

테스트: start 2개, complete 3개 Maven test 통과(H2 MySQL 호환 모드). 실제 MySQL 결과는 data/test-cases.csv에 기록한다.
