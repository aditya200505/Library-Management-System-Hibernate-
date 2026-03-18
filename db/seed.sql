USE library_db;

INSERT INTO users (username, password_hash, role, full_name, email, created_at)
VALUES
('superadmin', SHA2('super123', 256), 'SUPER_ADMIN', 'Super Admin', 'superadmin@library.local', NOW()),
('admin', SHA2('admin123', 256), 'ADMIN', 'Admin User', 'admin@library.local', NOW()),
('user', SHA2('user123', 256), 'USER', 'Library User', 'user@library.local', NOW());

INSERT INTO books (isbn, title, author, published_year, copies, created_at)
VALUES
('9780134685991', 'Effective Java', 'Joshua Bloch', 2018, 3, NOW()),
('9781492078005', 'Designing Data-Intensive Applications', 'Martin Kleppmann', 2017, 2, NOW());
