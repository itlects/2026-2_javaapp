package edu.javaapp;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// DB 연결만 담당한다. 접속 정보(url, user, password)는 db.properties에서 읽는다.
public final class DB {
    private static final Properties CONFIG = new Properties();

    static {
        // 클래스가 처음 쓰일 때 한 번만 실행된다.
        try (InputStream in = DB.class.getResourceAsStream("/db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties가 없습니다.");
            }
            CONFIG.load(in);
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DB() { }   // 객체를 만들지 않고 DB.open()으로만 사용한다.

    public static Connection open() throws SQLException {
        return DriverManager.getConnection(
            CONFIG.getProperty("url"),
            CONFIG.getProperty("user"),
            CONFIG.getProperty("password")
        );
    }
}
