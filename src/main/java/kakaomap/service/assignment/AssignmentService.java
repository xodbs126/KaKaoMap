package kakaomap.service.assignment;

import kakaomap.entity.Assignment;

import java.time.LocalDateTime;
import java.util.List;

public interface AssignmentService {
    Assignment createAssignment(Assignment assignment);

    void editAssignment(Long id, String assignmentName, LocalDateTime assignmentTime, String message);

    Assignment findByIdWithPessimisticLock(Long id);

    void deleteAssignment(Long id);

    List<Assignment> getAllAssignments();
}
