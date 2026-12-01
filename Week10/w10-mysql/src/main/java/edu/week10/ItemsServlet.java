package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/items")
public class ItemsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("items", PortalDao.items());
            req.getRequestDispatcher("/WEB-INF/views/items.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Learning items DB error", ex);
            resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
        }
    }
}

