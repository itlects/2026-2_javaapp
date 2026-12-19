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
