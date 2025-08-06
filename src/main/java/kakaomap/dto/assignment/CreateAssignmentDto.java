package kakaomap.dto.assignment;

import kakaomap.entity.Assignment;

import java.time.LocalDateTime;

public record CreateAssignmentDto(String assignmentName, LocalDateTime assignmentTime, String message,Long maxAttendees) {

    public Assignment dtoConvertEntity() {
        return new Assignment(assignmentName, assignmentTime, message,maxAttendees);
    }
}
