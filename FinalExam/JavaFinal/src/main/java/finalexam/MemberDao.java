package finalexam;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// [제공] 문항 2.3, 2.4: /* ▶ 2.x ① */ 빈칸을 채우고, 「직접 작성」 주석 자리에 코드를 작성합니다.
public class MemberDao {

    private Member map(ResultSet rs) throws SQLException {
        return new Member(rs.getLong("id"), rs.getString("name"),
            /* ▶ 2.3 ① */, rs.getString("phone"));
    }

    public List<Member> findAll(String keyword) throws SQLException {
        String sql = "SELECT id, name, email, phone FROM members "
            + "WHERE name LIKE ? OR email LIKE ? /* ▶ 2.3 ② */";
        List<Member> members = new ArrayList<>();
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) members.add(/* ▶ 2.3 ③ */);
            }
        }
        return members;
    }

    public Member findById(long id) throws SQLException {
        String sql = "SELECT id, name, email, phone FROM members WHERE id=?";
        // ▶ 2.3 ④ (직접 작성) DB 연결과 PreparedStatement 준비 → ?에 id 바인딩(setLong) → 조회 결과가 있으면 map(rs), 없으면 null 반환
    }

    public int insert(Member m) throws SQLException {
        String sql = "INSERT INTO members(name, email, phone) VALUES (?, ?, ?)";
        // ▶ 2.4 ④ (직접 작성) DB 연결과 PreparedStatement 준비 → ? 1·2·3에 이름·이메일·전화번호 바인딩 → executeUpdate() 결과 반환
    }

    public int update(Member m) throws SQLException {
        String sql = "UPDATE members SET name=?, email=?, phone=? /* ▶ 2.4 ① */";
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getPhone());
            ps.setLong(4, /* ▶ 2.4 ② */);
            return ps./* ▶ 2.4 ③ */();
        }
    }

    public int delete(long id) throws SQLException {
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement("DELETE FROM members WHERE id=?")) {
            ps.setLong(1, id);
            return ps.executeUpdate();
        }
    }

}
