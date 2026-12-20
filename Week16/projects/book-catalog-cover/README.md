# book-catalog-cover — 워크북 5: 도서 표지 이미지 표시

워크북 1(book-catalog)을 확장해 도서마다 표지 이미지를 화면에 보여 준다.

- 표지 파일: `src/main/webapp/images/covers/` (cover-01.svg ~ cover-12.svg, 표지 없음용 no-cover.svg)
- DB: `week16_book_cover.items`에 `cover VARCHAR(100) NULL` 컬럼 추가 (파일명만 저장)
- 등록·수정 화면에서 표지 파일을 선택하고, 목록 카드 왼쪽에 표지를 표시한다.
- 서버는 `images/covers` 폴더에 실제로 있는 파일명만 저장한다(경로 조작 방지).

실행: `sql/schema.sql` → (javaapp16 계정에 `week16_book_cover` 권한 부여) → `sql/seed.sql` → `src/main/resources/db.properties`의 password 수정 → Tomcat 10.1에서 실행 → `http://localhost:8080/book-catalog-cover/items`

자세한 절차는 노션 워크북 5 참고.
