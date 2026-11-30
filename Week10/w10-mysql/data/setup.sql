-- Run in MySQL Workbench as a local administrator. Do not drop existing databases.
CREATE DATABASE IF NOT EXISTS javaapp_week10_portal
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_as_cs;
USE javaapp_week10_portal;
CREATE TABLE IF NOT EXISTS members (
    user_id VARCHAR(40) PRIMARY KEY,
    display_name VARCHAR(50) NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS learning_items (
    item_id INT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    sort_order INT NOT NULL
);
CREATE TABLE IF NOT EXISTS learning_progress (
    user_id VARCHAR(40) NOT NULL,
    item_id INT NOT NULL,
    status ENUM('NOT_STARTED', 'IN_PROGRESS', 'COMPLETED') NOT NULL DEFAULT 'NOT_STARTED',
    PRIMARY KEY (user_id, item_id),
    FOREIGN KEY (user_id) REFERENCES members(user_id),
    FOREIGN KEY (item_id) REFERENCES learning_items(item_id)
);
-- PBKDF2 seed hashes for classroom accounts; registration generates a random salt.
INSERT IGNORE INTO members(user_id, display_name, class_name, password_hash) VALUES
('student', 'JAVA 학습자', 'JAVA A반', 'pbkdf2$210000$dzEwLXNlZWQtc3R1ZGVudA==$FJqjy+d9bAodCkTQQt02jx8nqC9dfL52INMU3V58+bQ='),
('learner2', '두번째 학습자', 'JAVA B반', 'pbkdf2$210000$dzEwLXNlZWQtc2Vjb25kIQ==$q+bw0pLLtQvMiQwE1n0mlH5O83cvnLzoxkXYsLaM9QY=');
INSERT IGNORE INTO learning_items VALUES
(1, 'JSP 기본 구조', 'JSP 지시어와 화면 구성', 1),
(2, 'Servlet과 요청', 'GET/POST와 Parameter 처리', 2),
(3, 'Session과 로그인', '인증 상태와 로그아웃', 3);
INSERT IGNORE INTO learning_progress VALUES
('student', 1, 'COMPLETED'), ('student', 2, 'IN_PROGRESS'), ('student', 3, 'NOT_STARTED'),
('learner2', 1, 'NOT_STARTED'), ('learner2', 2, 'NOT_STARTED'), ('learner2', 3, 'NOT_STARTED');
CREATE USER IF NOT EXISTS 'week10_app'@'localhost' IDENTIFIED BY 'Week10_db!2026';
GRANT SELECT, INSERT ON javaapp_week10_portal.members TO 'week10_app'@'localhost';
GRANT SELECT ON javaapp_week10_portal.learning_items TO 'week10_app'@'localhost';
GRANT SELECT, INSERT ON javaapp_week10_portal.learning_progress TO 'week10_app'@'localhost';
SELECT VERSION() AS mysql_version;
SELECT user_id, display_name, class_name FROM members ORDER BY user_id;
SELECT * FROM learning_items ORDER BY sort_order;
SELECT * FROM learning_progress ORDER BY user_id, item_id;
-- INSERT IGNORE preserves existing rows on re-run; existing account passwords are not reset.
