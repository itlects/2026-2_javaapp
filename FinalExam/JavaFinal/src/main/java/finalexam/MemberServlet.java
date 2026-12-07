package finalexam;

import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

// [뼈대] 공통 메소드는 제공합니다. ▶ 자리에 문항 3.1, 3.2, 3.4, 3.5, 3.6의 코드를 작성합니다.
@WebServlet(/* ▶ 3.1 ① */)
public class MemberServlet extends HttpServlet {
    private final MemberDao dao = new MemberDao();

    // 요청 파라미터를 읽는다. 없으면 빈 문자열, 앞뒤 공백 제거
    private String value(HttpServletRequest req, String key) {
        String text = req.getParameter(key);
        return text == null ? "" : text.trim();
    }

    // id 파라미터를 회원 번호로 바꾼다. 숫자가 아니거나 0 이하이면 예외 → 400
    private long id(HttpServletRequest req) {
        long id = Long.parseLong(value(req, "id"));
        if (id <= 0) {
            throw new IllegalArgumentException("잘못된 회원 번호");
        }
        return id;
    }

    // 세션에 CSRF 토큰이 없으면 만든다 (JSP의 hidden csrf 값)
    private void token(HttpServletRequest req) {
        HttpSession session = req.getSession();
        if (session.getAttribute("csrf") == null) {
            session.setAttribute("csrf", UUID.randomUUID().toString());
        }
    }

    // 입력 화면(form.jsp)을 연다
    private void form(HttpServletRequest req, HttpServletResponse resp, Member m)
            throws ServletException, IOException {
        req.setAttribute("member", m);
        req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
    }

    // ▶ 3.1: doGet() (목록 분기는 3.2)

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession(false);
        if (session == null || !value(req, "csrf").equals(session.getAttribute("csrf"))) {
            resp.sendError(403);
            return;
        }
        String action = value(req, "action");
        Member m = null;
        try {
            if (action.equals("delete")) {
                // ▶ 3.5: 삭제 처리
            } else if (action.equals("save")) {
                // ▶ 3.4: 저장 처리 (등록·수정 구분)
            } else {
                resp.sendError(400);
                return;
            }
            // ▶ 3.4 ④: 목록으로 redirect
        } catch (IllegalArgumentException e) {
            resp.sendError(400);
        }
        // ▶ 3.6: 위 catch 바로 뒤에 catch (SQLException e) { … } 블록을 추가 (중복 이메일 처리)
    }
}
