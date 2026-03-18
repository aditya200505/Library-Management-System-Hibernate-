package org.example.web;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import org.example.config.HibernateUtil;
import org.example.entity.Role;
import org.example.service.UserService;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppBootstrapListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            UserService userService = new UserService();
            if (!userService.findByRole(Role.SUPER_ADMIN).isPresent()) {
                userService.createUser("superadmin", "super123", Role.SUPER_ADMIN,
                        "Super Admin", "superadmin@library.local");
            }
            if (!userService.findByRole(Role.ADMIN).isPresent()) {
                userService.createUser("admin", "admin123", Role.ADMIN,
                        "Admin User", "admin@library.local");
            }
            if (!userService.findByRole(Role.USER).isPresent()) {
                userService.createUser("user", "user123", Role.USER,
                        "Library User", "user@library.local");
            }
        } catch (Exception e) {
            sce.getServletContext().log(
                    "Bootstrap failed. The app will start, but DB operations may fail. Check DB credentials.",
                    e
            );
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            HibernateUtil.shutdown();
        } catch (Exception e) {
            sce.getServletContext().log("Hibernate shutdown failed.", e);
        }
        try {
            AbandonedConnectionCleanupThread.checkedShutdown();
        } catch (Exception e) {
            sce.getServletContext().log("MySQL cleanup thread shutdown failed.", e);
        }
    }
}
