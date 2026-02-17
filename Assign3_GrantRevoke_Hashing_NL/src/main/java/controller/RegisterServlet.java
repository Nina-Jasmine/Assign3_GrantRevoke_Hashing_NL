package controller;

import dao.StudentUserDao;
import model.StudentUser;
import util.HashUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final StudentUserDao dao = new StudentUserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String mobile = req.getParameter("mobile");
        String email = req.getParameter("email");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            req.setAttribute("error", "Username and Password cannot be blank.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        String hash = HashUtil.sha256Hex(password);

        StudentUser u = new StudentUser();
        u.setUsername(username.trim());
        u.setPasswordHash(hash);
        u.setMobile(mobile);
        u.setEmail(email);

        try {
            int newId = dao.insert(u);
            req.setAttribute("newId", newId);
            req.setAttribute("hash", hash);
            req.getRequestDispatcher("/success.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
