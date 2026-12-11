package edu.javaapp.ex.ex1;

import edu.javaapp.ex.common.DB;
import edu.javaapp.ex.common.Post;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** 예제 1 · Model: model1.jsp의 ②③(DB 연결·SQL 실행)을 옮긴 곳. 페이징 없이 검색 결과 전체를 반환한다. */
public class Ex1PostDAO {
    public List<Post> findByTitle(String keyword) throws SQLException {
        String sql = "SELECT id, title, author, content, created_at FROM posts "
            + "WHERE title LIKE ? ORDER BY id DESC";
        List<Post> posts = new ArrayList<>();
        try (Connection con = DB.open();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    posts.add(new Post(rs.getInt("id"), rs.getString("title"),
                        rs.getString("author"), rs.getString("content"), rs.getString("created_at")));
                }
            }
        }
        return posts;
    }
}
