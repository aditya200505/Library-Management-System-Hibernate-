package org.example.web;

import org.example.entity.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter(urlPatterns = {"/app/*"})
public class AuthFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletResponse httpResp = (HttpServletResponse) response;

        User user = (User) httpReq.getSession().getAttribute("user");
        System.out.println("[AuthFilter] Request for: " + httpReq.getRequestURI() + " | Session exists: " + (httpReq.getSession(false) != null) + " | User: " + (user != null ? user.getUsername() : "null"));

        if (user == null) {
            System.out.println("[AuthFilter] Unauthorized access. Redirecting to /login");
            httpResp.sendRedirect(httpReq.getContextPath() + "/login");
            return;
        }
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
