JavaFinal 제공 프로젝트 (2026-2 JAVA응용 기말고사)

1. 이 폴더를 영문·공백 없는 경로(예: C:\javaexam\JavaFinal)에 압축 해제합니다.
2. Eclipse: File > Import > Maven > Existing Maven Projects > JavaFinal 폴더 선택 > Finish
3. 프로젝트 우클릭 > Maven > Update Project
4. Properties > Targeted Runtimes: Apache Tomcat v10.1 선택
5. sql/01_schema.sql의 ①②③을 완성하여 Workbench 관리자(root) 연결에서 실행 (문항 2.1)
6. 시험지 문항의 코드를 각 파일의 ▶ 자리에 작성합니다.
7. Run As > Run on Server > Tomcat 10.1
   접속 주소: http://localhost:8080/JavaFinal/members

[제공·수정 금지] pom.xml, db.properties, DB.java, index.jsp, web.xml, style.css
[뼈대 제공] MemberDao.java, MemberServlet.java, list.jsp, form.jsp, sql/01_schema.sql
[직접 작성] Member.java
제출: 프로젝트 폴더(target 제외)를 "학번_이름.zip"으로 압축하여 제출합니다.
