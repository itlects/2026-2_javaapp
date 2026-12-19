package edu.javaapp.member;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class MemberService {
    private final MemberDao dao;

    public MemberService(MemberDao dao) {
        this.dao = dao;
    }

    public static final int PAGE_SIZE = 5;

    public MemberPage search(String keyword, int page) {
        String q = keyword == null ? "" : keyword.strip();
        long total = dao.count(q);
        return new MemberPage(dao.search(q, page * PAGE_SIZE, PAGE_SIZE), q, page, PAGE_SIZE, total);
    }

    public Member get(long id) {
        return dao.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."));
    }

    @Transactional
    public void create(MemberForm form) {
        normalize(form);
        dao.insert(form);
    }

    @Transactional
    public void update(long id, MemberForm form) {
        get(id);
        normalize(form);
        dao.update(id, form);
    }

    @Transactional
    public void delete(long id) {
        if (dao.delete(id) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다.");
        }
    }

    private void normalize(MemberForm form) {
        form.setName(form.getName().strip());
        form.setEmail(form.getEmail().strip().toLowerCase(java.util.Locale.ROOT));
        form.setPhone(form.getPhone().strip());
    }
}
