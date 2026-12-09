# 단계별 콘솔 확인 코드 (워크북 3·5·6단계 화면)

워크북의 3·5·6단계 "실제 실행 결과" 화면을 만든 코드입니다. 프로젝트를 빌드한 뒤 클래스 경로에 `target/classes`와 MySQL Connector/J를 넣고 실행합니다.

```
javac -cp target/classes -d out ../tests/console/Step5.java
java  -cp out;target/classes;<mysql-connector-j-8.0.33.jar> Step5
```

- Step3: `DB.open()` 연결 확인 (DB 제품·버전, 계정, 매번 새 Connection인지)
- Step5: `Page`의 number / totalPages / offset / 번호 링크 범위
- Step6: `PostDAO.count / findAll / find` 결과

## 화면 캡처 환경
`assets/screens`의 "실제 실행 화면"은 이 저장소의 소스를 Tomcat 10.1.61 + MySQL 8.0.46(Ubuntu)에서 실행해 Chromium으로 캡처했습니다.
캡처 환경에서 Maven Central에 접속할 수 없어 JSTL은 Ubuntu 패키지(taglibs 1.2.5)를 Tomcat jakartaee-migration으로 변환해 사용했고,
JDBC 드라이버는 MariaDB Connector/J에 날짜 문자열 형식을 Connector/J 8.0.33과 같게 맞추는 어댑터를 붙여 사용했습니다. 애플리케이션 소스는 수정하지 않았습니다.
14단계 화면은 확장 과제(작성자 검색)를 구현한 별도 사본으로 캡처했으며 정답 소스는 저장소에 포함하지 않습니다.
