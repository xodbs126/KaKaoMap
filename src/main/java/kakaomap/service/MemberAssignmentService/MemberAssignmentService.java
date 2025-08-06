package kakaomap.service.MemberAssignmentService;

import kakaomap.entity.MemberAssignment;

import java.util.List;

public interface MemberAssignmentService {
    MemberAssignment linkMemberAndAssignment(Long memberId, Long assignmentId);

    void deleteMemberAssignment(Long memberId, Long assignmentId);

    List<MemberAssignment> viewAssignment(Long memberId);
}
