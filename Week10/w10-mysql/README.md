# w10_wb — MySQL 학습 포털 워크북 / Workbook

**현재 워크북 예제의 소스 폴더입니다.** 파일을 직접 작성하는 방법과 완성 프로젝트 Import 방법을 모두 제공합니다.

| 항목 / Item | 값 / Value |
| --- | --- |
| Repository directory | Week10/w10-mysql |
| Eclipse project / Maven artifactId | w10_wb |
| Packaging | WAR |
| Eclipse Context root / Modules Path | /w10_wb |
| Build output | target/w10.war |
| External Tomcat context | /w10 |
| Environment | Windows 10, JDK 21, Eclipse Enterprise 2025-09, Tomcat 10.1, MySQL 8.0.46, Workbench 8 |

## 구현 기능 / Features

- 회원가입 및 PBKDF2 비밀번호 저장 / Registration and server-side password hashing.
- 로그인·Session·POST 로그아웃 / Authentication, session and logout.
- DB 학습 목록 / Shared learning-item list.
- 검색어가 없으면 전체 회원, 있으면 ID·이름·반 검색 / All members or substring search.
- 검색 대상과 분리된 로그인 회원의 개인 학습 현황 / Personal progress for the authenticated member.
- GET/POST·Parameter·Forward/Redirect 실험 / Request-flow exercises.

## 학생 다운로드와 Import / Download and import

저장소 상단 **Code → Download ZIP**을 선택하거나 [전체 저장소 ZIP](https://github.com/itlects/2026-2_javaapp/archive/refs/heads/main.zip)을 받습니다. 압축을 풀고 Eclipse에서 **File → Import → Maven → Existing Maven Projects**를 선택한 뒤 **Week10/w10-mysql** 폴더를 지정합니다. pom.xml이 목록에 보여야 합니다. Finish → Maven Update를 실행합니다.

Download the repository ZIP, extract it, and import **Week10/w10-mysql** as an existing Maven project. This folder contains pom.xml; its folder name does not need to equal its artifactId.

## 실행 순서 / Run order

1. Workbench에서 관리자 계정으로 [data/setup.sql](data/setup.sql)을 실행합니다. 새 DB는 회원 0명·학습 항목 3개입니다.
2. JDK·Compiler·Facet·Tomcat JRE를 21로 설정하고, Context root와 Modules Path를 /w10_wb로 지정합니다.
3. Tomcat launch configuration → Environment에 아래 변수를 **이름 / 값으로 구분하여** 등록합니다.
4. Tomcat을 재시작하고 http://localhost:8080/w10_wb/signup 에 접속하여 회원가입을 먼저 합니다.
5. 직접 가입한 계정으로 로그인합니다. 예: student / Java1234!. 같은 비밀번호를 확인란에도 입력합니다.
6. /items, /dashboard 및 회원 검색을 확인합니다. 새 회원은 완료 0·학습 중 0·미시작 3입니다.
7. 로그아웃 후 보호 페이지 접근이 로그인으로 이동하는지 확인합니다.

| Environment variable name | Value |
| --- | --- |
| W10_DB_URL | jdbc:mysql://localhost:3306/javaapp_week10_portal?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul&characterEncoding=UTF-8 |
| W10_DB_USER | week10_app |
| W10_DB_PASSWORD | 1234 |

`week10_app / 1234`는 로컬 수업용 MySQL 접속 계정입니다. 웹 로그인 계정과 다릅니다. 기존 계정 비밀번호가 다르면 관리자 권한으로 ALTER USER를 실행하고 실제 설정과 맞춥니다. SELECT/INSERT 권한 오류는 setup.sql의 GRANT 구문을 관리자 계정으로 실행하여 확인합니다.

**English:** Run setup.sql as a database administrator; configure the three environment variables for Tomcat, restart it, and register website members through /signup before login. The DB account is not a website login. No member password hashes are inserted by the setup script.

## WAR 생성과 외부 실행 / External deployment

```shell
mvn clean package
```

Java 21과 Maven이 필요합니다. target/w10.war를 외부 Tomcat의 webapps/w10.war로 복사하고 Tomcat을 실행합니다. 기본 주소는 **http://localhost:8080/w10/**입니다. Eclipse의 /w10_wb 경로와 구분하세요. 이 프로젝트는 Tomcat에서 실행하는 WAR입니다.

## 자료와 소스 / Materials

- [최신 한글 노션 워크북](https://app.notion.com/p/413b2e6bf80781179326cb7a2fd35611)
- [Current English Notion workbook](https://app.notion.com/p/427b2e6bf807810fb566f53a2b83a6c8)
- [한글 설명](docs/workbook-ko.md) / [English guide](docs/workbook-en.md)
- [Java classes](src/main/java/edu/week10) / [JSP, CSS, web.xml](src/main/webapp)
- [SQL setup](data/setup.sql) / [Observation exercise](data/observe.sql)
- [실행 화면 / Screens](docs/screens)
- [기존 등록 중심 실행 검증 / Previous runtime verification](docs/verification-signup.json)

이번 동기화에서 노션의 23개 완성 소스 파일을 대조했으며, Enumeration import를 수정한 Java 소스 13개를 Java 21로 컴파일했습니다. Windows/Eclipse GUI와 전체 Maven 빌드는 이번 동기화에서 재실행하지 않았습니다.

The UI uses Korean strings in both language versions for UTF-8 practice. Week10/w10 is the separate basic no-database example; learning-portal is the earlier login-only example.
