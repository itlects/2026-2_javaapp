import edu.javaapp.DB; import java.sql.*;
public class Step3 { public static void main(String[] a) throws Exception {
  try (Connection con = DB.open()) {
    DatabaseMetaData md = con.getMetaData();
    System.out.println("연결 성공: " + md.getDatabaseProductName() + " " + md.getDatabaseProductVersion());
    System.out.println("URL     : " + md.getURL().replaceAll("\\?.*", ""));
    System.out.println("사용자  : " + md.getUserName());
    System.out.println("DB      : " + con.getCatalog());
  }
  try (Connection c1 = DB.open(); Connection c2 = DB.open()) {
    System.out.println("open() 두 번 호출 → 같은 객체인가? " + (c1 == c2));
  }
}}
