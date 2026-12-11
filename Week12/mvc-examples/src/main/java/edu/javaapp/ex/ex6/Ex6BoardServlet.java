package edu.javaapp.ex.ex6;

import edu.javaapp.ex.common.Page;
import edu.javaapp.ex.common.Post;
import edu.javaapp.ex.common.PostDAO;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/** 예제 6 · 강의자료 3.6: 목록과 상세. 상세는 keyword·page를 받아 두었다가 목록 복귀 링크에 쓴다. */
@WebServlet("/ex6/board")
public class Ex6BoardServlet extends HttpServlet {
    private final PostDAO dao = new PostDAO();

    private String text(HttpServletRequest req, String name) {
        String value = req.getParameter(name);
        return value == null ? "" : value.trim();
    }

    private void view(HttpServletRequest req, HttpServletResponse resp, String name)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/ex6/" + name + ".jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            if ("detail".equals(text(req, "action"))) {
                int id;
                try {
                    id = Integer.parseInt(text(req, "id"));
                } catch (NumberFormatException e) {
                    resp.sendError(400, "글 번호는 정수여야 합니다.");
                    return;
                }
                Post post = dao.find(id);
                if (post == null) {
                    resp.sendError(404, "글이 없습니다.");
                    return;
                }
                req.setAttribute("post", post);
                req.setAttribute("keyword", text(req, "keyword"));
                req.setAttribute("backPage", text(req, "page"));
                view(req, resp, "detail");
                return;
            }
            String keyword = text(req, "keyword");
            int total = dao.count(keyword);
            Page page = new Page(req.getParameter("page"), total);
            req.setAttribute("keyword", keyword);
            req.setAttribute("total", total);
            req.setAttribute("paging", page);
            req.setAttribute("posts", dao.findAll(keyword, page.getOffset()));
            view(req, resp, "list");
        } catch (SQLException e) {
            getServletContext().log("예제 6 조회 오류", e);
            resp.sendError(500, "DB 연결을 확인하세요.");
        }
    }
}
