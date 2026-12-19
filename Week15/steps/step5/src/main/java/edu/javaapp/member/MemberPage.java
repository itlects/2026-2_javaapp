package edu.javaapp.member;

import java.util.List;

// 한 페이지에 보여 줄 회원 목록과 페이지 계산 결과를 함께 담는다.
public record MemberPage(List<Member> members, String keyword, int page, int size, long total) {
    public int totalPages() {
        return (int) Math.max(1, (total + size - 1) / size);
    }
    public boolean hasPrevious() {
        return page > 0;
    }
    public boolean hasNext() {
        return (long) (page + 1) * size < total;
    }
}
