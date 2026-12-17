package com.store.store.Controller.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;


@WebFilter(urlPatterns = "/user")
public class UserFilter implements Filter {
    public UserFilter(){
        System.out.println("UserFilter");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("UserFilter - doFilter");
        System.out.println(servletRequest.getRemoteAddr());
        System.out.println(servletRequest.getRemoteHost());
        System.out.println(servletRequest.getRemotePort());

        filterChain.doFilter(servletRequest,servletResponse);
        servletRequest.getRequestDispatcher("login.jsp").forward(servletRequest,servletResponse);
//        ((HttpServletRequest)servletRequest).getSession().getAttribute("username");
    }
}
