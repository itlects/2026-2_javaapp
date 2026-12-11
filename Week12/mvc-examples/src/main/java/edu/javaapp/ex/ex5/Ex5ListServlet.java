package edu.javaapp.ex.ex5;

import edu.javaapp.ex.common.Page;
import edu.javaapp.ex.common.PostDAO;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/** 예제 5 · 컨트롤러는 예제 4와 같다. View(ex5/list.jsp)에 검색 폼과 검색어를 유지하는 페이지 링크를 추가했다. */
@WebServlet("/ex5/list")
public class Ex5ListServlet extends HttpServlet {
    private final PostDAO dao = new PostDAO();

    private String text(HttpServletRequest req, String name) {
        String value = req.getParameter(name);
        return value == null ? "" : value.trim();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String keyword = text(req, "keyword");
            int total = dao.count(keyword);
            Page page = new Page(req.getParameter("page"), total);

            req.setAttribute("keyword", keyword);
            req.setAttribute("total", total);
            req.setAttribute("paging", page);
            req.setAttribute("posts", dao.findAll(keyword, page.getOffset()));

            req.getRequestDispatcher("/WEB-INF/views/ex5/list.jsp").forward(req, resp);
        } catch (SQLException e) {
            getServletContext().log("예제 5 조회 오류", e);
            resp.sendError(500, "DB 연결을 확인하세요.");
        }
    }
}
