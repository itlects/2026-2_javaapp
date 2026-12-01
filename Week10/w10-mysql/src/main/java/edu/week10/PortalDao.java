package edu.week10;

import java.sql.*;
import java.util.*;

public final class PortalDao {
    private PortalDao() { }

    public static Map<String, String> authenticate(String id, String password)
            throws SQLException {
        if (id == null || password == null || id.length() > 40
                || password.length() > 128) {
            return null;
        }
        String sql = "SELECT user_id, display_name, class_name, password_hash "
                + "FROM members WHERE user_id = ?";
        try (Connection con = Db.open();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || !Passwords.verify(password, rs.getString("password_hash"))) {
                    return null;
                }
                return Map.of("userId", rs.getString("user_id"),
                        "displayName", rs.getString("display_name"),
                        "className", rs.getString("class_name"));
            }
        }
    }

    public static void register(String id, String password, String name, String className)
            throws SQLException {
        String hash = Passwords.hash(password);
        try (Connection con = Db.open()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO members(user_id, display_name, class_name, password_hash) "
                        + "VALUES (?, ?, ?, ?)")) {
                    ps.setString(1, id);
                    ps.setString(2, name);
                    ps.setString(3, className);
                    ps.setString(4, hash);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO learning_progress(user_id, item_id, status) "
                        + "SELECT ?, item_id, 'NOT_STARTED' FROM learning_items")) {
                    ps.setString(1, id);
                    ps.executeUpdate();
                }
                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    public static List<Map<String, String>> members(String keyword) throws SQLException {
        List<Map<String, String>> rows = new ArrayList<>();
        boolean search = !keyword.isBlank();
        String sql = "SELECT user_id, display_name, class_name FROM members"
                + (search ? " WHERE user_id LIKE ? ESCAPE '!' OR display_name LIKE ? ESCAPE '!'"
                        + " OR class_name LIKE ? ESCAPE '!'" : "")
                + " ORDER BY user_id";
        try (Connection con = Db.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (search) {
                String pattern = "%" + keyword.replace("!", "!!")
                        .replace("%", "!%").replace("_", "!_") + "%";
                for (int i = 1; i <= 3; i++) {
                    ps.setString(i, pattern);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(Map.of("userId", rs.getString("user_id"),
                            "displayName", rs.getString("display_name"),
                            "className", rs.getString("class_name")));
                }
            }
        }
        return rows;
    }

    public static List<Map<String, Object>> items() throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        try (Connection con = Db.open();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT item_id, title, description FROM learning_items "
                        + "ORDER BY sort_order, item_id");
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(Map.of("itemId", rs.getInt("item_id"),
                        "title", rs.getString("title"),
                        "description", rs.getString("description")));
            }
        }
        return rows;
    }

    public static List<Map<String, Object>> progress(String userId) throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        String sql = "SELECT i.item_id, i.title, COALESCE(p.status, 'NOT_STARTED') AS status "
                + "FROM learning_items i LEFT JOIN learning_progress p "
                + "ON i.item_id = p.item_id AND p.user_id = ? ORDER BY i.sort_order, i.item_id";
        try (Connection con = Db.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            // The member ID comes from the authenticated session, never from a form parameter.
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String status = rs.getString("status");
                    String label = switch (status) {
                        case "COMPLETED" -> "완료";
                        case "IN_PROGRESS" -> "학습 중";
                        default -> "미시작";
                    };
                    rows.add(Map.of("itemId", rs.getInt("item_id"),
                            "title", rs.getString("title"),
                            "status", status, "statusLabel", label));
                }
            }
        }
        return rows;
    }
}

