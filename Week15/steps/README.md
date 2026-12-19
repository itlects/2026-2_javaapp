# 단계별 스냅샷

워크북 3~5단계를 마친 직후의 프로젝트 상태입니다. 단계 중간에 막히면 같은 단계 폴더의 파일과 비교하세요.

| 폴더 | 워크북 단계 | 보완 내용 | Maven test |
| --- | --- | --- | --- |
| member-crud-start | 1~2단계 | 14주차 그대로 | 2개 통과 |
| steps/step3 | 3단계 — CSRF 보호 (D03, P1) | Security 추가, 테스트 POST에 `.with(csrf())` | 2개 통과 |
| steps/step4 | 4단계 — 검색·페이징 (D01·D02, P2) | MemberPage, search·count, `q`·`page` | 3개 통과 |
| steps/step5 | 5단계 — 화면 (D04, P3) | heading, 가입일 | 3개 통과 |
| member-crud-complete | 6~8단계 | 최종 테스트·README | 3개 통과 |

step5의 main 소스는 member-crud-complete와 같습니다.
