package edu.javaapp;

// DTO: DB의 items 테이블 한 행을 DAO → Servlet → JSP로 전달한다.
// JSP의 ${item.title}은 getTitle()을 호출하므로 getter가 있는 클래스로 만든다.
public class Item {
    private final long id;
    private final String title;
    private final String owner;
    private final String status;
    private final String cover;   // 표지 이미지 파일명 (없으면 null)

    public Item(long id, String title, String owner, String status, String cover) {
        this.id = id;
        this.title = title;
        this.owner = owner;
        this.status = status;
        this.cover = cover;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getOwner() { return owner; }
    public String getStatus() { return status; }
    public String getCover() { return cover; }
}
