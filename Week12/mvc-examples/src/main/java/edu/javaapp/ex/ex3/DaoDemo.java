package edu.javaapp.ex.ex3;

import edu.javaapp.ex.common.Page;
import edu.javaapp.ex.common.Post;
import edu.javaapp.ex.common.PostDAO;
import java.util.ArrayList;
import java.util.List;

/** 예제 3 · PostDAO 확인. COUNT와 목록이 같은 검색 조건을 쓰는지 본다. Run As → Java Application. */
public class DaoDemo {
    public static void main(String[] args) throws Exception {
        PostDAO dao = new PostDAO();
        String keyword = "MVC";
        int total = dao.count(keyword);
        Page page = new Page("2", total);
        System.out.println("count(\"" + keyword + "\") = " + total);
        System.out.println("page 2 → offset " + page.getOffset());
        List<Integer> ids = new ArrayList<>();
        for (Post p : dao.findAll(keyword, page.getOffset())) {
            ids.add(p.getId());
        }
        System.out.println("findAll(\"" + keyword + "\", " + page.getOffset() + ") → id " + ids);
        System.out.println("count(\"%\") = " + dao.count("%") + "   (%를 문자 그대로 검색)");
    }
}
