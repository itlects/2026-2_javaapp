-- 기말고사 문항 2.1: /* ▶ 2.1 ① */ ~ /* ▶ 2.1 ③ */ 빈칸을 채운 뒤 MySQL Workbench의 root 연결에서 한 번 실행합니다.
-- 기존 DB는 삭제하지 않습니다.
CREATE DATABASE IF NOT EXISTS javaapp_week11
    CHARACTER SET /* ▶ 2.1 ① */ COLLATE utf8mb4_0900_ai_ci;
USE javaapp_week11;
CREATE TABLE IF NOT EXISTS members (
    id BIGINT NOT NULL /* ▶ 2.1 ② */ PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(120) NOT NULL /* ▶ 2.1 ③ */,
    phone VARCHAR(20) NOT NULL DEFAULT '',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO members (name, email, phone)
SELECT '김자바', 'java@example.com', '010-1111-2222'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='java@example.com');
INSERT INTO members (name, email, phone)
SELECT '이서블릿', 'servlet@example.com', '010-3333-4444'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='servlet@example.com');
SELECT * FROM members ORDER BY id;
