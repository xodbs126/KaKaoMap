package kakaomap.service.member;


import kakaomap.entity.Member;
import kakaomap.exception.assignment.NotFound;
import kakaomap.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public MemberServiceImpl(MemberRepository memberRepository, PasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Member register(Member member) {
        existMemberByEmail(member.getEmail());
        Member savedMember = new Member(member.getName(), passwordEncoder.encode(member.getPassword()), member.getEmail(),member.getUserRole());
        return memberRepository.save(savedMember);
    }

    private void existMemberByEmail(String email) {
        if (memberRepository.existsByEmail(email)) {
            throw new RuntimeException("이미 가입된 이메일입니다.");
        }
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }

    @Override
    public Member findById(Long memberId) {
        return memberRepository.findById(memberId).orElseThrow(NotFound::new);
    }

    @Override
    public void login(String email, String password) {
        Member member = findByEmail(email);
        member.checkPassword(passwordEncoder.encode(password));
    }

    private Member findByEmail(String email) {
        return memberRepository.findByEmail(email).orElseThrow(NotFound::new);
    }


}
