package org.example.config;

import org.hibernate.SessionFactory;
import org.example.entity.AdminPermission;
import org.example.entity.AdminRequest;
import org.example.entity.Book;
import org.example.entity.User;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * Bootstraps a singleton SessionFactory using hibernate.cfg.xml.
 */
public final class HibernateUtil {
    private static SessionFactory sessionFactory;

    private HibernateUtil() {
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                sessionFactory = buildSessionFactory();
            } catch (Exception e) {
                throw new IllegalStateException("SessionFactory initialization failed", e);
            }
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    private static SessionFactory buildSessionFactory() {
        Configuration configuration = new Configuration().configure();
        registerEntities(configuration);
        applyOverrides(configuration);
        if (isH2Preferred()) {
            applyH2Defaults(configuration);
        }
        return buildSessionFactory(configuration);
    }

    private static SessionFactory buildSessionFactory(Configuration configuration) {
        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .build();
        return configuration.buildSessionFactory(serviceRegistry);
    }

    private static void applyOverrides(Configuration configuration) {
        overrideProperty(configuration, "hibernate.connection.url", false,
                "DB_URL", "db.url");
        overrideProperty(configuration, "hibernate.connection.username", false,
                "DB_USERNAME", "DB_USER", "db.username");
        overrideProperty(configuration, "hibernate.connection.password", true,
                "DB_PASSWORD", "db.password");
        overrideProperty(configuration, "hibernate.connection.driver_class", false,
                "DB_DRIVER", "db.driver");
        overrideProperty(configuration, "hibernate.dialect", false,
                "DB_DIALECT", "db.dialect");
    }

    private static void registerEntities(Configuration configuration) {
        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(Book.class);
        configuration.addAnnotatedClass(AdminRequest.class);
        configuration.addAnnotatedClass(AdminPermission.class);
    }

    private static void overrideProperty(Configuration configuration,
                                         String propertyKey,
                                         boolean allowEmpty,
                                         String... keys) {
        for (String key : keys) {
            String value = readSetting(key, allowEmpty);
            if (value != null) {
                configuration.setProperty(propertyKey, value);
                return;
            }
        }
    }

    private static String readSetting(String key, boolean allowEmpty) {
        String value = System.getProperty(key);
        if (value != null) {
            if (allowEmpty) {
                return value;
            }
            String trimmed = value.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        value = System.getenv(key);
        if (value != null) {
            if (allowEmpty) {
                return value;
            }
            String trimmed = value.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return null;
    }

    private static boolean isH2Preferred() {
        String mode = firstNonNullSetting(false, "DB_MODE", "db.mode");
        if (mode != null && "h2".equalsIgnoreCase(mode.trim())) {
            return true;
        }
        String flag = firstNonNullSetting(false, "DB_USE_H2", "db.use_h2");
        return isTruthy(flag);
    }

    private static boolean isTruthy(String value) {
        if (value == null) {
            return false;
        }
        String normalized = value.trim().toLowerCase();
        return normalized.equals("true") || normalized.equals("1") || normalized.equals("yes") || normalized.equals("y");
    }

    private static String firstNonNullSetting(boolean allowEmpty, String... keys) {
        for (String key : keys) {
            String value = readSetting(key, allowEmpty);
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private static void applyH2Defaults(Configuration configuration) {
        configuration.setProperty("hibernate.connection.driver_class", "org.h2.Driver");
        configuration.setProperty("hibernate.connection.url",
                "jdbc:h2:mem:library_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_UPPER=false");
        configuration.setProperty("hibernate.connection.username", "sa");
        configuration.setProperty("hibernate.connection.password", "");
        configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
    }
}
