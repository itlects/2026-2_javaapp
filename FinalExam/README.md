# 2026-2 JAVA응용 기말고사 — 제공 프로젝트 (JavaFinal)

교육센터 회원관리(CRUD) 기말고사용 **학생 제공 프로젝트**입니다. 완성 코드는 포함되어 있지 않습니다.

| 자료 | 위치 |
| --- | --- |
| 제공 프로젝트 압축 파일 | [JavaFinal.zip](JavaFinal.zip) |
| 제공 프로젝트 폴더 | [JavaFinal](JavaFinal) |
| 결과 제출 (Google 폼) | https://forms.gle/CNmJvo2ku2aEJygL7 |

## 준비 순서

1. `JavaFinal.zip`을 내려받아 영문·공백 없는 경로(예: `C:\javaexam\JavaFinal`)에 압축 해제합니다.
2. Eclipse: **File → Import → Maven → Existing Maven Projects** → `JavaFinal` 폴더 선택 → Finish
3. 프로젝트 우클릭 → **Maven → Update Project** (Alt+F5)
4. **Properties → Targeted Runtimes**에서 Apache Tomcat v10.1 선택
5. Problems 창에서 **Errors 0**을 확인합니다.
6. MySQL 계정은 `root / 1234`를 사용합니다(설치 때 root 비밀번호를 1234로 지정). `db.properties`에 이미 들어 있습니다.
7. 이후 시험지의 지시문을 따라 진행합니다.

> `pom.xml`에 JSP API(`jakarta.servlet.jsp-api`, provided)가 포함되어 있어, 처음 가져왔을 때 JSP 파일에
> `JspException / PageContext cannot be resolved` 오류가 나지 않습니다.
