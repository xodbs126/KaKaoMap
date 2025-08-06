package kakaomap.service.member;

import kakaomap.entity.Member;

import java.util.List;

public interface MemberService {
    Member register(Member member);

    List<Member> getAllMembers();

    void deleteMember(Long id);

    Member findById(Long memberId);

    void login(String email, String password);
}
