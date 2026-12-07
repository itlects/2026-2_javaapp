# 2026-2 JAVA응용 기말고사 — 제공 프로젝트 (JavaFinal)

교육센터 회원관리(CRUD) 기말고사용 **학생 제공 프로젝트**입니다. 프로그램 전체 코드가 들어 있고, 시험 문항의 빈칸은 `/* ▶ 2.3 ① */`처럼 비어 있습니다. 「직접 작성」 주석 자리(2.3 ④, 2.4 ④, 3.5 ④)에는 코드를 직접 작성합니다.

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
5. 빈칸을 채우기 전이라 컴파일 오류가 보이는 것은 정상입니다.
6. MySQL 계정은 `root / 1234`를 사용합니다(설치 때 root 비밀번호를 1234로 지정). `db.properties`에 이미 들어 있습니다.
7. 이후 시험지의 지시문을 따라 빈칸을 채웁니다. 남은 빈칸은 Eclipse에서 Ctrl+H → File Search에 `▶`를 입력해 찾을 수 있습니다.

> `pom.xml`에 JSP API(`jakarta.servlet.jsp-api`, provided)가 포함되어 있어, 처음 가져왔을 때 JSP 파일에
> `JspException / PageContext cannot be resolved` 오류가 나지 않습니다.
