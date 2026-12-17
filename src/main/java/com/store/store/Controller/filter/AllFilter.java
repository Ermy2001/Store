package com.store.store.Controller.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebFilter(urlPatterns = "/admin/*")
public class AllFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("AllFilter - doFilter");

        HttpServletRequest request = (HttpServletRequest) servletRequest;

        if(request.getSession().getAttribute("user") != null){
            filterChain.doFilter(servletRequest,servletResponse);
            System.out.println("Filter passed");
        }else {
            ((HttpServletResponse)servletResponse).sendRedirect("/login.do");
            System.out.println("filter redirect login");
        }

    }
}
