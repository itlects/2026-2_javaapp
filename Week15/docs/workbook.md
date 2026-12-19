# 워크북 — 14주차 회원 주소록 보완·완성 (Week15)

<callout icon="📦" color="blue_bg">
15주차는 새 프로젝트를 만들지 않습니다. <b>14주차에 만든 회원 주소록(member-crud)을 그대로 이어받아</b> 부족한 기능을 보완하고 완성합니다.
</callout>

# 학습목표

이 워크북을 마치면 다음을 할 수 있습니다.

1. 14주차 member-crud를 실행해 미완성 기능(D01~D04)을 재현하고, 우선순위(P1~P3)와 함께 <code>defects.csv</code>에 기록할 수 있다.
2. Spring Security를 추가해 로그인 없이 CSRF 보호만 적용하고, 토큰 없는 POST가 403으로 거부되는 것을 확인할 수 있다.
3. <code>LOCATE(?)</code>와 <code>LIMIT ? OFFSET ?</code> 바인딩으로 이름·이메일 검색과 5명 단위 페이징을 구현하고, 페이지를 옮겨도 검색어를 유지할 수 있다.
4. Controller가 넘기는 Model 값(<code>heading</code>)으로 하나의 폼 템플릿에서 등록·수정 화면 제목을 구분할 수 있다.
5. 자동 테스트(H2)와 직접 실행 검증(MySQL, T01~T17)으로 수정 결과를 확인하고, 실행 설명서와 함께 다른 PC에서 재실행되는 프로젝트를 제출할 수 있다.

<toggle heading="h1">
학습 프로젝트 구조

<table header-row="true">
<colgroup>
<col width="177" />
<col width="289" />
<col width="245" />
</colgroup>
<tr>
<td>
폴더 (GitHub Week15)
</td>
<td>
내용
</td>
<td>
용도
</td>
</tr>
<tr>
<td>
member-crud-start
</td>
<td>
  • 14주차 member-crud  (ver 1.0.0)
</td>
<td>
<b>  • start project<br />  • </b>프로젝트를 가져와(import project) 아래 단계대로 고칩니다
</td>
</tr>
<tr>
<td>
member-crud-complete
</td>
<td>
  • 15주차 보완 완성본 (버전 1.1.0)
</td>
<td>
  • 정답 확인용
</td>
</tr>
<tr>
<td>
database
</td>
<td>
  • 01\_setup.sql, 02\_seed.sql(14주차와 동일), <br />  • 03\_more\_seed.sql(5명 추가)
</td>
<td>
  • DB 준비
</td>
</tr>
<tr>
<td>
data
</td>
<td>
  • defects.csv, <br />  • test-cases.csv,<br />  • submission-checklist.md
</td>
<td>
  • 결함 기록 <br />  • 검증 기록 <br />  • 제출 점검 사항
</td>
</tr>
</table>

