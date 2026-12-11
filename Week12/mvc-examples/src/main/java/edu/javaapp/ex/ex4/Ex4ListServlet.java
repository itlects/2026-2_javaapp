package edu.javaapp.ex.ex4;

import edu.javaapp.ex.common.Page;
import edu.javaapp.ex.common.PostDAO;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/** 예제 4 · 강의자료 3.4의 코드: Controller가 Model 결과를 request 속성에 담아 View로 forward한다. */
@WebServlet("/ex4/list")
public class Ex4ListServlet extends HttpServlet {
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

            req.getRequestDispatcher("/WEB-INF/views/ex4/list.jsp").forward(req, resp);
        } catch (SQLException e) {
            getServletContext().log("예제 4 조회 오류", e);
            resp.sendError(500, "DB 연결을 확인하세요.");
        }
    }
}
