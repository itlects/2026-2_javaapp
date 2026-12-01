## 개발환경

| 항목 | 기준 |
|---|---|
| PC·IDE | Windows 10 · Eclipse Enterprise 2025-09 |
| Java·서버 | JDK 21 · Tomcat 10.1.x |
| DB·관리 도구 | MySQL Community Server 8.0.46 · MySQL Workbench 8 |
| 프로젝트 | Maven WAR · `member-crud` · UTF-8 |
| 라이브러리 | Servlet 6.0.0 · Connector/J 9.4.0 · JSTL API 3.0.0 / 구현 3.0.1 |

**접속 주소:** `http://localhost:8080/member-crud/members`  
Servers에서 확인한 실제 Context root가 다르면 `member-crud` 부분을 그 값으로 바꿉니다. `/members`만 입력하면 앱 경로가 빠집니다.

<table-of-contents />

## 1. 학습목표

**오늘의 핵심: 기존 회원 1명의 정보를 수정하고, 선택한 회원 1명을 삭제한다.**

### 10주차와 무엇이 다른가?

| 구분 | 10주차에서 학습 | 11주차에서 집중 학습 |
|---|---|---|
| 이미 익힌 기능 | 회원가입·로그인·회원 조회·검색 | 등록·조회·검색은 짧게 복습 |
| 새 핵심 | DAO로 DB 입출력 | **기존 회원 수정·선택한 회원 삭제** |
| 결과 확인 | 저장·출력된 값 확인 | **수정 전후 id 비교·삭제 후 0행 확인** |

이 워크북은 **별도 `member-crud` 프로젝트**입니다. 10주차의 `wb10`/`w10`/`learning-portal` 프로젝트에 코드를 섞지 않습니다. 10주차는 아이디·이름·반 중심이고, 11주차는 `id·name·email·phone` 구조입니다. `PortalDao`를 덮어쓰거나 10주차 DB에 이 SQL을 실행하지 마세요.

1. `id`로 수정할 회원을 조회하고 입력 폼에 기존 값을 표시한다.
2. `UPDATE ... WHERE id=?`로 해당 회원을 수정한다.
3. 삭제 확인 후 POST 요청으로 `DELETE ... WHERE id=?`를 실행한다.
4. 웹 화면과 MySQL 조회를 비교하여 수정·삭제 결과를 확인한다.

| 3시간 수업 흐름 | 시간 |
|---|---|
| 환경 확인·등록/조회 복습 | 20분 |
| 수정 대상 조회와 수정 구현 | 55분 |
| 삭제 확인과 삭제 구현 | 45분 |
| 오류·DB 결과 검증 | 35분 |
| 평가·정리 | 25분 |

## 2. 이론

### 2.1 이번 주에 볼 파일

| 파일 | 볼 내용 |
|---|---|
| `Member.java` | 회원 값 전달(DTO) |
| `MemberDao.java` | `findById`, `update`, `delete` |
| `MemberServlet.java` | `action=edit`, `save`, `delete` 요청 분기 |
| `form.jsp` | 기존 값 표시·회원 id 전달 |
| `list.jsp` | 수정 링크·삭제 POST 폼 |

**수정 흐름:** 목록의 수정 선택 → id로 1명 조회 → 기존 값 표시 → 저장 → 같은 id의 행 변경.  
**삭제 흐름:** 목록의 삭제 선택 → 확인창 → POST → id에 해당하는 행 삭제 → 목록 재조회.

### 2.2 SQL에서 꼭 확인할 두 가지

| 확인 | 수정 | 삭제 |
|---|---|---|
| 대상 지정 | `WHERE id=?` | `WHERE id=?` |
| 실행 메서드 | `executeUpdate()` | `executeUpdate()` |
| 결과 확인 | 수정 후 같은 id의 값 확인 | 삭제 후 같은 id가 0행인지 확인 |

`?`에는 `setString`, `setLong`으로 값을 넣습니다. `WHERE`가 없으면 여러 회원이 함께 변경·삭제될 수 있습니다.

