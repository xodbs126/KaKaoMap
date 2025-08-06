package kakaomap.dto.assignment;

import java.time.LocalDateTime;

public record EditAssignmentDto(String assignmentName, LocalDateTime assignmentTime, String message) {
}
