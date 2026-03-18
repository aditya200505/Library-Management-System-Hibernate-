package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.AdminRequest;
import org.example.entity.RequestStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AdminRequestDao {

    public void save(AdminRequest request) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(request);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public List<AdminRequest> findPending() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from AdminRequest where status = :status order by createdAt desc",
                            AdminRequest.class)
                    .setParameter("status", RequestStatus.PENDING)
                    .list();
        }
    }

    public AdminRequest findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(AdminRequest.class, id);
        }
    }

    public void update(AdminRequest request) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(request);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
}
