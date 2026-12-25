package com.store.store.Controller.servlet;

import com.store.store.Controller.validation.BeenValidation;
import com.store.store.Model.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.io.IOException;
import java.util.Set;


@WebServlet(urlPatterns = "/user", loadOnStartup = 1)
public class UserServlet extends HttpServlet {
    @Override
    public void init() throws ServletException {
        System.out.println("UserServlet - init");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("UserServlet - service");
        super.service(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("UserServlet - doGet");

        User user = new User().builder().username("emma").password("eme").build();
        BeenValidation<User> validator = new BeenValidation<>();
        validator.validate(user);
    }

    @Override
    public void destroy() {
        System.out.println("UserServlet - destroy");
    }
}
