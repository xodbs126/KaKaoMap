package kakaomap.repository;

import io.lettuce.core.dynamic.annotation.Param;
import jakarta.persistence.LockModeType;
import kakaomap.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM Assignment a WHERE a.id = :id")
    Optional<Assignment> findByIdWithPessimisticLock(@Param("id") Long id);

    @Query("SELECT a FROM Assignment a LEFT JOIN FETCH a.memberAssignments WHERE a.id = :id")
    Optional<Assignment> findByIdWithMemberAssignments(@Param("id") Long id);

}