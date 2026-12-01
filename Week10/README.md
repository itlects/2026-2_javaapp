# 10주차 — Servlet / Session / MySQL 워크북

## 이번 실습에 사용할 프로젝트

**[w10-mysql — 현재 MySQL 워크북 예제](w10-mysql/README.md)**

| 폴더 | 구현 범위 | 선택 기준 |
| --- | --- | --- |
| [w10-mysql](w10-mysql) | 회원가입·로그인·로그아웃·학습 목록·회원 목록/검색·개인 대시보드 | **현재 워크북 실습** |
| [w10](w10) | DB 없는 Servlet·Session·GET/POST·Forward/Redirect | 기본 이론 예제 |
| [learning-portal](learning-portal) | 이전 MySQL 로그인 중심 예제 | 이전 자료 |
| [jsp-foundations](jsp-foundations/README.md) | JSP Actions·내장 객체·요청·상태 코드·폼 처리 | 보충 학습 |

이전 docs/workbook.md 및 learning-portal은 과거 예제입니다. **현재 회원가입과 회원 검색 실습은 w10-mysql과 아래 최신 노션 워크북을 사용하세요.** 현재 비밀번호 저장은 PBKDF2 방식이며 회원은 웹 폼에서 생성합니다.

- [최신 한글 워크북 — Eclipse 화면·전체 코드·단계별 확인](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)
- [Current English workbook](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
- [저장된 한글 설명](w10-mysql/docs/workbook-ko.md) / [English guide](w10-mysql/docs/workbook-en.md)
- [기존 실행 검증 기록](w10-mysql/docs/verification-signup.json)

## 준비와 실행

Windows 10 / Eclipse Enterprise 2025-09 / JDK 21 / Tomcat 10.1 / MySQL 8.0.46 / Workbench 8.

1. 저장소의 Code → Download ZIP을 받아 압축을 풉니다.
2. Workbench에서 관리자 계정으로 [w10-mysql/data/setup.sql](w10-mysql/data/setup.sql)을 실행합니다.
3. Eclipse → File → Import → Maven → Existing Maven Projects → **Week10/w10-mysql/pom.xml**을 선택합니다.
4. Maven Update 후 Java Build Path·Compiler·Project Facets·Tomcat 실행 JRE를 Java 21로 맞춥니다.
5. Context root와 Tomcat Modules Path를 **/w10_wb**로 설정합니다. DB 환경변수 3개를 Tomcat launch configuration → Environment에 등록합니다.
6. Tomcat에 프로젝트를 추가하고 시작합니다. **http://localhost:8080/w10_wb/signup**에서 회원가입을 먼저 합니다.
7. 가입한 계정으로 로그인하고 학습 목록·회원 검색·대시보드·로그아웃을 확인합니다.

DB 계정은 `week10_app / 1234`입니다. 웹 로그인용 계정이 아닙니다. 웹 계정 `student / Java1234!` 등은 직접 회원가입한 뒤 사용합니다. 신규 DB에는 회원이 없습니다.

POM의 프로젝트명/artifactId는 `w10_wb`이고, 폴더명은 `w10-mysql`입니다. `mvn clean package`는 `target/w10.war`를 생성합니다. 외부 Tomcat의 webapps/w10.war로 배포할 때는 **http://localhost:8080/w10/**로 접속합니다. BUILD SUCCESS는 서버 시작을 의미하지 않습니다.

**English:** Use **w10-mysql** for the current complete workbook. Import that folder as an existing Maven project. Configure Java 21, database environment variables and the Eclipse module path /w10_wb. Register website members through the sign-up form before login. External deployment of w10.war uses /w10.
