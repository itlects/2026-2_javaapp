package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet({"/dashboard", "/home"})
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String userId = (String) req.getSession(false).getAttribute("loginUser");
        String keyword = req.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();
        if (keyword.length() > 80) {
            resp.sendError(400, "검색어는 80자 이내로 입력하세요.");
            return;
        }
        try {
            List<Map<String, String>> members = PortalDao.members(keyword);
            req.setAttribute("members", members);
            req.setAttribute("keyword", keyword);
            req.setAttribute("memberCount", members.size());
            List<Map<String, Object>> rows = PortalDao.progress(userId);
            long completed = rows.stream()
                    .filter(row -> "COMPLETED".equals(row.get("status"))).count();
            long inProgress = rows.stream()
                    .filter(row -> "IN_PROGRESS".equals(row.get("status"))).count();
            req.setAttribute("rows", rows);
            req.setAttribute("total", rows.size());
            req.setAttribute("completed", completed);
            req.setAttribute("inProgress", inProgress);
            req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Dashboard DB error", ex);
            resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
        }
    }
}

