-- 15주차 추가 예제 데이터: 검색·페이징 확인용 5명 (여러 번 실행해도 중복 없음)
USE javaapp14;
INSERT INTO members(name, email, phone)
SELECT '이스프링', 'spring@example.com', '010-5555-6666'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='spring@example.com');
INSERT INTO members(name, email, phone)
SELECT '박마이', 'mysql@example.com', '010-7777-8888'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='mysql@example.com');
INSERT INTO members(name, email, phone)
SELECT '최타임', 'thyme@example.com', '010-1212-3434'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='thyme@example.com');
INSERT INTO members(name, email, phone)
SELECT '정자바', 'java2@example.com', '010-5656-7878'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='java2@example.com');
INSERT INTO members(name, email, phone)
SELECT '한검색', 'search@example.com', '010-9090-1010'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='search@example.com');
SELECT COUNT(*) AS total FROM members;
