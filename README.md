# 2026-2_javaapp
2026-2.자바응용(java application) 동원대학교

## 기말고사 제공 프로젝트

**[FinalExam/JavaFinal](FinalExam/README.md)** — 기말고사용 학생 제공 프로젝트 (교육센터 회원관리 CRUD). [JavaFinal.zip 내려받기](FinalExam/JavaFinal.zip)

## 10주차 워크북 — MySQL 학습 포털

**[워크북 예제 프로젝트 열기 → Week10/w10-mysql](Week10/w10-mysql/README.md)**

회원가입 · 로그인/로그아웃 · 학습 목록 · 회원 전체 목록/검색 · 개인 학습 대시보드를 구현하는 Maven WAR 프로젝트입니다.

| 자료 | 위치 |
| --- | --- |
| 워크북 프로젝트 (pom.xml 포함) | [Week10/w10-mysql](Week10/w10-mysql) |
| DB 준비 SQL | [data/setup.sql](Week10/w10-mysql/data/setup.sql) |
| Java 소스 | [src/main/java/edu/week10](Week10/w10-mysql/src/main/java/edu/week10) |
| JSP 화면 · CSS · web.xml | [src/main/webapp](Week10/w10-mysql/src/main/webapp) |
| 10주차 전체 예제 구분과 실행 순서 | [Week10/README.md](Week10/README.md) |
| 최신 한글 워크북 | [Notion 한글](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611) |
| English workbook | [Notion English](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8) |

**다운로드:** 저장소 상단 **Code → Download ZIP** 또는 [전체 저장소 ZIP](https://github.com/itlects/2026-2_javaapp/archive/refs/heads/main.zip)을 받습니다. 압축을 풀고 Eclipse에서 **File → Import → Maven → Existing Maven Projects → Week10/w10-mysql**을 선택합니다. 프로젝트를 직접 만드는 학생은 한글 워크북의 단계 1부터 진행합니다.

폴더명은 `w10-mysql`, 현재 POM의 프로젝트명/artifactId는 `w10_wb`입니다. Eclipse Context root/Modules Path는 `/w10_wb`로 설정합니다. 빌드 결과 `target/w10.war`를 외부 Tomcat에 배포하면 기본 URL은 `/w10`입니다.

DB 없는 기본 예제 `Week10/w10` 및 이전 로그인 예제 `Week10/learning-portal`과 구분하세요.

**English:** The complete workbook is in **Week10/w10-mysql**, not Week10/w10. Download the repository ZIP and import the folder containing its pom.xml. See its README for setup, database credentials, registration and deployment.
