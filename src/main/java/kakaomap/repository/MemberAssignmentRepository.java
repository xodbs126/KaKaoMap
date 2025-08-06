package kakaomap.repository;

import kakaomap.entity.Assignment;
import kakaomap.entity.Member;
import kakaomap.entity.MemberAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberAssignmentRepository extends JpaRepository<MemberAssignment, Long> {

    Optional<MemberAssignment> findByMemberAndAssignment(Member member, Assignment assignment);

    List<MemberAssignment> getAllByMember(Member member);
}
