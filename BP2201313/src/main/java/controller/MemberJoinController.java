package controller;

import dao.MemberDAO;
import dto.MemberDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/member/join.do")
public class MemberJoinController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String userid = req.getParameter("userid");
        String userpw = req.getParameter("userpw");
        String username = req.getParameter("username");
        String email = req.getParameter("email");

        String role = "USER"; // 기본 권한

        MemberDTO dto = new MemberDTO(userid, userpw, username, email, role);

        try {
            MemberDAO dao = new MemberDAO();
            dao.insert(dto);

            // 회원가입 후 로그인 페이지로 이동
            resp.sendRedirect(req.getContextPath() + "/views/member/login.jsp");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
