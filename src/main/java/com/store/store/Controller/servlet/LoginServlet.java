package com.store.store.Controller.servlet;

import com.store.store.Model.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;


@WebServlet(urlPatterns = "/login.do")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("LoginServlet doGet");
        User user = User.builder().username("amy").password("amya").build();
        req.getSession().setAttribute("user", user);
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("LoginServlet doPost");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String rememberMe = req.getParameter("rememberMe");

        User user = User.builder().username("username").password("password").build();
        System.out.println(user);

        if(rememberMe != null && rememberMe.equals("on")){
            System.out.println("Remembering");
            Cookie ucookie = new Cookie("username", username);
            Cookie pcookie = new Cookie("password", password);
            resp.addCookie(ucookie);
            resp.addCookie(pcookie);
        }

        HttpSession session = req.getSession();
        session.setAttribute("user", user);
        req.getRequestDispatcher("/admin/panel.jsp").forward(req, resp);


    }
}
