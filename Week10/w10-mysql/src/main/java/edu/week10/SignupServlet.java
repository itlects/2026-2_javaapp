package edu.week10;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Web.csrf(req.getSession());
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!Web.validCsrf(req)) {
            resp.sendError(403, "폼을 다시 열어 주세요.");
            return;
        }
        String id = trim(req.getParameter("userId"));
        String name = trim(req.getParameter("displayName"));
        String className = trim(req.getParameter("className"));
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirmPassword");
        if (!id.matches("[A-Za-z0-9_]{4,40}") || name.isBlank() || name.length() > 50
                || className.isBlank() || className.length() > 50
                || password == null || password.length() < 8 || password.length() > 128
                || !password.equals(confirm)) {
            req.setAttribute("error", "입력 조건과 비밀번호 확인을 확인하세요.");
            show(req, resp);
            return;
        }
        try {
            PortalDao.register(id, password, name, className);
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1062) {
                req.setAttribute("error", "이미 사용 중인 아이디입니다.");
                show(req, resp);
            } else {
                getServletContext().log("Registration DB error", ex);
                resp.sendError(503, "DB 설정과 서버 로그를 확인하세요.");
            }
            return;
        }
        Web.redirect(req, resp, "/login?registered=1");
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
    }
}

