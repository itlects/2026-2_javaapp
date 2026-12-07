JavaFinal 제공 프로젝트 (2026-2 JAVA응용 기말고사)

1. 이 폴더를 영문·공백 없는 경로(예: C:\javaexam\JavaFinal)에 압축 해제합니다.
2. Eclipse: File > Import > Maven > Existing Maven Projects > JavaFinal 폴더 선택 > Finish
3. 프로젝트 우클릭 > Maven > Update Project
4. Properties > Targeted Runtimes: Apache Tomcat v10.1 선택
5. sql/01_schema.sql의 /* ▶ 2.1 ① */ ~ ③ 빈칸을 채워 Workbench root 연결(root / 1234)에서 실행 (문항 2.1)
6. 각 파일의 /* ▶ 문항 번호 */ 빈칸을 시험지 문항의 정답으로 바꾸고,
   「직접 작성」 주석 자리(2.3 ④ findById, 2.4 ⑤ insert, 3.5 ④ 삭제 처리)에 코드를 작성합니다.
   빈칸을 모두 채우기 전에는 컴파일 오류가 표시되는 것이 정상입니다.
   빈칸 찾기: Eclipse에서 Ctrl+H > File Search > Containing text에 ▶ 입력
7. Run As > Run on Server > Tomcat 10.1
   접속 주소: http://localhost:8080/JavaFinal/members

[수정 금지] pom.xml, db.properties, DB.java, index.jsp, web.xml, style.css
[빈칸 채우기] Member.java, MemberDao.java, MemberServlet.java, list.jsp, form.jsp, sql/01_schema.sql
제출: 시험지 「5. 결과 제출」에 따라 Google 폼으로 제출합니다.
