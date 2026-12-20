USE week16_book_cover;
-- 기본 데이터 2건
INSERT INTO items(title,owner,status,cover) VALUES
('JSP 첫걸음','김하나','전공','cover-01.svg'),
('데이터 이야기','이두나','교양','cover-02.svg');

-- 추가 데이터 10건 (검색 확인용: '자바' 2건, '첫걸음' 2건, '입문' 1건)
-- 이전에 위 2건을 이미 입력했다면 아래 INSERT만 실행한다.
-- 마지막 1건은 표지가 없는(NULL) 경우를 확인하기 위한 데이터다.
INSERT INTO items(title,owner,status,cover) VALUES
('자바 프로그래밍 기초','박세나','전공','cover-03.svg'),
('자바 웹 프로그래밍','최민준','전공','cover-04.svg'),
('MySQL 데이터베이스 입문','정유진','전공','cover-05.svg'),
('JSP와 서블릿 실전','김하나','전공','cover-06.svg'),
('알고리즘 첫걸음','한도윤','전공','cover-07.svg'),
('철학이 있는 하루','오세린','교양','cover-08.svg'),
('세계사 산책','윤지호','교양','cover-09.svg'),
('글쓰기의 기술','서하은','교양','cover-10.svg'),
('여행 영어 회화','강태오','기타','cover-11.svg'),
('사진 잘 찍는 법','임채원','기타',NULL);
