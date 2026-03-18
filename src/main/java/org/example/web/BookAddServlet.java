package org.example.web;

import org.example.entity.Role;
import org.example.entity.User;
import org.example.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/app/books/add"})
public class BookAddServlet extends HttpServlet {
    private final BookService bookService = new BookService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("[BookAddServlet] doGet reached");
        User user = (User) req.getSession().getAttribute("user");
        if (user.getRole() == Role.USER) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/add-book.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        User user = (User) req.getSession().getAttribute("user");
        if (user.getRole() == Role.USER) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String isbn = req.getParameter("isbn");
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String yearRaw = req.getParameter("year");
        String copiesRaw = req.getParameter("copies");

        Integer year = null;
        Integer copies = 1;
        try {
            if (yearRaw != null && !yearRaw.isEmpty()) {
                year = Integer.valueOf(yearRaw);
            }
            if (copiesRaw != null && !copiesRaw.isEmpty()) {
                copies = Integer.valueOf(copiesRaw);
            }
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Invalid number format.");
            req.getRequestDispatcher("/WEB-INF/views/add-book.jsp").forward(req, resp);
            return;
        }

        bookService.addBook(isbn, title, author, year, copies);
        resp.sendRedirect(req.getContextPath() + "/app/search?q=");
    }
}
