package org.example.service;

import org.example.dao.BookDao;
import org.example.entity.Book;

import java.util.List;

public class BookService {
    private final BookDao bookDao = new BookDao();

    public void addBook(String isbn, String title, String author, Integer year, Integer copies) {
        bookDao.save(new Book(isbn, title, author, year, copies));
    }

    public List<Book> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return bookDao.findLatest(10);
        }
        return bookDao.search(query.trim());
    }
}
