package org.example.web;

import org.example.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/app/search"})
public class BookSearchServlet extends HttpServlet {
    private final BookService bookService = new BookService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("q");
        req.setAttribute("query", query == null ? "" : query);
        req.setAttribute("books", bookService.search(query));
        req.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(req, resp);
    }
}