### 2.3 화면 이동과 입력 검사

| 상황 | 처리 |
|---|---|
| 수정 폼 열기 | GET → 단건 SELECT → JSP로 forward |
| 저장·삭제 성공 | POST → DB 변경 → 목록으로 redirect |
| 잘못된 입력·중복 이메일 | 입력값을 유지하고 오류 안내 |
| 없는 회원 id | 404 응답 |

저장 후에는 결과 목록을 새 GET 요청으로 엽니다(PRG). 목록 새로고침이 같은 저장 POST를 다시 보내지 않도록 하기 위한 흐름입니다.

<toggle>
기초 복습 — DAO/DTO·JDBC·출력 처리

- Servlet: 요청 분기·검증·화면 선택.
- DAO: SQL 실행. Connection은 메서드 안에서 열고 try-with-resources로 닫기.
- DTO: 회원 값 전달. getter를 JSP의 `${member.name}` 등에 사용.
- SELECT는 `executeQuery()`, INSERT/UPDATE/DELETE는 `executeUpdate()`.
- JSP의 사용자 입력 출력에는 `c:out` 사용.
- email의 UNIQUE 제약으로 중복 저장 방지.
- POST 폼의 CSRF 토큰은 제공 코드대로 유지. 관리자 로그인 기능을 대신하지 않음.
</toggle>

## 3. 예제

**아래 코드는 핵심을 확인하는 발췌입니다. 파일 전체는 워크북의 ‘2단계. 전체 소스’에 있습니다.**

### 예제 1. 수정할 회원 한 명 조회

```java
// MemberServlet.doGet의 action=edit 처리
Member m = dao.findById(id(req));
if (m == null) {
    resp.sendError(404);
} else {
    form(req, resp, m);
}
```

확인할 점: 목록에서 선택한 회원의 id가 DAO로 전달됩니다. JSP에는 해당 회원의 기존 이름·이메일·전화번호가 표시되어야 합니다.

### 예제 2. 회원 수정

```java
String sql = "UPDATE members SET name=?, email=?, phone=? WHERE id=?";
try (Connection con = DB.open();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ps.setString(1, m.getName());
    ps.setString(2, m.getEmail());
    ps.setString(3, m.getPhone());
    ps.setLong(4, m.getId());
    return ps.executeUpdate();
}
```

확인할 점: 마지막 바인딩은 **수정할 회원의 id**입니다. 전화번호를 바꾼 뒤에도 id와 회원 수는 유지됩니다.

### 예제 3. 회원 삭제

```java
try (Connection con = DB.open();
     PreparedStatement ps = con.prepareStatement(
         "DELETE FROM members WHERE id=?")) {
    ps.setLong(1, id);
    return ps.executeUpdate();
}
```

확인할 점: 삭제할 회원의 id 하나만 전달합니다. JSP의 확인창에서 **취소하면 POST를 보내지 않고**, 확인하면 삭제 요청을 보냅니다.

## 4. 실습 및 과제

<mention url="https://app.notion.com/p/413b2e6bf80781609392c9282a4bccc6">워크북을 열어 화면과 코드를 보며 진행하세요.</mention>

| 순서 | 할 일 | 완료 기준 |
|---|---|---|
| 복습 | 박학생 등록·조회 | 실제 id 기록 |
| 핵심 1 | 전화번호 수정 | 같은 id, 전화만 변경 |
| 복습 | 이름·이메일 검색 | 검색/전체 보기 동작 |
| 핵심 2 | 삭제 취소 → 삭제 확인 | 취소 시 유지, 확인 후 0행 |
| 검증 | 중복 이메일·잘못된 id | 안내 또는 상태 코드 확인 |

**제출:** 프로젝트 ZIP과 결과보고서. 보고서에는 학번·성명, 수정 전/후 화면, 삭제 확인/후 화면, id 기준 SELECT 결과, 아래 결과표를 넣습니다. 제출 위치·마감은 교수자 공지를 따릅니다.

