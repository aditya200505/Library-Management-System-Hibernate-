package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BookDao {

    public void save(Book book) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(book);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public List<Book> search(String query) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String like = "%" + query.toLowerCase() + "%";
            return session.createQuery(
                            "from Book where lower(title) like :q or lower(author) like :q or lower(isbn) like :q",
                            Book.class)
                    .setParameter("q", like)
                    .list();
        }
    }

    public List<Book> findLatest(int limit) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Book order by createdAt desc", Book.class)
                    .setMaxResults(limit)
                    .list();
        }
    }
}
