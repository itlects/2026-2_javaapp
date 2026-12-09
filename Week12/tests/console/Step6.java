import edu.javaapp.*; import java.util.*;
public class Step6 { public static void main(String[] a) throws Exception {
  PostDAO dao = new PostDAO();
  for (String kw : new String[]{"", "MVC", "없는문자열", "%"}) System.out.printf("count(\"%s\") = %d%n", kw, dao.count(kw));
  for (int off : new int[]{0, 5, 10}) { List<Integer> ids = new ArrayList<>(); for (Post p : dao.findAll("MVC", off)) ids.add(p.getId());
    System.out.printf("findAll(\"MVC\", %2d) → id %s%n", off, ids); }
  Post p = dao.find(13); System.out.println("find(13) → " + p.getTitle() + " / " + p.getAuthor() + " / " + p.getCreatedAt());
  System.out.println("find(999999) → " + dao.find(999999));
}}
