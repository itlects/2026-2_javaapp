# Week15 — 보강주간: 14주차 회원 주소록 보완·완성

15주차는 14주차 Spring + MySQL 회원 주소록(member-crud)을 이어받아 미완성 기능을 보완하고 다른 PC에서 다시 실행되는 상태로 완성한다.

- member-crud-start/: 14주차 member-crud 그대로(출발점, 1.0.0)
- member-crud-complete/: 15주차 보완 완성본(1.1.0) — 검색·페이징, CSRF 보호, 등록/수정 제목·가입일, 실행 설명서
- database/: 01_setup.sql, 02_seed.sql(14주차와 동일), 03_more_seed.sql(페이징 확인용 5명 추가)
- data/: defects.csv(D01~D04), test-cases.csv(T01~T17), submission-checklist.md
- assets/: 보완 전·후 화면 캡처
- docs/workbook.md: 단계별 보완 튜토리얼(노션 워크북과 같은 내용, 순서: CSRF → 검색·페이징 → 화면)
- example1-jsp-board/: 강의 예제 1 실습용 JSP/Servlet 게시판(12주차 mvc-board 기반, board-start·board-complete·database)
- steps/step3~step5: 워크북 3~5단계 직후 스냅샷(단계마다 Maven test 통과)

내려받기(Google Drive 15주차 폴더, 프로젝트 + database + data):
- 출발점 Week15_member-crud-start.zip: https://drive.google.com/file/d/1E0thxIdbfJ1Od4oQDvWyWykuR9Ysl_g0/view
- 완성본 Week15_member-crud-complete.zip: https://drive.google.com/file/d/1iW-vOFK-ZvY6Auktordfd2qDzX59D-w6/view
- 예제 1 Week15_example1_jsp-board.zip: https://drive.google.com/file/d/1c9GEijVtKOCayUgJltU2Q1KhdXnEvhI7/view

압축을 풀고 member-crud-start를 Eclipse에서 Existing Maven Projects로 가져온다.

실행: (14주차 DB가 없다면 01·02 실행) → 03_more_seed.sql → 환경변수 DB_PASSWORD 설정 → MemberApplication 실행 → http://localhost:8080/members.

테스트: start 2개, step3 2개, step4·step5·complete 3개 Maven test 통과(H2 MySQL 호환 모드). 실제 MySQL 결과는 data/test-cases.csv에 기록한다. (T04는 "example"로 검색해 7명이 나올 때 다음 페이지로 이동해 확인한다.)

강의 자료(Google Drive):
- 강의 PPT/PDF: 강의자료-노트2/한국어2·eng2 폴더의 w15-lecture_project-completion_jsp-spring_v3, _eng_v3
- 나레이션·영상 소개문: 강의-나레이션 폴더의 w15_narration_ko_v3.md, w15_narration_en_v3.md, w15-영상내용.txt
- 복습문제: Week15_Project_Completion 폴더의 w15_복습문제.docx