<ul>
<li>
내려받기 (Google Drive 15주차 폴더):
</li>
<li>
start project: [Week15\_member-crud-start.zip](https://drive.google.com/file/d/1E0thxIdbfJ1Od4oQDvWyWykuR9Ysl_g0/view?usp=drivesdk)
</li>
<li>
complete project: [Week15\_member-crud-complete.zip](https://drive.google.com/file/d/1iW-vOFK-ZvY6Auktordfd2qDzX59D-w6/view?usp=drivesdk)
</li>
<li>
두 ZIP 모두 프로젝트와 database·data 폴더를 함께 담고 있습니다.
</li>
<li>
폴더 구성은 [GitHub Week15](https://github.com/itlects/2026-2_javaapp/tree/main/Week15)에서 바로 볼 수 있습니다.
</li>
</ul>
</toggle>

<toggle heading="h1">
보완 전후 화면

<toggle heading="h2">
보완 전 :  14주차 그대로

![보완 전 회원 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week15/assets/w15_before_list.png)

검색 입력란이 없고, 회원 7명이 한 화면에 모두 나옵니다. 총 인원과 가입일도 보이지 않습니다.
</toggle>

<toggle heading="h2">
보완 후:  15주차 완성본

![보완 후 회원 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week15/assets/w15_after_list.png)

<ul>
<li>
이름·이메일 검색, 총 인원과 페이지, 가입일, 5명씩 나누어 보기와 다음 링크가 생겼습니다.
</li>
<li>
아래는 "자바"로 검색한 결과입니다.
</li>
</ul>

!["자바" 검색 결과](../assets/w15_after_search.png)

검색 결과
</toggle>

<toggle heading="h2">
개발환경 및 실행 기준

<table header-row="true">
<colgroup>
<col />
<col width="571" />
</colgroup>
<tr>
<td>
항목
</td>
<td>
수업 기준
</td>
</tr>
<tr>
<td>
운영체제
</td>
<td>
  • Windows 10, UTF-8 파일 인코딩
</td>
</tr>
<tr>
<td>
Java
</td>
<td>
  • JDK 21, Eclipse Installed JREs와 프로젝트 Compiler 모두 21
</td>
</tr>
<tr>
<td>
IDE
</td>
<td>
  • Eclipse IDE for Enterprise Java and Web Developers 2025-09
</td>
</tr>
<tr>
<td>
DB
</td>
<td>
  • MySQL Community Server 8.0.46, <br />  • localhost:3306, <br />  • 데이터베이스 javaapp14 (14주차와 같음)
</td>
</tr>
<tr>
<td>
DB 도구
</td>
<td>
  • MySQL Workbench 8.0
</td>
</tr>
<tr>
<td>
프로젝트
</td>
<td>
  • Spring Boot 3.5.7, Spring MVC, <br />  • Thymeleaf, JDBC, Validation <br />  • 15주차 프로젝트에서는 Security 추가함
</td>
</tr>
<tr>
<td>
실행
</td>
<td>
  • Java Application으로 실행 <br />  • 내장된 Tomcat를 사용해서 실행함 <br />  • 실행 주소:  127.0.0.1:8080
</td>
</tr>
<tr>
<td>
빌드
</td>
<td>
  • Eclipse 내장 Maven <br />  • Security 의존성을 처음 받을 때 인터넷 필요
</td>
</tr>
</table>

<ul>
<li>
14주차 DB(javaapp14)와 계정을 그대로 사용합니다.
</li>
<li>
기존 Tomcat이 8080을 쓰고 있으면 먼저 중지합니다.
</li>
</ul>
</toggle>

<toggle heading="h2">
보완 전후 비교

| 기능 | 보완 전 (14주차 그대로) | 보완 후 (15주차 완성) | 결함 |
| --- | --- | --- | --- |
| CSRF 보호 | 토큰 없이 보낸 POST도 저장·삭제됨 | Spring Security 적용, 폼에 토큰 자동 포함, 토큰 없는 POST는 403 | D03 |
| 검색 | 검색 입력란이 없음 | 이름·이메일 검색, 결과가 없으면 "검색 결과가 없습니다." | D01 |
| 목록·페이징 | 모든 회원이 한 화면에 표시, 총 인원 없음 | 5명씩 표시, "총 N명 · 현재 / 전체 페이지", 이전·다음 이동 시 검색어(q) 유지 | D02 |
| 화면 | 등록·수정 모두 제목이 "회원 입력", 가입일 없음 | "회원 등록"/"회원 수정" 구분, 목록에 가입일 표시 | D04 |
| 이미 완성된 부분 | 입력 검증, 중복 이메일 안내, 없는 번호 404, POST 삭제·확인창, PRG, th:text 출력 | 그대로 유지하고 회귀 테스트로 확인 | — |
</toggle>
</toggle>

# 단계별 실습하기

<callout icon="▶️" color="green_bg">
<b>각 단계는 끝나면 바로 실행됩니다.</b> 한 단계의 파일을 <b>모두</b> 고친 뒤 ① <code>MemberApplication</code> → Run As → Java Application으로 실행해 "확인" 항목을 보고, ② 프로젝트 우클릭 → Run As → Maven test로 테스트 통과를 확인한 다음 다음 단계로 넘어갑니다. 단계 중간(파일 일부만 고친 상태)에서는 컴파일 오류나 화면 오류가 날 수 있습니다.
</callout>

| 단계 | 고치는 결함 | 끝난 뒤 확인 | Maven test |
| --- | --- | --- | --- |
| 1~2단계 | — (보완 전 상태 확인) | 회원 7명이 한 화면에, 검색 없음 | 2개 통과 |
| 3단계 CSRF 보호 | D03 (P1) | 폼 소스에 <code>_csrf</code>, 토큰 없는 POST는 403 | 2개 통과 |
| 4단계 검색·페이징 | D01·D02 (P2) | 검색, 5명씩, 이동 시 q 유지 | 3개 통과 |
| 5단계 화면 다듬기 | D04 (P3) | "회원 등록"/"회원 수정", 가입일 | 3개 통과 |
| 6단계 최종 테스트 | — | 테스트 교체 | 3개 통과 |

## 1단계 — 출발 프로젝트 가져오기와 DB 준비

1. <code>Week15_member-crud-start.zip</code>을 내려받아 작업 폴더(예: <code>C:\javaapp\week15</code>)에 풉니다. 안에 <code>member-crud-start</code>, <code>database</code>, <code>data</code> 폴더가 있습니다.
2. Eclipse에서 File → Import → Maven → Existing Maven Projects → 압축을 푼 <code>member-crud-start</code>를 선택합니다. 14주차 member-crud가 이미 Workspace에 있으면 이름이 같으므로 14주차 프로젝트를 먼저 닫거나 다른 Workspace를 사용합니다.
3. 프로젝트 우클릭 → Maven → Update Project, Java Compiler가 21인지 확인합니다.
4. Workbench에서 14주차 DB가 없다면 <code>database/01_setup.sql</code>, <code>02_seed.sql</code>을 실행합니다. 이미 있다면 건너뜁니다.
5. 페이징 확인용으로 <code>database/03_more_seed.sql</code>을 실행합니다. 여러 번 실행해도 같은 이메일은 다시 들어가지 않습니다.

```sql
-- 15주차 추가 예제 데이터: 검색·페이징 확인용 5명 (여러 번 실행해도 중복 없음)
USE javaapp14;
INSERT INTO members(name, email, phone)
SELECT '이스프링', 'spring@example.com', '010-5555-6666'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='spring@example.com');
INSERT INTO members(name, email, phone)
SELECT '박마이', 'mysql@example.com', '010-7777-8888'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='mysql@example.com');
INSERT INTO members(name, email, phone)
SELECT '최타임', 'thyme@example.com', '010-1212-3434'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='thyme@example.com');
INSERT INTO members(name, email, phone)
SELECT '정자바', 'java2@example.com', '010-5656-7878'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='java2@example.com');
INSERT INTO members(name, email, phone)
SELECT '한검색', 'search@example.com', '010-9090-1010'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='search@example.com');
SELECT COUNT(*) AS total FROM members;
```

마지막 SELECT에서 total이 7 이상이면 준비가 끝난 것입니다.

## 2단계 — 보완 전 상태 실행과 결함 기록

1. Run → Run Configurations → Java Application → MemberApplication → Environment에서 <code>DB_PASSWORD</code>(14주차 계정 암호)를 추가합니다. 사용자명이 javaapp14가 아니면 <code>DB_USER</code>도 추가합니다.
2. MemberApplication을 실행하고 http://localhost:8080/members 를 엽니다.
3. 아래를 직접 확인하고 <code>data/defects.csv</code>의 "실제결과(보완 전)" 칸을 자기 화면 기준으로 고칩니다.
4. 프로젝트 우클릭 → Run As → Maven test를 실행해 14주차 테스트 2개가 통과하는지 확인합니다. 이후 단계에서 기능을 고친 뒤에도 이 테스트가 계속 통과해야 합니다.

<table header-row="true">
<colgroup>
<col width="74" />
<col />
<col width="273" />
<col width="82" />
</colgroup>
<tr>
<td>
번호
</td>
<td>
확인 방법
</td>
<td>
보완 전에 보이는 것
</td>
<td>
우선순위
</td>
</tr>
<tr>
<td>
D01
</td>
<td>
  • 검색: 이름 일부로 회원을 찾아 본다
</td>
<td>
  • 검색 입력란이 없다
</td>
<td>
P2
</td>
</tr>
<tr>
<td>
D02
</td>
<td>
  • 회원 7명 이상에서 목록을 연다
</td>
<td>
  • 한 화면에 모두 나오고 총 인원이 없다
</td>
<td>
P2
</td>
</tr>
<tr>
<td>
D03
</td>
<td>
  • 폼의 페이지 소스(Ctrl+U)에서 <code>_csrf</code>를 찾는다
</td>
<td>
  • 토큰이 없다 → 다른 사이트에서 보낸 POST도 처리된다
</td>
<td>
P1
</td>
</tr>
<tr>
<td>
D04
</td>
<td>
  • 회원 수정 화면을 연다
</td>
<td>
  • 제목이 "회원 입력"이고 목록에 가입일이 없다
</td>
<td>
P3
</td>
</tr>
</table>

<ul>
<li>
우선순위는 숫자가 작을수록 높습니다. 이 워크북도 <b>D03(P1) → D01·D02(P2) → D04(P3)</b> 순서로 고칩니다.
</li>
<li>
각 단계가 끝날 때마다 실행과 Maven test로 확인하세요.
</li>
</ul>

## 3단계 — CSRF 보호 추가 (D03, P1)

### 3-1. Security 의존성 추가

- <code>pom.xml</code>의 <code><dependencies></code> 안에 두 줄을 추가하고 Maven → Update Project를 실행합니다. <code><version></code>은 1.1.0으로 올립니다.

```xml
        <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-security</artifactId></dependency>
        <dependency><groupId>org.springframework.security</groupId><artifactId>spring-security-test</artifactId><scope>test</scope></dependency>
```

- CSRF가 무엇이고 XSS와 어떻게 다른지는 강의 페이지 <code>2.4 안전한 저장과 출력</code>의 <code>참고3</code>을 먼저 읽어 보세요.

### 3-2. Spring Security 이해하기

<callout icon="🛡️" color="blue_bg">
<b>Spring Security란?</b><br />Spring 애플리케이션의 보안을 맡는 프레임워크입니다. 모든 요청은 Controller에 닿기 전에 <b>보안 필터 체인(SecurityFilterChain)</b>을 먼저 거치고, 이 필터들이 인증·인가·공격 방어를 처리합니다.
</callout>

| 기능 | 하는 일 | 이 예제에서 |
| --- | --- | --- |
| 인증(Authentication) | 요청한 사람이 누구인지 확인(로그인) | 사용하지 않음 |
| 인가(Authorization) | 그 사람이 어떤 주소에 접근할 수 있는지 결정 | 모든 주소 허용(<code>permitAll</code>) |
| 공격 방어 | CSRF 토큰 검증, 보안 응답 헤더 등 | CSRF 보호 사용(기본값) |

<b>의존성만 추가했을 때의 기본 동작</b>

- 모든 주소가 잠기고, 로그인하지 않은 요청은 Spring Security가 만든 기본 로그인 화면(<code>/login</code>)으로 이동합니다. 그대로 두면 지금까지 되던 회원 목록 화면도 열리지 않습니다.
- 기본 계정 <code>user</code>와 실행할 때마다 바뀌는 임시 비밀번호가 만들어져 콘솔에 출력됩니다.
- POST·PUT·DELETE 요청에 CSRF 토큰 검증이 켜집니다.

<b>이 예제의 설정 — 로그인은 쓰지 않고 CSRF 보호만 사용</b>

1. <b>로그인 화면·계정이 없습니다.</b> member-crud에는 처음부터 로그인 기능이 없었고, 15주차에도 만들지 않습니다.
2. <b>모든 주소를 로그인 없이 열 수 있습니다.</b> <code>/members</code>, <code>/members/new</code>, 수정·삭제 요청까지 그대로 쓸 수 있습니다.
3. <b>CSRF 보호는 켜 둡니다.</b> 따로 끄지 않으므로 기본값(켜짐) 그대로입니다.

| 코드 | 의미 |
| --- | --- |
| <code>@Configuration</code> + <code>@Bean SecurityFilterChain</code> | 기본 보안 설정 대신 이 클래스의 설정을 사용 |
| <code>authorizeHttpRequests(auth -> auth.anyRequest().permitAll())</code> | 모든 요청을 로그인 없이 허용 → 기본 로그인 화면이 나오지 않음 |
| <code>.csrf(...)</code>를 쓰지 않음 | CSRF 보호가 기본값(켜짐) 그대로 유지 |
| <code>@Bean InMemoryUserDetailsManager noUsers()</code> | 빈 사용자 목록을 등록 → 기본 계정 <code>user</code>와 임시 비밀번호를 만들지 않음 |

<b>CSRF 토큰 검증 흐름</b>

1. 폼 화면(GET)을 열면 Spring Security가 예측할 수 없는 토큰을 만들어 세션에 저장하고, <code>th:action</code> 폼에 <code><input type="hidden" name="_csrf" value="..."></code>로 넣습니다.
2. 저장·삭제(POST) 때 폼 값과 함께 토큰이 서버로 갑니다.
3. 서버는 받은 토큰을 세션의 토큰과 비교해 같으면 Controller로 보내고, 없거나 다르면 403으로 거부합니다. 다른 사이트는 이 토큰 값을 알 수 없으므로 위조 요청이 막힙니다.

### 3-3. src/main/java/edu/javaapp/member/WebSecurity.java (새 파일)

```java
package edu.javaapp.member;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurity {
    @Bean
    SecurityFilterChain web(HttpSecurity http) throws Exception {
        // 수업용: 로그인은 두지 않고 모든 화면을 연다. CSRF 보호는 기본값으로 켜 둔다.
        return http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .build();
    }

    @Bean
    InMemoryUserDetailsManager noUsers() {
        // 사용자 계정이 없으므로 기본 계정과 임시 비밀번호를 만들지 않게 한다.
        return new InMemoryUserDetailsManager();
    }
}
```

- 템플릿은 고칠 필요가 없습니다. <code>th:action</code>으로 만든 POST 폼(등록·수정·삭제)에는 <code>_csrf</code> 숨은 입력이 자동으로 들어갑니다.
- <code>application.properties</code>의 첫 줄은 <code>spring.application.name=week15-member-crud</code>로 바꿉니다(선택).

### 3-4. 14주차 테스트에 CSRF 토큰 붙이기

CSRF 보호가 켜지면 14주차 테스트의 POST 요청 5개가 모두 403으로 실패합니다. 테스트에서는 <code>.with(csrf())</code>로 토큰을 붙여 보냅니다. import 1줄을 추가하고 <code>post(...)</code> 다섯 곳 뒤에 <code>.with(csrf())</code>를 붙인 전체 파일은 다음과 같습니다.

#### src/test/java/edu/javaapp/member/MemberFlowTest.java (수정)

```java
package edu.javaapp.member;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:members;MODE=MySQL;DB_CLOSE_DELAY=-1",
    "spring.datasource.username=sa", "spring.datasource.password=",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.sql.init.mode=always"
})
@AutoConfigureMockMvc
@Transactional
class MemberFlowTest {
    @Autowired MockMvc mvc;
    @Autowired JdbcTemplate jdbc;

    @Test
    void crudAndRenderedTemplates() throws Exception {
        mvc.perform(get("/members/new")).andExpect(status().isOk())
                .andExpect(content().string(containsString("회원 입력")));
        mvc.perform(post("/members").with(csrf()).param("name", "홍길동")
                .param("email", "hong@example.com").param("phone", "010-1111-2222"))
                .andExpect(redirectedUrl("/members"));
        Long id = jdbc.queryForObject("SELECT id FROM members WHERE email=?", Long.class, "hong@example.com");
        mvc.perform(get("/members")).andExpect(status().isOk())
                .andExpect(content().string(containsString("홍길동")));
        mvc.perform(get("/members/" + id + "/edit")).andExpect(status().isOk());
        mvc.perform(post("/members/" + id).with(csrf()).param("name", "수정이름")
                .param("email", "hong@example.com").param("phone", "010-9999-8888"))
                .andExpect(redirectedUrl("/members"));
        assertEquals("수정이름", jdbc.queryForObject("SELECT name FROM members WHERE id=?", String.class, id));
        mvc.perform(post("/members/" + id + "/delete").with(csrf())).andExpect(redirectedUrl("/members"));
        assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM members", Integer.class));
    }

    @Test
    void invalidDuplicateMissingAndEscaping() throws Exception {
        mvc.perform(post("/members").with(csrf()).param("name", " ").param("email", "bad").param("phone", "x"))
                .andExpect(model().attributeHasFieldErrors("memberForm", "name", "email", "phone"));
        jdbc.update("INSERT INTO members(name,email,phone) VALUES (?,?,?)", "<script>alert(1)</script>", "a@example.com", "010-1111-2222");
        mvc.perform(post("/members").with(csrf()).param("name", "중복")
                .param("email", "a@example.com").param("phone", "010-1111-2222"))
                .andExpect(model().attributeHasFieldErrors("memberForm", "email"));
        mvc.perform(get("/members")).andExpect(content().string(containsString("&lt;script&gt;")));
        mvc.perform(get("/members/999999/edit")).andExpect(status().isNotFound());
        mvc.perform(get("/members/999999/delete")).andExpect(status().isMethodNotAllowed());
        assertEquals(1, jdbc.queryForObject("SELECT COUNT(*) FROM members", Integer.class));
    }
}
```

### 3-5. 3단계 확인

1. 실행 후 http://localhost:8080/members 가 <b>로그인 화면 없이</b> 그대로 열립니다.
2. 콘솔에 "Using generated security password"가 출력되지 않습니다.
3. 회원 등록 화면에서 Ctrl+U(페이지 소스)를 열면 <code>name="_csrf"</code> 숨은 입력이 보입니다.
4. 회원 등록·수정·삭제가 이전처럼 정상 동작합니다.
5. 토큰 없는 POST가 403으로 거부되는지 확인합니다(T14 확인 방법은 7단계 참고).
6. Maven test 2개가 통과합니다.

## 4단계 — 검색·페이징 (D01·D02, P2)

<ul>
<li>
한 페이지 결과를 담는 <code>MemberPage</code>를 새로 만듭니다.
</li>
<li>
DAO의 <code>findAll()</code>은 검색어와 페이지를 받는 <code>search()</code>·<code>count()</code>로 바꾸고, Service의 <code>list()</code>는 <code>search(keyword, page)</code>로 바꿉니다.
</li>
<li>
Controller는 <code>q</code>·<code>page</code> 파라미터를 받고, 음수 페이지나 100자를 넘는 검색어는 400(Bad Request)으로 거부합니다.
</li>
<li>
목록 화면에 검색 폼, 총 인원과 페이지, 이전·다음 링크를 넣습니다. 아래 6개 파일을 <b>모두</b> 고친 뒤 실행합니다.
</li>
</ul>

### src/main/java/edu/javaapp/member/MemberPage.java (새 파일)

```java
package edu.javaapp.member;

import java.util.List;

// 한 페이지에 보여 줄 회원 목록과 페이지 계산 결과를 함께 담는다.
public record MemberPage(List<Member> members, String keyword, int page, int size, long total) {
    public int totalPages() {
        return (int) Math.max(1, (total + size - 1) / size);
    }
    public boolean hasPrevious() {
        return page > 0;
    }
    public boolean hasNext() {
        return (long) (page + 1) * size < total;
    }
}
```

### src/main/java/edu/javaapp/member/MemberDao.java (수정)

```java
package edu.javaapp.member;

import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MemberDao {
    private final JdbcTemplate jdbc;
    private final RowMapper<Member> mapper = (rs, rowNum) -> new Member(
            rs.getLong("id"), rs.getString("name"),
            rs.getString("email"), rs.getString("phone"));

    public MemberDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // 이름 또는 이메일에 검색어가 들어 있는 회원을 한 페이지만 조회한다.
    // LOCATE는 %, _를 일반 문자로 다루며, 검색어가 빈 문자열이면 전체가 조회된다.
    public List<Member> search(String keyword, int offset, int size) {
        return jdbc.query("""
                SELECT id, name, email, phone FROM members
                WHERE LOCATE(?, name) > 0 OR LOCATE(?, email) > 0
                ORDER BY id DESC LIMIT ? OFFSET ?
                """, mapper, keyword, keyword, size, offset);
    }

    public long count(String keyword) {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM members WHERE LOCATE(?, name) > 0 OR LOCATE(?, email) > 0",
                Long.class, keyword, keyword);
    }

    public Optional<Member> findById(long id) {
        return jdbc.query("SELECT id, name, email, phone FROM members WHERE id = ?",
                mapper, id).stream().findFirst();
    }

    public int insert(MemberForm form) {
        return jdbc.update("INSERT INTO members(name, email, phone) VALUES (?, ?, ?)",
                form.getName(), form.getEmail(), form.getPhone());
    }

    public int update(long id, MemberForm form) {
        return jdbc.update("UPDATE members SET name = ?, email = ?, phone = ? WHERE id = ?",
                form.getName(), form.getEmail(), form.getPhone(), id);
    }

    public int delete(long id) {
        return jdbc.update("DELETE FROM members WHERE id = ?", id);
    }
}
```

- <code>LIMIT ? OFFSET ?</code> — 한 페이지 5명, 2페이지(page=1)는 OFFSET 5부터 읽습니다.
- <code>LOCATE(?, name) > 0</code> — 검색어를 <code>?</code>에 바인딩하므로 <code>%</code>, <code>_</code>, <code>' OR 1=1 --</code>도 일반 문자로 검색됩니다. 검색어가 빈 문자열이면 전체가 나옵니다.
- <code>ORDER BY id DESC</code>로 정렬을 고정해 페이지마다 순서가 섞이지 않게 합니다.

### src/main/java/edu/javaapp/member/MemberService.java (수정)

```java
package edu.javaapp.member;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class MemberService {
    private final MemberDao dao;

    public MemberService(MemberDao dao) {
        this.dao = dao;
    }

    public static final int PAGE_SIZE = 5;

    public MemberPage search(String keyword, int page) {
        String q = keyword == null ? "" : keyword.strip();
        long total = dao.count(q);
        return new MemberPage(dao.search(q, page * PAGE_SIZE, PAGE_SIZE), q, page, PAGE_SIZE, total);
    }

    public Member get(long id) {
        return dao.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."));
    }

    @Transactional
    public void create(MemberForm form) {
        normalize(form);
        dao.insert(form);
    }

    @Transactional
    public void update(long id, MemberForm form) {
        get(id);
        normalize(form);
        dao.update(id, form);
    }

    @Transactional
    public void delete(long id) {
        if (dao.delete(id) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다.");
        }
    }

    private void normalize(MemberForm form) {
        form.setName(form.getName().strip());
        form.setEmail(form.getEmail().strip().toLowerCase(java.util.Locale.ROOT));
        form.setPhone(form.getPhone().strip());
    }
}
```

### src/main/java/edu/javaapp/member/MemberController.java (수정)

바뀐 곳은 import 2줄과 <code>list()</code> 메서드입니다. 나머지는 14주차와 같습니다.

```java
package edu.javaapp.member;

import jakarta.validation.Valid;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "0") int page, Model model) {
        // 음수 페이지나 지나치게 긴 검색어는 잘못된 요청(400)으로 처리한다.
        if (page < 0 || page > 100000 || q.length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        model.addAttribute("result", service.search(q, page));
        return "members/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("memberForm", new MemberForm());
        model.addAttribute("action", "/members");
        return "members/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute MemberForm memberForm,
            BindingResult result, Model model, RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                service.create(memberForm);
            } catch (DuplicateKeyException ex) {
                result.rejectValue("email", "duplicate", "이미 등록된 이메일입니다.");
            }
        }
        if (result.hasErrors()) {
            model.addAttribute("action", "/members");
            return "members/form";
        }
        redirect.addFlashAttribute("message", "회원이 등록되었습니다.");
        return "redirect:/members";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable long id, Model model) {
        Member member = service.get(id);
        MemberForm form = new MemberForm();
        form.setName(member.name());
        form.setEmail(member.email());
        form.setPhone(member.phone());
        model.addAttribute("memberForm", form);
        model.addAttribute("action", "/members/" + id);
        return "members/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable long id,
            @Valid @ModelAttribute MemberForm memberForm,
            BindingResult result, Model model, RedirectAttributes redirect) {
        service.get(id);
        if (!result.hasErrors()) {
            try {
                service.update(id, memberForm);
            } catch (DuplicateKeyException ex) {
                result.rejectValue("email", "duplicate", "이미 등록된 이메일입니다.");
            }
        }
        if (result.hasErrors()) {
            model.addAttribute("action", "/members/" + id);
            return "members/form";
        }
        redirect.addFlashAttribute("message", "회원이 수정되었습니다.");
        return "redirect:/members";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("message", "회원이 삭제되었습니다.");
        return "redirect:/members";
    }
}
```

### src/main/resources/templates/members/list.html (수정)

링크를 <code>@{/members(q=...,page=...)}</code>로 만들면 검색어가 주소에 함께 실려 페이지를 옮겨도 유지됩니다.

```html
<!DOCTYPE html>
<html lang="ko" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>동원 회원관리</title>
    <link rel="stylesheet" th:href="@{/style.css}">
</head>
<body>
<main>
    <h1>동원 회원관리</h1>
    <p>Spring과 MySQL로 만드는 회원 주소록</p>
    <p class="notice" th:if="${message}" th:text="${message}"></p>
    <a class="button" th:href="@{/members/new}">회원 등록</a>

    <form class="search" method="get" th:action="@{/members}">
        <label for="q">이름·이메일 검색</label>
        <input id="q" name="q" th:value="${result.keyword}" maxlength="100">
        <button type="submit">검색</button>
        <a th:href="@{/members}">전체 보기</a>
    </form>
    <p th:text="|총 ${result.total}명 · ${result.page + 1} / ${result.totalPages()} 페이지|">총 0명</p>

    <table>
        <thead><tr><th>번호</th><th>이름</th><th>이메일</th><th>전화번호</th><th>관리</th></tr></thead>
        <tbody>
        <tr th:if="${#lists.isEmpty(result.members)}">
            <td colspan="5" th:text="${result.keyword == '' ? '등록된 회원이 없습니다.' : '검색 결과가 없습니다.'}"></td>
        </tr>
        <tr th:each="member : ${result.members}">
            <td th:text="${member.id}"></td>
            <td th:text="${member.name}"></td>
            <td th:text="${member.email}"></td>
            <td th:text="${member.phone}"></td>
            <td>
                <a th:href="@{/members/{id}/edit(id=${member.id})}">수정</a>
                <form class="inline" method="post"
                      th:action="@{/members/{id}/delete(id=${member.id})}"
                      onsubmit="return confirm('이 회원을 삭제할까요?');">
                    <button type="submit">삭제</button>
                </form>
            </td>
        </tr>
        </tbody>
    </table>

    <nav class="pages">
        <a th:if="${result.hasPrevious()}"
           th:href="@{/members(q=${result.keyword},page=${result.page - 1})}">이전</a>
        <a th:if="${result.hasNext()}"
           th:href="@{/members(q=${result.keyword},page=${result.page + 1})}">다음</a>
    </nav>
</main>
</body>
</html>
```

### src/main/resources/static/style.css (맨 아래에 추가)

```css
.search { margin-top: 24px; }
.search input { display: inline-block; width: 50%; margin-right: 8px; }
.search a { margin-left: 8px; }
.pages { margin-top: 16px; }
.pages a { margin-right: 16px; }
```

### 테스트 추가

<code>MemberFlowTest.java</code>에서 import의 <code>containsString</code>을 <code>*</code>로 바꾸고(<code>import static org.hamcrest.Matchers.*;</code>), 클래스 안에 아래 도우미 메서드와 테스트 하나를 추가합니다.

```java
    private void add(String name, String email) {
        jdbc.update("INSERT INTO members(name,email,phone) VALUES (?,?,?)", name, email, "010-1111-2222");
    }

    @Test
    void searchAndPagingKeepKeyword() throws Exception {
        for (int i = 1; i <= 6; i++) add("자바" + i, "java" + i + "@example.com");
        add("파이썬", "py@example.com");
        mvc.perform(get("/members").param("q", "자바"))
                .andExpect(content().string(containsString("총 6명 · 1 / 2 페이지")))
                .andExpect(content().string(containsString("/members?q=%EC%9E%90%EB%B0%94&amp;page=1")))
                .andExpect(content().string(not(containsString("파이썬"))));
        mvc.perform(get("/members").param("q", "자바").param("page", "1"))
                .andExpect(content().string(containsString("자바1")))
                .andExpect(content().string(not(containsString("자바6"))));
        mvc.perform(get("/members").param("q", "py@"))
                .andExpect(content().string(containsString("파이썬")));
        mvc.perform(get("/members").param("q", "없는사람"))
                .andExpect(content().string(containsString("검색 결과가 없습니다.")));
        mvc.perform(get("/members").param("q", "%")).andExpect(content().string(containsString("총 0명")));
        mvc.perform(get("/members").param("page", "-1")).andExpect(status().isBadRequest());
        mvc.perform(get("/members").param("page", "abc")).andExpect(status().isBadRequest());
    }
```

### 4단계 확인

1. 목록에 "총 7명 · 1 / 2 페이지"와 5행, "다음" 링크가 보입니다(T01·T02).
2. "자바"로 검색하면 자바가 들어간 회원만 보이고, 다음 페이지로 가도 주소에 <code>q=</code>가 남습니다(T03·T04).
3. "없는사람"으로 검색하면 "검색 결과가 없습니다."가 보입니다(T05).
4. <code>/members?page=-1</code>은 400입니다(T07).
5. Maven test 3개가 통과합니다.

## 5단계 — 화면 다듬기 (D04, P3)

<ul>
<li>
목록에 가입일을 보여 주도록 <code>Member</code>에 <code>createdAt</code>을 추가하고, DAO가 <code>created_at</code>을 함께 읽게 합니다.
</li>
<li>
등록·수정 화면에는 Controller가 <code>heading</code>을 넘겨 제목을 구분합니다. 아래 5개 파일을 <b>모두</b> 고친 뒤 실행합니다.
</li>
</ul>

### src/main/java/edu/javaapp/member/Member.java (수정)

```java
package edu.javaapp.member;

import java.time.LocalDateTime;

public record Member(Long id, String name, String email, String phone, LocalDateTime createdAt) {
}
```

### src/main/java/edu/javaapp/member/MemberDao.java (수정)

4단계 코드에서 RowMapper에 <code>created_at</code> 읽기를 추가하고, SELECT 두 곳(<code>search</code>, <code>findById</code>)에 <code>created_at</code>을 넣습니다.

```java
package edu.javaapp.member;

import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MemberDao {
    private final JdbcTemplate jdbc;
    private final RowMapper<Member> mapper = (rs, rowNum) -> new Member(
            rs.getLong("id"), rs.getString("name"),
            rs.getString("email"), rs.getString("phone"),
            rs.getTimestamp("created_at").toLocalDateTime());

    public MemberDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // 이름 또는 이메일에 검색어가 들어 있는 회원을 한 페이지만 조회한다.
    // LOCATE는 %, _를 일반 문자로 다루며, 검색어가 빈 문자열이면 전체가 조회된다.
    public List<Member> search(String keyword, int offset, int size) {
        return jdbc.query("""
                SELECT id, name, email, phone, created_at FROM members
                WHERE LOCATE(?, name) > 0 OR LOCATE(?, email) > 0
                ORDER BY id DESC LIMIT ? OFFSET ?
                """, mapper, keyword, keyword, size, offset);
    }

    public long count(String keyword) {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM members WHERE LOCATE(?, name) > 0 OR LOCATE(?, email) > 0",
                Long.class, keyword, keyword);
    }

    public Optional<Member> findById(long id) {
        return jdbc.query("SELECT id, name, email, phone, created_at FROM members WHERE id = ?",
                mapper, id).stream().findFirst();
    }

    public int insert(MemberForm form) {
        return jdbc.update("INSERT INTO members(name, email, phone) VALUES (?, ?, ?)",
                form.getName(), form.getEmail(), form.getPhone());
    }

    public int update(long id, MemberForm form) {
        return jdbc.update("UPDATE members SET name = ?, email = ?, phone = ? WHERE id = ?",
                form.getName(), form.getEmail(), form.getPhone(), id);
    }

    public int delete(long id) {
        return jdbc.update("DELETE FROM members WHERE id = ?", id);
    }
}
```

### src/main/java/edu/javaapp/member/MemberController.java (수정)

4단계 코드에서 <code>model.addAttribute("heading", ...)</code> 4줄을 추가합니다.

```java
package edu.javaapp.member;

import jakarta.validation.Valid;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "0") int page, Model model) {
        // 음수 페이지나 지나치게 긴 검색어는 잘못된 요청(400)으로 처리한다.
        if (page < 0 || page > 100000 || q.length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        model.addAttribute("result", service.search(q, page));
        return "members/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("memberForm", new MemberForm());
        model.addAttribute("action", "/members");
        model.addAttribute("heading", "회원 등록");
        return "members/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute MemberForm memberForm,
            BindingResult result, Model model, RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                service.create(memberForm);
            } catch (DuplicateKeyException ex) {
                result.rejectValue("email", "duplicate", "이미 등록된 이메일입니다.");
            }
        }
        if (result.hasErrors()) {
            model.addAttribute("action", "/members");
            model.addAttribute("heading", "회원 등록");
            return "members/form";
        }
        redirect.addFlashAttribute("message", "회원이 등록되었습니다.");
        return "redirect:/members";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable long id, Model model) {
        Member member = service.get(id);
        MemberForm form = new MemberForm();
        form.setName(member.name());
        form.setEmail(member.email());
        form.setPhone(member.phone());
        model.addAttribute("memberForm", form);
        model.addAttribute("action", "/members/" + id);
        model.addAttribute("heading", "회원 수정");
        return "members/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable long id,
            @Valid @ModelAttribute MemberForm memberForm,
            BindingResult result, Model model, RedirectAttributes redirect) {
        service.get(id);
        if (!result.hasErrors()) {
            try {
                service.update(id, memberForm);
            } catch (DuplicateKeyException ex) {
                result.rejectValue("email", "duplicate", "이미 등록된 이메일입니다.");
            }
        }
        if (result.hasErrors()) {
            model.addAttribute("action", "/members/" + id);
            model.addAttribute("heading", "회원 수정");
            return "members/form";
        }
        redirect.addFlashAttribute("message", "회원이 수정되었습니다.");
        return "redirect:/members";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("message", "회원이 삭제되었습니다.");
        return "redirect:/members";
    }
}
```

<callout icon="💡" color="gray_bg">
<b>heading으로 제목 구분하기(D04)</b>

<ul>
<li>
등록 화면과 수정 화면은 같은 <code>form.html</code>을 함께 씁니다. 14주차에는 제목이 <code><h1>회원 입력</h1></code>으로 고정돼 두 화면 모두 "회원 입력"으로 보였습니다.
</li>
<li>
이제 어떤 화면인지 아는 Controller가 <code>model.addAttribute("heading", "회원 등록")</code>처럼 제목을 Model에 담아 넘기고, <code>form.html</code>은 <code><h1 th:text="${heading}"></code>로 그 값을 출력합니다.
</li>
</ul>
</callout>

| 메서드 | 상황 | heading |
| --- | --- | --- |
| <code>newForm</code> | 등록 화면을 처음 열 때 | 회원 등록 |
| <code>create</code> | 등록하다 검증 오류로 폼을 다시 보여 줄 때 | 회원 등록 |
| <code>editForm</code> | 수정 화면을 처음 열 때 | 회원 수정 |
| <code>update</code> | 수정하다 검증 오류로 폼을 다시 보여 줄 때 | 회원 수정 |

- 검증 오류 때도 Controller가 <code>"members/form"</code>을 다시 반환하므로 네 곳 모두 넣어야 합니다. 하나라도 빠뜨리면 그 경우 <code>heading</code> 값이 없어 제목이 사라집니다. 폼을 보낼 주소인 <code>action</code>을 네 곳에 넣는 것과 같은 이유입니다.

### src/main/resources/templates/members/form.html (수정)

```html
<!DOCTYPE html>
<html lang="ko" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title th:text="${heading}">회원 입력</title>
    <link rel="stylesheet" th:href="@{/style.css}">
</head>
<body>
<main>
    <h1 th:text="${heading}">회원 입력</h1>
    <form method="post" th:action="${action}" th:object="${memberForm}">
        <label for="name">이름</label>
        <input id="name" th:field="*{name}" maxlength="50" required>
        <p class="error" th:errors="*{name}"></p>
        <label for="email">이메일</label>
        <input id="email" type="email" th:field="*{email}" maxlength="120" required>
        <p class="error" th:errors="*{email}"></p>
        <label for="phone">전화번호</label>
        <input id="phone" th:field="*{phone}" maxlength="20" required placeholder="010-1234-5678">
        <p class="error" th:errors="*{phone}"></p>
        <button type="submit">저장</button>
        <a th:href="@{/members}">목록으로</a>
    </form>
</main>
</body>
</html>
```

<ul>
<li>
바뀐 곳은 <code><title></code>과 <code><h1></code> 두 줄뿐입니다.
</li>
<li>
<code>th:text="${heading}"</code>으로 "회원 등록"/"회원 수정"이 표시됩니다.
</li>
</ul>

### src/main/resources/templates/members/list.html (수정)

4단계 코드에서 "가입일" 머리글과 칸을 추가하고, 빈 목록 안내의 <code>colspan</code>을 6으로 바꿉니다.

```html
<!DOCTYPE html>
<html lang="ko" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>동원 회원관리</title>
    <link rel="stylesheet" th:href="@{/style.css}">
</head>
<body>
<main>
    <h1>동원 회원관리</h1>
    <p>Spring과 MySQL로 만드는 회원 주소록</p>
    <p class="notice" th:if="${message}" th:text="${message}"></p>
    <a class="button" th:href="@{/members/new}">회원 등록</a>

    <form class="search" method="get" th:action="@{/members}">
        <label for="q">이름·이메일 검색</label>
        <input id="q" name="q" th:value="${result.keyword}" maxlength="100">
        <button type="submit">검색</button>
        <a th:href="@{/members}">전체 보기</a>
    </form>
    <p th:text="|총 ${result.total}명 · ${result.page + 1} / ${result.totalPages()} 페이지|">총 0명</p>

    <table>
        <thead><tr><th>번호</th><th>이름</th><th>이메일</th><th>전화번호</th><th>가입일</th><th>관리</th></tr></thead>
        <tbody>
        <tr th:if="${#lists.isEmpty(result.members)}">
            <td colspan="6" th:text="${result.keyword == '' ? '등록된 회원이 없습니다.' : '검색 결과가 없습니다.'}"></td>
        </tr>
        <tr th:each="member : ${result.members}">
            <td th:text="${member.id}"></td>
            <td th:text="${member.name}"></td>
            <td th:text="${member.email}"></td>
            <td th:text="${member.phone}"></td>
            <td th:text="${#temporals.format(member.createdAt, 'yyyy-MM-dd')}"></td>
            <td>
                <a th:href="@{/members/{id}/edit(id=${member.id})}">수정</a>
                <form class="inline" method="post"
                      th:action="@{/members/{id}/delete(id=${member.id})}"
                      onsubmit="return confirm('이 회원을 삭제할까요?');">
                    <button type="submit">삭제</button>
                </form>
            </td>
        </tr>
        </tbody>
    </table>

    <nav class="pages">
        <a th:if="${result.hasPrevious()}"
           th:href="@{/members(q=${result.keyword},page=${result.page - 1})}">이전</a>
        <a th:if="${result.hasNext()}"
           th:href="@{/members(q=${result.keyword},page=${result.page + 1})}">다음</a>
    </nav>
</main>
</body>
</html>
```

### 테스트 수정

등록 화면 제목이 바뀌었으므로 <code>crudAndRenderedTemplates()</code>의 두 곳을 고칩니다.

```java
// 등록 화면 제목: "회원 입력" → "회원 등록"
mvc.perform(get("/members/new")).andExpect(status().isOk())
        .andExpect(content().string(containsString("회원 등록")));

// 수정 화면 제목 확인 추가
mvc.perform(get("/members/" + id + "/edit")).andExpect(status().isOk())
        .andExpect(content().string(containsString("회원 수정")));
```

### 5단계 확인

1. 회원 등록 화면 제목이 "회원 등록", 수정 화면 제목이 "회원 수정"입니다(T11).
2. 이름을 비우고 저장해 오류가 나도 제목이 그대로 보입니다.
3. 목록에 가입일(yyyy-MM-dd)이 보입니다.
4. Maven test 3개가 통과합니다. 여기까지 하면 소스는 member-crud-complete와 같습니다.

## 6단계 — 자동 테스트 최종 정리

<ul>
<li>
완성본의 테스트로 교체합니다. 3~5단계 테스트에 더해 폼에 <code>_csrf</code>가 들어가는지, <b>토큰 없는 POST가 403으로 거부되는지</b>, 총 인원 표시를 함께 확인합니다.
</li>
<li>
교체한 뒤 <code>프로젝트 우클릭 → Run As → Maven test</code>를 실행합니다. 3개가 모두 통과해야 합니다.
</li>
</ul>

### src/test/java/edu/javaapp/member/MemberFlowTest.java (교체)

```java
package edu.javaapp.member;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:members;MODE=MySQL;DB_CLOSE_DELAY=-1",
    "spring.datasource.username=sa", "spring.datasource.password=",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.sql.init.mode=always"
})
@AutoConfigureMockMvc
@Transactional
class MemberFlowTest {
    @Autowired MockMvc mvc;
    @Autowired JdbcTemplate jdbc;

    private void add(String name, String email) {
        jdbc.update("INSERT INTO members(name,email,phone) VALUES (?,?,?)", name, email, "010-1111-2222");
    }

    @Test
    void crudAndRenderedTemplates() throws Exception {
        mvc.perform(get("/members/new")).andExpect(status().isOk())
                .andExpect(content().string(containsString("회원 등록")))
                .andExpect(content().string(containsString("name=\"_csrf\"")));
        mvc.perform(post("/members").with(csrf()).param("name", "홍길동")
                .param("email", "hong@example.com").param("phone", "010-1111-2222"))
                .andExpect(redirectedUrl("/members"));
        Long id = jdbc.queryForObject("SELECT id FROM members WHERE email=?", Long.class, "hong@example.com");
        mvc.perform(get("/members")).andExpect(status().isOk())
                .andExpect(content().string(containsString("홍길동")))
                .andExpect(content().string(containsString("총 1명")));
        mvc.perform(get("/members/" + id + "/edit")).andExpect(status().isOk())
                .andExpect(content().string(containsString("회원 수정")));
        mvc.perform(post("/members/" + id).with(csrf()).param("name", "수정이름")
                .param("email", "hong@example.com").param("phone", "010-9999-8888"))
                .andExpect(redirectedUrl("/members"));
        assertEquals("수정이름", jdbc.queryForObject("SELECT name FROM members WHERE id=?", String.class, id));
        mvc.perform(post("/members/" + id + "/delete").with(csrf())).andExpect(redirectedUrl("/members"));
        assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM members", Integer.class));
    }

    @Test
    void searchAndPagingKeepKeyword() throws Exception {
        for (int i = 1; i <= 6; i++) add("자바" + i, "java" + i + "@example.com");
        add("파이썬", "py@example.com");
        mvc.perform(get("/members").param("q", "자바"))
                .andExpect(content().string(containsString("총 6명 · 1 / 2 페이지")))
                .andExpect(content().string(containsString("/members?q=%EC%9E%90%EB%B0%94&amp;page=1")))
                .andExpect(content().string(not(containsString("파이썬"))));
        mvc.perform(get("/members").param("q", "자바").param("page", "1"))
                .andExpect(content().string(containsString("자바1")))
                .andExpect(content().string(not(containsString("자바6"))));
        mvc.perform(get("/members").param("q", "py@"))
                .andExpect(content().string(containsString("파이썬")));
        mvc.perform(get("/members").param("q", "없는사람"))
                .andExpect(content().string(containsString("검색 결과가 없습니다.")));
        mvc.perform(get("/members").param("q", "%")).andExpect(content().string(containsString("총 0명")));
        mvc.perform(get("/members").param("page", "-1")).andExpect(status().isBadRequest());
        mvc.perform(get("/members").param("page", "abc")).andExpect(status().isBadRequest());
    }

    @Test
    void invalidDuplicateMissingEscapingAndCsrf() throws Exception {
        mvc.perform(post("/members").with(csrf()).param("name", " ").param("email", "bad").param("phone", "x"))
                .andExpect(model().attributeHasFieldErrors("memberForm", "name", "email", "phone"));
        add("<script>alert(1)</script>", "a@example.com");
        mvc.perform(post("/members").with(csrf()).param("name", "중복")
                .param("email", "a@example.com").param("phone", "010-1111-2222"))
                .andExpect(model().attributeHasFieldErrors("memberForm", "email"));
        mvc.perform(get("/members")).andExpect(content().string(containsString("&lt;script&gt;")));
        mvc.perform(get("/members/999999/edit")).andExpect(status().isNotFound());
        mvc.perform(get("/members/999999/delete")).andExpect(status().isMethodNotAllowed());
        mvc.perform(post("/members").param("name", "토큰없음")
                .param("email", "nocsrf@example.com").param("phone", "010-1111-2222"))
                .andExpect(status().isForbidden());
        assertEquals(1, jdbc.queryForObject("SELECT COUNT(*) FROM members", Integer.class));
    }
}
```

자동 테스트는 H2 DB를 사용합니다.

| 구분 | 사용하는 DB | 어디서 정해지나 |
| --- | --- | --- |
| 앱 실행 (<code>MemberApplication</code> → Run As → Java Application) | <b>MySQL 8.0.46</b> (<code>javaapp14</code>) | <code>application.properties</code>의 <code>spring.datasource.url=jdbc:mysql://...</code> |
| 자동 테스트 (Run As → Maven test) | <b>H2</b> (메모리 DB) | <code>MemberFlowTest</code>의 <code>@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:...")</code> |

<b>테스트에 H2를 쓰는 이유</b>

- MySQL이 꺼져 있거나 암호를 몰라도 누구 PC에서나 테스트가 돌아갑니다.
- 테스트가 실제 <code>javaapp14</code> 데이터를 건드리지 않습니다.
- <code>MODE=MySQL</code> 옵션으로 MySQL 문법을 흉내 내서 같은 SQL을 그대로 시험할 수 있습니다.

## 7단계 — 직접 실행 검증

<code>data/test-cases.csv</code>의 실제결과·판정을 채웁니다.

| 번호 | 입력 또는 상황 | 예상 결과 |
| --- | --- | --- |
| T01 | 회원 7명에서 /members | 총 7명 · 1 / 2 페이지, 5행, "다음" 링크 |
| T02 | 다음 클릭 | 2페이지에 2행, "이전" 링크 |
| T03 | 검색어 "자바" | 자바가 들어간 회원만 표시 |
| T04 | 검색 후 다음 페이지 | 주소에 q 유지 |
| T05 | 검색어 "없는사람" | "검색 결과가 없습니다." |
| T06 | 검색어 % | 일반 문자로 검색되어 0명 |
| T07 | /members?page=-1 또는 page=abc | 400 |
| T08 | 회원 등록 정상 | 목록에 1행 추가, 등록 메시지 |
| T09 | 이름 공백 · 이메일 bad · 전화 x | 세 항목 오류, DB 유지 |
| T10 | 이미 있는 이메일 등록 | 이메일 중복 오류 |
| T11 | 회원 수정 화면 | 제목 "회원 수정", 기존 값 |
| T12 | /members/999999/edit | 404 |
| T13 | GET /members/1/delete | 405, 데이터 유지 |
| T14 | CSRF 토큰 없는 POST | 403, 데이터 유지 |
| T15 | 이름에 \<script>alert(1)\</script> | 실행 없이 글자로 표시 |
| T16 | 저장 후 새로고침 | POST 반복 없음 |
| T17 | 앱 재시작 | 데이터 유지 |

- T14는 브라우저 개발자 도구(F12)의 Elements에서 폼의 <code>_csrf</code> 숨은 입력을 지운 뒤 저장해 보면 확인할 수 있습니다.
- <code>_csrf</code>는 변수가 아니라 <b>폼 안에 숨겨져 있는 입력칸(hidden input)</b>입니다. 3단계에서 Spring Security를 추가하면 Thymeleaf가 <code>th:action</code> 폼마다 자동으로 넣으며, 화면에는 보이지 않지만 개발자 도구로 HTML을 보면 찾을 수 있습니다.
- <code>type="hidden"</code>이라 화면에는 안 보이지만, 저장 버튼을 누르면 다른 입력값과 함께 서버로 전송됩니다. 서버는 이 값을 세션의 토큰과 비교합니다.
- 공격자의 위조 요청은 이 토큰 값을 알 수 없어서 토큰 없이 도착합니다. 숨은 입력을 지우고 저장하는 것은 그 상황을 직접 흉내 내 보는 방법입니다.

```html
<form method="post" action="/members">
    <input type="hidden" name="_csrf" value="a1b2c3...예측할 수 없는 긴 문자열">
    ...이름·이메일·전화번호 입력칸...
</form>
```

<b>T14 확인 방법 (토큰 없는 POST가 막히는지)</b>

1. 회원 등록 화면(<code>/members/new</code>)을 엽니다.
2. F12로 개발자 도구를 열고 Elements 탭을 선택합니다.
3. Ctrl+F로 <code>_csrf</code>를 검색하면 <code><input type="hidden" name="_csrf" ...></code> 줄이 강조됩니다.
4. 그 줄을 우클릭 → Delete element로 지웁니다. 화면에는 아무 변화가 없습니다.
5. 이름·이메일·전화번호를 정상적으로 입력하고 저장을 누릅니다.
6. 403(Forbidden) 오류 화면이 나오고, 목록과 Workbench에서 그 회원이 저장되지 않았으면 통과입니다.

뒤로 가기로 돌아와 화면을 새로고침하면 토큰이 다시 들어가므로, 그다음 저장은 정상 동작합니다. 보완 전(14주차) 프로젝트에서는 3번에서 <code>_csrf</code>가 검색되지 않습니다(D03).

## 8단계 — 실행 설명서와 제출

1. <code>data/defects.csv</code>에 고친 항목의 원인·수정파일·재검증 결과를 적고 상태를 완료로 바꿉니다.
2. 보완 전·후 화면과 Workbench 조회 결과, Maven test 결과를 evidence 폴더에 넣습니다.
3. 프로젝트 폴더에 README.md(실행 설명서)를 만듭니다. 아래는 완성본의 README입니다.
4. 다른 폴더에 압축을 풀어 SQL → 환경변수 → 실행 → T01\~T17 순서로 다시 확인합니다.
5. 소스·SQL·README·data·evidence를 <code>Week15_학번_성명.zip</code>으로 묶습니다. target 폴더와 암호는 넣지 않습니다.

### member-crud-complete/README.md

README.md는 마크다운(.md)으로 작성하며, GitHub나 Eclipse 미리보기에서는 아래처럼 표로 보입니다. 원문은 <code>member-crud-complete/README.md</code> 파일에서 확인합니다.

<b>실행 설명서 — Week15 회원 주소록 (member-crud 1.1.0)</b>

| 항목 | 내용 |
| --- | --- |
| 프로젝트 | 14주차 member-crud를 15주차에 보완한 완성본 |
| JDK / IDE | JDK 21 / Eclipse IDE for Enterprise Java and Web Developers 2025-09 |
| DB | MySQL 8.0.46, localhost:3306, 데이터베이스 javaapp14 |
| SQL 실행 순서 | ../database/01_setup.sql → 02_seed.sql → 03_more_seed.sql (이미 14주차에 실행했다면 03만) |
| 환경변수 | DB_USER(기본값 javaapp14), DB_PASSWORD |
| 실행 | Eclipse에서 MemberApplication → Run As → Java Application |
| 접속 URL | http://localhost:8080/members |
| 자동 테스트 | Run As → Maven test (H2 MySQL 호환 모드, 3개) |

<b>15주차에 보완한 기능</b>

| 결함 | 보완 내용 | 수정 파일 |
| --- | --- | --- |
| D01 검색 없음 | 이름·이메일 검색, 결과 없음 안내 | MemberDao, MemberService, MemberController, list.html |
| D02 페이징 없음 | 5명씩 표시, 총 인원·페이지, 이동 시 검색어 유지 | MemberPage, MemberDao, list.html |
| D03 CSRF 보호 없음 | Spring Security 추가, 토큰 없는 POST는 403 | pom.xml, WebSecurity |
| D04 화면 제목·가입일 | 회원 등록/회원 수정 제목 구분, 가입일 표시 | Member, MemberController, form.html, list.html |

<b>남아 있는 제한사항</b>

- 로그인과 사용자별 권한은 없다(수업용 개인 PC 실행).
- DB가 멈추면 기본 오류 화면이 보인다.

## 자주 만나는 오류

| 증상 | 확인 및 해결 |
| --- | --- |
| Access denied / DB\_PASSWORD 미해결 | Run Configurations의 DB\_PASSWORD가 14주차 계정 암호와 같은지 확인 |
| Unknown database javaapp14 | database/01\_setup.sql, 02\_seed.sql부터 실행 |
| 3단계 후 목록 대신 로그인 화면이 나옴 | WebSecurity 클래스가 같은 패키지(edu.javaapp.member)에 있는지, <code>@Configuration</code>이 붙었는지 확인 |
| 저장·삭제 시 403 | 페이지를 새로 열고 다시 시도. 테스트라면 <code>.with(csrf())</code> 누락 확인 |
| 콘솔에 generated security password | WebSecurity의 <code>noUsers()</code> 빈 등록 확인 |
| 4단계 중 컴파일 오류(findAll 없음) | MemberDao·MemberService·MemberController를 모두 고쳤는지 확인 |
| 목록 화면 오류(result 없음) | list.html을 4단계 코드로 바꿨는지 확인 |
| 가입일 칸에서 오류 | Member에 createdAt 추가, DAO SELECT에 created\_at 포함 여부 확인 |
| 같은 이름의 프로젝트가 이미 있음 | 14주차 member-crud를 닫거나 다른 Workspace 사용 |
| Port 8080 in use | 실행 중인 14주차 앱이나 Tomcat 중지 |

보충 과제: DB가 멈췄을 때 오류 스택 대신 503 안내 화면을 보여 주는 <code>@ControllerAdvice</code>를 추가하고, MySQL 서비스를 중지·재시작하며 확인합니다.

## 다운로드 및 검증 결과

[Week15\_member-crud-start.zip](https://drive.google.com/file/d/1E0thxIdbfJ1Od4oQDvWyWykuR9Ysl_g0/view?usp=drivesdk) · [Week15\_member-crud-complete.zip](https://drive.google.com/file/d/1iW-vOFK-ZvY6Auktordfd2qDzX59D-w6/view?usp=drivesdk) · [GitHub Week15](https://github.com/itlects/2026-2_javaapp/tree/main/Week15)

Java 21 · Maven 3.9.11에서 각 단계가 끝난 상태를 그대로 빌드해 테스트했습니다. 2단계(start) 2개, 3단계 2개, 4단계 3개, 5단계 3개, 6단계(complete) 3개가 모두 통과했습니다(실패 0 · 오류 0). H2 MySQL 호환 모드 검증이며 실제 MySQL 8.0.46 결과는 7단계 표로 확인합니다.

# 학습 정리

| 주제 | 정리 |
| --- | --- |
| 완성의 기준 | 화면 표시, DB 저장, 잘못된 입력 처리, 다른 PC에서의 재실행이 모두 되어야 완성입니다. |
| 결함 기록과 우선순위 | 재현 절차 → 예상 결과 → 실제 결과 → 원인 → 수정 → 재검증 순서로 기록하고, 숫자가 작은 P1부터 처리합니다(P1 → P2 → P3). |
| Spring Security (D03) | 의존성만 추가하면 모든 주소가 잠기고 <code>/login</code>으로 이동합니다. <code>permitAll()</code>과 빈 사용자 목록으로 로그인 없이 열어 두고, CSRF 보호는 기본값(켜짐)으로 씁니다. |
| CSRF 토큰 | <code>th:action</code> 폼에 <code>_csrf</code> 숨은 입력이 자동으로 들어가고, 서버가 세션의 토큰과 비교합니다. 토큰이 없거나 다르면 403으로 거부되고 DB는 바뀌지 않습니다. |
| 검색·페이징 (D01·D02) | 검색어와 페이지 위치를 모두 <code>?</code>에 바인딩합니다(<code>LOCATE(?)</code>, <code>LIMIT ? OFFSET ?</code>). <code>ORDER BY id DESC</code>로 순서를 고정하고, 이전·다음 링크에 <code>q</code>를 함께 넘겨 검색 조건을 유지합니다. |
| 화면 제목 (D04) | 등록·수정은 같은 <code>form.html</code>을 쓰므로 Controller가 <code>heading</code>을 Model에 담아 넘깁니다. 검증 오류로 폼을 다시 보여 줄 때도 포함해 네 곳에 넣습니다. |
| 단계별 확인 | 한 단계의 파일을 모두 고친 뒤 실행과 Maven test로 확인하고 다음 단계로 넘어갑니다. |
| 자동 테스트와 직접 검증 | 자동 테스트는 H2 메모리 DB를 쓰고 POST에 <code>.with(csrf())</code>를 붙입니다. 앱 실행은 MySQL이므로 실제 동작은 T01~T17로 직접 확인합니다. |
| 제출 | 소스·SQL·README·defects.csv·test-cases.csv·evidence를 묶고, target 폴더와 암호는 제외합니다. 다른 폴더에서 다시 풀어 실행되는지 확인합니다. |

# 복습문제

워크북 1~8단계를 마친 뒤 풀어 봅니다. 괄호 안은 관련 단계입니다.

## 객관식 - 각 문항에서 하나 선택

1. 결함 D01·D02는 P2, D03은 P1, D04는 P3이다. 가장 먼저 고칠 결함은? (2단계) ① D04 ② D01 ③ D03 ④ 순서와 관계없음
2. 설정 클래스 없이 Spring Security 의존성만 추가하고 /members를 열면? (3단계) ① 목록이 그대로 나온다 ② 기본 로그인 화면(/login)으로 이동한다 ③ 404가 나온다 ④ CSRF 보호가 꺼진다
3. `authorizeHttpRequests(auth -> auth.anyRequest().permitAll())`의 의미는? (3단계) ① 모든 요청을 로그인 없이 허용 ② CSRF 보호를 끔 ③ 모든 요청을 차단 ④ 관리자만 허용
4. 빈 `InMemoryUserDetailsManager`를 빈으로 등록하는 이유는? (3단계) ① CSRF 토큰을 만들기 위해 ② 기본 계정 user와 임시 비밀번호를 만들지 않게 하려고 ③ DB에 연결하려고 ④ 세션을 끄려고
5. Security를 추가한 직후 14주차 테스트의 POST가 실패했다. 응답 코드와 해결 방법은? (3단계) ① 404 — URL 수정 ② 403 — 요청에 `.with(csrf())` 추가 ③ 405 — GET으로 변경 ④ 500 — DB 재시작
6. 한 페이지 5명일 때 `/members?page=2`가 읽는 OFFSET은? (4단계) ① 2 ② 5 ③ 10 ④ 15
7. 검색어로 `%`를 입력하면 0명이 나오는 이유는? (4단계) ① `LOCATE(?)`에 바인딩되어 %가 일반 문자로 검색되기 때문 ② SQL 오류가 나서 ③ 검색어가 지워져서 ④ 페이지가 바뀌어서
8. 다음 페이지로 이동해도 검색어가 유지되는 방법은? (4단계) ① 검색어를 세션에 저장 ② 링크를 `@{/members(q=${result.keyword},page=...)}`로 만들어 q를 함께 넘김 ③ 쿠키에 저장 ④ POST로 다시 전송
9. `heading`을 `create`·`update`의 검증 오류 경로에도 넣어야 하는 이유는? (5단계) ① 오류 때도 `members/form`을 다시 반환하므로 빠지면 제목이 사라져서 ② 처리 속도를 높이려고 ③ CSRF 토큰을 넣으려고 ④ redirect하려고
10. 자동 테스트가 H2를 사용하는 것에 대한 설명으로 옳은 것은? (6단계) ① MySQL 실행 확인을 완전히 대신한다 ② MySQL 없이도 돌고 실제 데이터를 건드리지 않지만, MySQL에서의 동작은 T01~T17로 직접 확인한다 ③ 앱 실행도 H2로 한다 ④ H2는 CSRF를 검사하지 않는다

## 단답형

1. `th:action` 폼에 자동으로 들어가는 CSRF 숨은 입력의 name은? (3·7단계)
2. `/members?page=-1` 또는 검색어가 100자를 넘을 때의 응답 코드는? (4단계)
3. 회원이 7명이고 한 페이지 5명일 때, 목록 첫 화면에 표시되는 문구를 쓰시오. (4단계)
4. 워크북의 각 단계를 끝낼 때마다 확인해야 하는 두 가지를 쓰시오.
5. T14(토큰 없는 POST)를 브라우저에서 확인하는 방법과 통과 기준을 쓰시오. (7단계)
6. 제출 ZIP에 넣지 않아야 하는 두 가지를 쓰시오. (8단계)

## 정답 및 해설

객관식:

1. ③ D03 — 숫자가 작을수록 우선순위가 높다(P1 → P2 → P3).
2. ② — 의존성만 추가하면 모든 주소가 잠기고 기본 로그인 화면으로 이동한다.
3. ① — 인가만 모두 허용할 뿐 CSRF 보호는 기본값(켜짐)으로 남는다.
4. ② — 콘솔에 Using generated security password가 나오지 않는다.
5. ② — 테스트 요청에는 토큰이 없으므로 `.with(csrf())`로 넣어 준다.
6. ③ — OFFSET = page × 5 = 10.
7. ① — 입력을 SQL 문자열에 더하지 않고 ?에 바인딩한다.
8. ② — 검색어가 주소(q=)에 실려 다음 요청에도 전달된다.
9. ① — `action`을 네 곳에 넣는 것과 같은 이유다.
10. ② — H2는 MySQL 호환 모드일 뿐 실제 MySQL 8.0.46 확인을 대신하지 않는다.

단답형:

- 1) `_csrf`
- 2) 400 (Bad Request)
- 3) 총 7명 · 1 / 2 페이지
- 4) 앱을 실행해 화면이 정상 동작하는지, Maven test가 모두 통과하는지(3단계 2개, 4·5단계 3개)
- 5) 회원 등록 화면에서 F12 → Elements → `_csrf` 숨은 입력을 삭제하고 저장한다. 403이 나오고 목록·Workbench에 저장되지 않았으면 통과.
- 6) target 폴더, DB 암호
