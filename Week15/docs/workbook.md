# 워크북 — 14주차 회원 주소록 보완·완성 (Week15)

## 출발점과 완성본

<callout icon="📦" color="blue_bg">
15주차는 새 프로젝트를 만들지 않습니다. **14주차에 만든 회원 주소록(member-crud)을 그대로 이어받아** 부족한 기능을 보완하고 완성합니다.
</callout>

| 폴더 (GitHub Week15) | 내용 | 용도 |
| --- | --- | --- |
| member-crud-start | 14주차 member-crud 그대로 (버전 1.0.0) | **출발점** — 이 프로젝트를 가져와 아래 단계대로 고칩니다 |
| member-crud-complete | 15주차 보완 완성본 (버전 1.1.0) | 정답 확인용 — 막히면 같은 파일과 비교합니다 |
| database | 01_setup.sql, 02_seed.sql(14주차와 동일), 03_more_seed.sql(5명 추가) | DB 준비 |
| data | defects.csv, test-cases.csv, submission-checklist.md | 결함·검증 기록과 제출 점검 |

내려받기(Google Drive 15주차 폴더): [Week15_member-crud-start.zip](https://drive.google.com/file/d/1E0thxIdbfJ1Od4oQDvWyWykuR9Ysl_g0/view)(출발점) · [Week15_member-crud-complete.zip](https://drive.google.com/file/d/1iW-vOFK-ZvY6Auktordfd2qDzX59D-w6/view)(완성본). 두 ZIP 모두 프로젝트와 database·data 폴더를 함께 담고 있습니다. 폴더 구성은 [GitHub Week15](https://github.com/itlects/2026-2_javaapp/tree/main/Week15)에서 바로 볼 수 있습니다.

## 보완 전후 화면

### 보완 전 — 14주차 그대로

![보완 전 회원 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week15/assets/w15_before_list.png)

검색 입력란이 없고, 회원 7명이 한 화면에 모두 나옵니다. 총 인원과 가입일도 보이지 않습니다.

### 보완 후 — 15주차 완성본

![보완 후 회원 목록](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week15/assets/w15_after_list.png)

이름·이메일 검색, 총 인원과 페이지, 가입일, 5명씩 나누어 보기와 다음 링크가 생겼습니다. 아래는 "자바"로 검색한 결과입니다.

![검색 결과](https://raw.githubusercontent.com/itlects/2026-2_javaapp/main/Week15/assets/w15_after_search.png)

## 개발환경 및 실행 기준

| 항목 | 수업 기준 |
| --- | --- |
| 운영체제 | Windows 10, UTF-8 파일 인코딩 |
| Java | JDK 21, Eclipse Installed JREs와 프로젝트 Compiler 모두 21 |
| IDE | Eclipse IDE for Enterprise Java and Web Developers 2025-09 |
| DB | MySQL Community Server 8.0.46, localhost:3306, 데이터베이스 javaapp14 (14주차와 같음) |
| DB 도구 | MySQL Workbench 8.0 |
| 프로젝트 | Spring Boot 3.5.7, Spring MVC, Thymeleaf, JDBC, Validation (+ 15주차에 Security 추가) |
| 실행 | Java Application으로 실행, 내장 Tomcat 127.0.0.1:8080 |
| 빌드 | Eclipse 내장 Maven 또는 Maven 3.9.x, Security 의존성을 처음 받을 때 인터넷 필요 |

14주차 DB(javaapp14)와 계정을 그대로 사용합니다. 기존 Tomcat이 8080을 쓰고 있으면 먼저 중지합니다.

## 보완 전후 비교

| 기능 | 보완 전 (14주차 그대로) | 보완 후 (15주차 완성) | 결함 |
| --- | --- | --- | --- |
| 검색 | 검색 입력란이 없음 | 이름·이메일 검색, 결과가 없으면 "검색 결과가 없습니다." | D01 |
| 목록·페이징 | 모든 회원이 한 화면에 표시, 총 인원 없음 | 5명씩 표시, "총 N명 · 현재 / 전체 페이지", 이전·다음 이동 시 검색어(q) 유지 | D02 |
| CSRF 보호 | 토큰 없이 보낸 POST도 저장·삭제됨 | Spring Security 적용, 폼에 토큰 자동 포함, 토큰 없는 POST는 403 | D03 |
| 화면 | 등록·수정 모두 제목이 "회원 입력", 가입일 없음 | "회원 등록"/"회원 수정" 구분, 목록에 가입일 표시 | D04 |
| 이미 완성된 부분 | 입력 검증, 중복 이메일 안내, 없는 번호 404, POST 삭제·확인창, PRG, th:text 출력 | 그대로 유지하고 회귀 테스트로 확인 | — |

## 1단계 — 출발 프로젝트 가져오기와 DB 준비

1. `Week15_member-crud-start.zip`을 내려받아 작업 폴더(예: `C:\javaapp\week15`)에 풉니다. 안에 `member-crud-start`, `database`, `data` 폴더가 있습니다.
2. Eclipse에서 File → Import → Maven → Existing Maven Projects → 복사한 `member-crud-start`를 선택합니다. 14주차 member-crud가 이미 Workspace에 있으면 이름이 같으므로 14주차 프로젝트를 먼저 닫거나 다른 Workspace를 사용합니다.
3. 프로젝트 우클릭 → Maven → Update Project, Java Compiler가 21인지 확인합니다.
4. Workbench에서 14주차 DB가 없다면 `database/01_setup.sql`, `02_seed.sql`을 실행합니다. 이미 있다면 건너뜁니다.
5. 페이징 확인용으로 `database/03_more_seed.sql`을 실행합니다. 여러 번 실행해도 같은 이메일은 다시 들어가지 않습니다.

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

1. Run → Run Configurations → Java Application → MemberApplication → Environment에서 `DB_PASSWORD`(14주차 계정 암호)를 추가합니다. 사용자명이 javaapp14가 아니면 `DB_USER`도 추가합니다.
2. MemberApplication을 실행하고 http://localhost:8080/members 를 엽니다.
3. 아래를 직접 확인하고 `data/defects.csv`의 "실제결과(보완 전)" 칸을 자기 화면 기준으로 고칩니다.

| 번호 | 확인 방법 | 보완 전에 보이는 것 | 우선순위 |
| --- | --- | --- | --- |
| D01 | 이름 일부로 회원을 찾아 본다 | 검색 입력란이 없다 | P2 |
| D02 | 회원 7명 이상에서 목록을 연다 | 한 화면에 모두 나오고 총 인원이 없다 | P2 |
| D03 | 폼의 페이지 소스(Ctrl+U)에서 `_csrf`를 찾는다 | 토큰이 없다 → 다른 사이트에서 보낸 POST도 처리된다 | P1 |
| D04 | 회원 수정 화면을 연다 | 제목이 "회원 입력"이고 목록에 가입일이 없다 | P3 |

우선순위대로 D03(P1)을 먼저 고쳐도 되지만, 이 워크북은 화면 변화가 잘 보이도록 검색·페이징(D01·D02) → 화면(D04) → CSRF(D03) 순서로 진행합니다. 각 단계가 끝날 때마다 실행해서 확인하세요.

## 3단계 — 검색·페이징: Model과 DAO

가입일을 함께 읽도록 `Member`에 `createdAt`을 추가하고, 한 페이지 결과를 담는 `MemberPage`를 새로 만듭니다. DAO의 `findAll()`은 검색어와 페이지를 받는 `search()`·`count()`로 바꿉니다.

### src/main/java/edu/javaapp/member/Member.java (수정)

```java
package edu.javaapp.member;

import java.time.LocalDateTime;

public record Member(Long id, String name, String email, String phone, LocalDateTime createdAt) {
}
```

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

- `LIMIT ? OFFSET ?` — 한 페이지 5명, 2페이지(page=1)는 OFFSET 5부터 읽습니다.
- `LOCATE(?, name) > 0` — 검색어를 `?`에 바인딩하므로 `%`, `_`, `' OR 1=1 --`도 일반 문자로 검색됩니다. 검색어가 빈 문자열이면 전체가 나옵니다.
- `ORDER BY id DESC`로 정렬을 고정해 페이지마다 순서가 섞이지 않게 합니다.

## 4단계 — 검색·페이징: Service와 Controller

Service의 `list()`를 `search(keyword, page)`로 바꾸고, Controller는 `q`·`page` 파라미터를 받습니다. 음수 페이지나 100자를 넘는 검색어는 400으로 거부합니다. 등록·수정 화면에는 `heading`을 넘겨 제목을 구분합니다(D04).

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

## 5단계 — 화면: 목록·폼·스타일

목록에는 검색 폼, 총 인원과 페이지, 가입일 열, 이전·다음 링크를 넣습니다. 링크를 `@{/members(q=...,page=...)}`로 만들면 검색어가 주소에 함께 실려 페이지를 옮겨도 유지됩니다.

### src/main/resources/templates/members/list.html (수정)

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

바뀐 곳은 `<title>`과 `<h1>` 두 줄뿐입니다. `th:text="${heading}"`으로 "회원 등록"/"회원 수정"이 표시됩니다.

### src/main/resources/static/style.css (맨 아래에 추가)

```css
.search { margin-top: 24px; }
.search input { display: inline-block; width: 50%; margin-right: 8px; }
.search a { margin-left: 8px; }
.pages { margin-top: 16px; }
.pages a { margin-right: 16px; }
```

여기까지 저장하고 다시 실행하면 보완 후 화면과 같아야 합니다. "자바"로 검색한 뒤 다음 페이지로 가도 주소에 `q=`가 남는지 확인합니다.

## 6단계 — CSRF 보호 추가

`pom.xml`의 `<dependencies>` 안에 두 줄을 추가하고 Maven → Update Project를 실행합니다.

```xml
        <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-security</artifactId></dependency>
        <dependency><groupId>org.springframework.security</groupId><artifactId>spring-security-test</artifactId><scope>test</scope></dependency>
```

같은 패키지에 보안 설정 클래스를 만듭니다. 로그인은 두지 않고 모든 화면을 열어 두지만, CSRF 보호는 Spring Security 기본값으로 켜집니다.

### src/main/java/edu/javaapp/member/WebSecurity.java (새 파일)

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

- 템플릿은 고칠 필요가 없습니다. `th:action`으로 만든 POST 폼에는 `_csrf` 숨은 입력이 자동으로 들어갑니다. 페이지 소스(Ctrl+U)에서 확인하세요.
- `InMemoryUserDetailsManager`를 비어 있는 상태로 등록해 두면 콘솔에 임시 비밀번호(Using generated security password)가 출력되지 않습니다.
- 브라우저 탭을 오래 열어 둔 뒤 저장할 때 403이 나오면 목록을 새로 열고 다시 시도합니다. CSRF를 끄지 않습니다.

`application.properties`는 첫 줄의 이름만 `spring.application.name=week15-member-crud`로 바꿉니다(선택). `pom.xml`의 `<version>`도 1.1.0으로 올립니다.

## 7단계 — 자동 테스트 갱신과 실행

CSRF가 켜지면 14주차 테스트의 POST는 모두 403이 됩니다. 테스트 POST에 `.with(csrf())`를 붙이고, 검색·페이징과 토큰 없는 POST 403을 확인하는 테스트를 추가합니다. 아래 파일로 교체한 뒤 프로젝트 우클릭 → Run As → Maven test를 실행합니다. 3개가 모두 통과해야 합니다.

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

자동 테스트는 H2의 MySQL 호환 모드에서 돌아가므로 실제 MySQL 8.0.46 실행 확인을 대신하지 않습니다.

## 8단계 — 직접 실행 검증

`data/test-cases.csv`의 실제결과·판정을 채웁니다.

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
| T15 | 이름에 <script>alert(1)</script> | 실행 없이 글자로 표시 |
| T16 | 저장 후 새로고침 | POST 반복 없음 |
| T17 | 앱 재시작 | 데이터 유지 |

T14는 브라우저 개발자 도구(F12)의 Elements에서 폼의 `_csrf` 숨은 입력을 지운 뒤 저장해 보면 확인할 수 있습니다.

## 9단계 — 실행 설명서와 제출

1. `data/defects.csv`에 고친 항목의 원인·수정파일·재검증 결과를 적고 상태를 완료로 바꿉니다.
2. 보완 전·후 화면과 Workbench 조회 결과, Maven test 결과를 evidence 폴더에 넣습니다.
3. 프로젝트 폴더에 README.md(실행 설명서)를 만듭니다. 아래는 완성본의 README입니다.
4. 다른 폴더에 압축을 풀어 SQL → 환경변수 → 실행 → T01~T17 순서로 다시 확인합니다.
5. 소스·SQL·README·data·evidence를 Week15_학번_성명.zip으로 묶습니다. target 폴더와 암호는 넣지 않습니다.

### member-crud-complete/README.md

```markdown
# 실행 설명서 — Week15 회원 주소록 (member-crud 1.1.0)

| 항목 | 내용 |
| --- | --- |
| 프로젝트 | 14주차 member-crud를 15주차에 보완한 완성본 |
| JDK / IDE | JDK 21 / Eclipse IDE for Enterprise Java and Web Developers 2025-09 |
| DB | MySQL 8.0.46, localhost:3306, 데이터베이스 javaapp14 |
| SQL 실행 순서 | ../database/01_setup.sql → 02_seed.sql → 03_more_seed.sql (이미 14주차에 실행했다면 03만) |
| 환경변수 | DB_USER(기본값 javaapp14), DB_PASSWORD (값은 이 문서에 적지 않음) |
| 실행 | Eclipse에서 MemberApplication → Run As → Java Application |
| 접속 URL | http://localhost:8080/members |
| 자동 테스트 | Run As → Maven test (H2 MySQL 호환 모드, 3개) |

## 15주차에 보완한 기능

| 결함 | 보완 내용 | 수정 파일 |
| --- | --- | --- |
| D01 검색 없음 | 이름·이메일 검색, 결과 없음 안내 | MemberDao, MemberService, MemberController, list.html |
| D02 페이징 없음 | 5명씩 표시, 총 인원·페이지, 이동 시 검색어 유지 | MemberPage, MemberDao, list.html |
| D03 CSRF 보호 없음 | Spring Security 추가, 토큰 없는 POST는 403 | pom.xml, WebSecurity |
| D04 화면 제목·가입일 | 회원 등록/회원 수정 제목 구분, 가입일 표시 | Member, MemberController, form.html, list.html |

## 남아 있는 제한사항

- 로그인과 사용자별 권한은 없다(수업용 개인 PC 실행).
- DB가 멈추면 기본 오류 화면이 보인다.
```

## 자주 만나는 오류

| 증상 | 확인 및 해결 |
| --- | --- |
| Access denied / DB_PASSWORD 미해결 | Run Configurations의 DB_PASSWORD가 14주차 계정 암호와 같은지 확인 |
| Unknown database javaapp14 | database/01_setup.sql, 02_seed.sql부터 실행 |
| 저장·삭제 시 403 | 페이지를 새로 열고 다시 시도. 테스트라면 `.with(csrf())` 누락 확인 |
| 콘솔에 generated security password | WebSecurity의 `noUsers()` 빈 등록 확인 |
| 가입일 칸에서 오류 | Member에 createdAt 추가, DAO SELECT에 created_at 포함 여부 확인 |
| 같은 이름의 프로젝트가 이미 있음 | 14주차 member-crud를 닫거나 다른 Workspace 사용 |
| Port 8080 in use | 실행 중인 14주차 앱이나 Tomcat 중지 |

보충 과제: DB가 멈췄을 때 오류 스택 대신 503 안내 화면을 보여 주는 `@ControllerAdvice`를 추가하고, MySQL 서비스를 중지·재시작하며 확인합니다.

## 다운로드 및 검증 결과

[Week15_member-crud-start.zip](https://drive.google.com/file/d/1E0thxIdbfJ1Od4oQDvWyWykuR9Ysl_g0/view) · [Week15_member-crud-complete.zip](https://drive.google.com/file/d/1iW-vOFK-ZvY6Auktordfd2qDzX59D-w6/view) · [GitHub Week15](https://github.com/itlects/2026-2_javaapp/tree/main/Week15)

Java 21 · Maven 3.9.11에서 member-crud-start 테스트 2개, member-crud-complete 테스트 3개가 모두 통과했습니다(실패 0 · 오류 0). H2 MySQL 호환 모드 검증이며 실제 MySQL 8.0.46 결과는 8단계 표로 확인합니다.
