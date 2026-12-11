-- 예제 2 · 강의자료 3.3: DB에서 검색 결과 2페이지 조회 (MySQL Workbench에서 실행)
-- 먼저 database/01_schema.sql, 02_seed.sql을 실행해 두어야 합니다.
USE javaapp12;

SELECT COUNT(*) AS total FROM posts;                          -- 기대: 23
SELECT COUNT(*) AS mvc_total FROM posts WHERE title LIKE '%MVC%';  -- 기대: 12

SELECT id, title
FROM posts
WHERE title LIKE '%MVC%'
ORDER BY id DESC
LIMIT 5 OFFSET 5;                                             -- 기대: 13, 11, 9, 7, 5

-- 바꿔 보기: OFFSET을 0, 10으로 바꾸면 1페이지, 3페이지가 나온다.
