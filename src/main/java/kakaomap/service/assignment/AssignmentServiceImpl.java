package kakaomap.service.assignment;

import jakarta.transaction.Transactional;
import kakaomap.entity.Assignment;
import kakaomap.exception.assignment.NotFound;
import kakaomap.repository.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentServiceImpl(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Override
    public Assignment createAssignment(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    @Transactional
    @Override
    public void editAssignment(Long id, String assignmentName, LocalDateTime assignmentTime, String message) {
        Assignment assignment = findByIdWithPessimisticLock(id);
        assignment.update(assignmentName, assignmentTime, message);

    }

    @Override
    public Assignment findByIdWithPessimisticLock(Long id) {
        return assignmentRepository.findByIdWithPessimisticLock(id).orElseThrow(() -> new RuntimeException("과제를 찾을 수 없습니다."));
    }

    @Override
    public void deleteAssignment(Long id) {
        findByIdWithPessimisticLock(id);
        assignmentRepository.deleteById(id);
    }

    @Override
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

}