| 결과표 | 학생이 실제 결과로 기록 |
|---|---|
| 수정한 회원 id | |
| 수정 전 → 후 전화번호 | |
| 삭제 취소 후 해당 id의 행 수 | |
| 삭제 확인 후 해당 id의 행 수 | |

배점: 환경·구조 20, 수정 30, 삭제 30, 결과 검증·보고서 20. 디자인 변경은 선택 과제입니다.

## 5. 평가문제(객관식 및 단답형)

### 객관식

1. DAO의 주된 역할은? ① HTML 디자인 ② SQL 실행과 DB 접근 ③ 브라우저 쿠키 관리 ④ Tomcat 설치
2. SELECT 결과를 얻는 메서드는? ① executeQuery ② executeUpdate ③ sendRedirect ④ forward
3. SQL 인젝션 위험을 줄이는 방법은? ① 입력값을 SQL에 연결 ② 비밀번호를 JSP에 기록 ③ PreparedStatement 바인딩 ④ GET으로 삭제
4. DTO에 가장 적절한 내용은? ① HTML 전체 ② DB 관리자 비밀번호 ③ 서버 종료 코드 ④ 회원 id·이름·이메일
5. 회원 수정에서 WHERE id=?를 빠뜨리면? ① 수정이 자동 취소됨 ② 모든 행이 변경될 수 있음 ③ SELECT로 바뀜 ④ JSP가 생성됨
6. 저장 후 redirect하는 주된 목적은? ① DB 비밀번호 변경 ② SQL 문법 검사 ③ 새로고침 POST 재전송 완화 ④ JSP 컴파일 생략
7. 사용자 이름을 JSP에 안전하게 출력하는 태그는? ① c:out ② c:import ③ sql:update ④ jsp:include
8. Tomcat 10.1 Servlet의 import는? ① java.servlet ② javax.servlet ③ mysql.servlet ④ jakarta.servlet

### 단답형

9. Connection, PreparedStatement, ResultSet을 자동 종료하는 Java 문법을 쓰시오.
10. UPDATE와 DELETE 실행 결과로 반환되는 int의 의미를 쓰시오.
11. forward와 redirect의 요청 유지 여부 차이를 쓰시오.
12. 회원 삭제에 GET 대신 POST를 사용하는 이유를 쓰시오.
13. 같은 이메일을 동시에 등록할 때 중복을 최종적으로 방지하는 DB 제약조건을 쓰시오.

<toggle>
정답 및 해설 — 풀이 후 펼치기

1 ②(DAO는 DB 접근 담당), 2 ①(SELECT의 ResultSet 반환), 3 ③(값을 SQL 문법과 분리), 4 ④(데이터 전달 객체), 5 ②(조건 없는 UPDATE는 전체 대상), 6 ③(PRG), 7 ①(HTML 이스케이프), 8 ④(Jakarta API).

9 try-with-resources. 10 변경된 행 수. 11 forward는 같은 요청과 request 속성을 유지하고 서버 내부에서 이동하며, redirect는 브라우저의 새 요청이므로 request 속성은 유지되지 않는다. 12 조회용 GET에 변경 부작용을 두지 않고 우발적인 링크 접근에 의한 삭제를 피하기 위해서이다(POST만으로 보안이 완성되지는 않음). 13 UNIQUE 제약조건.
</toggle>

## 6. 학습요약

- 수정은 **단건 조회 → 기존 값 표시 → UPDATE** 순서다.
- 삭제는 **대상 id 확인 → 사용자 확인 → POST → DELETE** 순서다.
- `WHERE id=?`로 변경 대상을 한 명으로 제한한다.
- 웹 화면과 DB 조회를 함께 보고 성공 여부를 판단한다.

<toggle>
실행 오류가 있을 때만 펼치기

