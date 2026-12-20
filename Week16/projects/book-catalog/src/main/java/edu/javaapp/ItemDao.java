package edu.javaapp;

import java.sql.*;
import java.util.*;

// DAO: items 테이블의 SQL만 담당한다. 연결은 DB.open()으로 얻는다.
public class ItemDao {
    public List<Item> list(String query) throws SQLException {
        List<Item> result = new ArrayList<>();
        String sql = "SELECT id,title,owner,status FROM items "
                   + "WHERE LOCATE(?,title)>0 ORDER BY id DESC";
        try (Connection c = DB.open(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, query);
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    result.add(new Item(rs.getLong("id"), rs.getString("title"),
                        rs.getString("owner"), rs.getString("status")));
                }
            }
        }
        return result;
    }

    public int save(long id, String title, String owner, String status) throws SQLException {
        String sql = id == 0
            ? "INSERT INTO items(title,owner,status) VALUES(?,?,?)"
            : "UPDATE items SET title=?,owner=?,status=? WHERE id=?";
        try (Connection c = DB.open(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, title);
            p.setString(2, owner);
            p.setString(3, status);
            if (id != 0) p.setLong(4, id);
            return p.executeUpdate();
        }
    }

    public int delete(long id) throws SQLException {
        try (Connection c = DB.open();
             PreparedStatement p = c.prepareStatement("DELETE FROM items WHERE id=?")) {
            p.setLong(1, id);
            return p.executeUpdate();
        }
    }
}
