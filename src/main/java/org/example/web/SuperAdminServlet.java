package org.example.web;

import org.example.entity.Role;
import org.example.entity.User;
import org.example.service.AdminService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/app/super/requests"})
public class SuperAdminServlet extends HttpServlet {
    private final AdminService adminService = new AdminService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user.getRole() != Role.SUPER_ADMIN) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        req.setAttribute("requests", adminService.pendingRequests());
        req.getRequestDispatcher("/WEB-INF/views/super-requests.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user.getRole() != Role.SUPER_ADMIN) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        String action = req.getParameter("action");
        Long requestId = Long.valueOf(req.getParameter("requestId"));
        if ("approve".equalsIgnoreCase(action)) {
            adminService.approveRequest(requestId, user);
        } else if ("reject".equalsIgnoreCase(action)) {
            adminService.rejectRequest(requestId, user);
        }
        resp.sendRedirect(req.getContextPath() + "/app/super/requests");
    }
}