<table header-row="true">
<colgroup>
<col />
<col width="408" />
</colgroup>
<tr>
<td>
증상
</td>
<td>
확인 및 해결
</td>
</tr>
<tr>
<td>
404 /member-crud/members
</td>
<td>
앱이 서버에 추가되었는지, Context root와 @WebServlet 경로 확인
</td>
</tr>
<tr>
<td>
javax.servlet 관련 컴파일 오류
</td>
<td>
import를 jakarta.servlet로 통일, Tomcat 10.1 Runtime 확인
</td>
</tr>
<tr>
<td>
JRE 21 오류 / class version 오류
</td>
<td>
Eclipse 실행 JDK와 서버 Runtime JDK를 모두 21로 지정
</td>
</tr>
<tr>
<td>
Driver 클래스 없음
</td>
<td>
Maven Update, Deployment Assembly의 Maven Dependencies, WAR의 WEB-INF/lib 확인
</td>
</tr>
<tr>
<td>
Communications link failure
</td>
<td>
MySQL80 서비스, 3306 포트, db.url 확인
</td>
</tr>
<tr>
<td>
Access denied
</td>
<td>
[db.properties](http://db.properties)와 SQL 계정/비밀번호/호스트 확인
</td>
</tr>
<tr>
<td>
Public Key Retrieval is not allowed
</td>
<td>
로컬 실습 계정 연결 설정 확인. 로컬에서만 db.url 끝에 &allowPublicKeyRetrieval=true&sslMode=DISABLED를 추가하여 재배포할 수 있음. 외부 서버에서는 TLS 설정 사용
</td>
</tr>
<tr>
<td>
Table doesn't exist
</td>
<td>
javaapp\_week11 선택 및 01\_schema.sql 실행 확인
</td>
</tr>
<tr>
<td>
JSTL 태그를 못 찾음
</td>
<td>
jakarta.tags.core URI와 JSTL API/구현 두 의존성 확인
</td>
</tr>
<tr>
<td>
한글 깨짐
</td>
<td>
파일 UTF-8, JSP page 지시자, 요청 파라미터 읽기 전 setCharacterEncoding 확인
</td>
</tr>
<tr>
<td>
403
</td>
<td>
같은 브라우저에서 입력화면을 다시 열어 CSRF 토큰과 세션 재발급
</td>
</tr>
<tr>
<td>
409
</td>
<td>
중복 이메일을 고친 뒤 다시 저장
</td>
</tr>
<tr>
<td>
Maven 다운로드 실패
</td>
<td>
네트워크와 프록시 설정 확인 후 Maven Update. 이것은 Java 코드 오류와 구분
</td>
</tr>
</table>
</toggle>

## 자료와 프로젝트

<mention url="https://app.notion.com/p/413b2e6bf80781609392c9282a4bccc6">11주차 워크북 — 수정·삭제 따라 하기</mention>

- [GitHub Week11](https://github.com/itlects/2026-2_javaapp/tree/main/Week11)
- [Drive 자료 폴더](https://drive.google.com/drive/folders/1XAqkB-R_ZUeos06J5yQNNOZSAU2HqoI9)
- [프로젝트 ZIP](https://drive.google.com/file/d/10dXeDe3epESZrhC_rTzWPlIdEmixGNgu/view)
<toggle>
교수자 참고 — 기존 검증 범위

기존 기록상 Java 21 컴파일과 Tomcat 10.1.61 입력화면·입력검증 등 10개 검사는 통과했습니다. MySQL CRUD 전체와 Maven WAR 빌드, Windows/Eclipse 실행은 당시 환경 제한으로 미검증입니다. 아래 이미지는 **소스의 문구·필드·색상을 기준으로 만든 화면 구성 예시**이며 DB 실행 증거가 아닙니다. 실제 수업 결과는 Workbench 조회로 확인합니다.
</toggle>


<page url="https://app.notion.com/p/413b2e6bf80781609392c9282a4bccc6">
11주차 워크북 — 교육센터 회원관리 CRUD 웹 구축
</page>