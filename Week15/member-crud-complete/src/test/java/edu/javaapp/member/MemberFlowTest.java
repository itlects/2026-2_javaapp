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
