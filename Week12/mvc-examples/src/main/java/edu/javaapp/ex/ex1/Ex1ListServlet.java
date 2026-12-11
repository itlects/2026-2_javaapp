package edu.javaapp.ex.ex1;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/** 예제 1 · Controller: model1.jsp의 ①(요청 처리)을 옮긴 곳. 화면 선택도 여기서 한다. */
@WebServlet("/ex1/mvc")
public class Ex1ListServlet extends HttpServlet {
    private final Ex1PostDAO dao = new Ex1PostDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        keyword = (keyword == null) ? "" : keyword.trim();      // null이면 빈 문자열 → 전체 목록
        try {
            req.setAttribute("keyword", keyword);
            req.setAttribute("posts", dao.findByTitle(keyword));
            req.getRequestDispatcher("/WEB-INF/views/ex1/list.jsp").forward(req, resp);
        } catch (SQLException e) {
            getServletContext().log("예제 1 조회 오류", e);
            resp.sendError(500, "DB 연결을 확인하세요.");
        }
    }
}
