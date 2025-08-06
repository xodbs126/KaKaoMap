package kakaomap.service.MemberAssignmentService;

import jakarta.transaction.Transactional;
import kakaomap.entity.Assignment;
import kakaomap.entity.Member;
import kakaomap.entity.MemberAssignment;
import kakaomap.exception.assignment.NotFound;
import kakaomap.repository.MemberAssignmentRepository;
import kakaomap.service.assignment.AssignmentService;
import kakaomap.service.member.MemberService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberAssignmentServiceImpl implements MemberAssignmentService {

    private final MemberService memberService;
    private final AssignmentService assignmentService;
    private final MemberAssignmentRepository memberAssignmentRepository;

    public MemberAssignmentServiceImpl(MemberService memberService, AssignmentService assignmentService, MemberAssignmentRepository memberAssignmentRepository) {
        this.memberService = memberService;
        this.assignmentService = assignmentService;
        this.memberAssignmentRepository = memberAssignmentRepository;
    }

    @Transactional
    @Override
    public MemberAssignment linkMemberAndAssignment(Long memberId, Long assignmentId) {
        Member member = memberService.findById(memberId);

        Assignment assignment = assignmentService.findByIdWithPessimisticLock(assignmentId);

        assignment.addMemberAssignment(new MemberAssignment(member, assignment));

        return memberAssignmentRepository.save(new MemberAssignment(member, assignment));
    }

    @Transactional
    @Override
    public void deleteMemberAssignment(Long memberId, Long assignmentId) {
        Member member = memberService.findById(memberId);
        Assignment assignment = assignmentService.findByIdWithPessimisticLock(assignmentId);
        MemberAssignment memberAssignment = findMemberAssignment(member, assignment);
        memberAssignment.disconnect();
        memberAssignmentRepository.delete(memberAssignment);
    }

    @Transactional
    @Override
    public List<MemberAssignment> viewAssignment(Long memberId) {
        return memberAssignmentRepository.getAllByMember(memberService.findById(memberId));
    }

    public MemberAssignment findMemberAssignment(Member member, Assignment assignment) {
        return memberAssignmentRepository.findByMemberAndAssignment(member, assignment).orElseThrow(NotFound::new);
    }

}
