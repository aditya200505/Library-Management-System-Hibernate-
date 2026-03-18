package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.AdminPermission;
import org.example.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Optional;

public class AdminPermissionDao {

    public void save(AdminPermission permission) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(permission);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public Optional<AdminPermission> findByAdminAndAction(User admin, String action) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "from AdminPermission where admin = :admin and action = :action",
                            AdminPermission.class)
                    .setParameter("admin", admin)
                    .setParameter("action", action)
                    .uniqueResultOptional();
        }
    }
}
