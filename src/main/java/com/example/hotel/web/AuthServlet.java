package com.example.hotel.web;

import com.example.hotel.dao.UserDAO;
import com.example.hotel.model.User;
import org.mindrot.jbcrypt.BCrypt;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class AuthServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if ("/logout".equals(path)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        if ("/register".equals(path)) {
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        switch (path) {
            case "/login":
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                User u = userDAO.findByEmail(email);
                if (u != null && BCrypt.checkpw(password, u.getPasswordHash())) {
                    req.getSession().setAttribute("user", u);
                    resp.sendRedirect(req.getContextPath() + "/app/");
                } else {
                    req.setAttribute("error", "Credenciales inválidas");
                    req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
                }
                break;
            case "/register":
                String name = req.getParameter("name");
                String emailR = req.getParameter("email");
                String passR = req.getParameter("password");
                if (name == null || name.trim().length() < 2 || passR == null || passR.length() < 6) {
                    req.setAttribute("error", "Datos inválidos (nombre mínimo 2, password mínimo 6).");
                    req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
                    return;
                }
                if (userDAO.findByEmail(emailR) != null) {
                    req.setAttribute("error", "El correo ya existe.");
                    req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
                    return;
                }
                User nu = new User();
                nu.setName(name.trim());
                nu.setEmail(emailR.trim());
                nu.setPasswordHash(BCrypt.hashpw(passR, BCrypt.gensalt(12)));
                userDAO.save(nu);
                req.getSession().setAttribute("user", nu);
                resp.sendRedirect(req.getContextPath() + "/app/");
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
