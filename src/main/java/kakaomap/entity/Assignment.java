package kakaomap.entity;


import jakarta.persistence.*;
import kakaomap.exception.assignment.maxAttendeesException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
public class Assignment extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String assignmentName;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id")
    private Place place;

    private LocalDateTime assignmentTime;
    private String message;


    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<MemberAssignment> memberAssignments = new ArrayList<>();

    private Long maxAttendees;

    protected Assignment() {
    }

    public Assignment(String assignmentName, LocalDateTime assignmentTime, String message,Long maxAttendees) {
        this.assignmentName = assignmentName;
        this.assignmentTime = assignmentTime;
        this.message = message;
        this.maxAttendees = maxAttendees;
    }

    public void addMemberAssignment(MemberAssignment memberAssignment) {
        if (this.memberAssignments.size() > maxAttendees) {
            throw new maxAttendeesException();
        }
        this.memberAssignments.add(memberAssignment);
        if (memberAssignment.getAssignment() != this) {
            memberAssignment.saveAssignment(this);
        }
    }

    public void update(String assignmentName, LocalDateTime assignmentTime, String message) {
        if (assignmentName != null) {
            this.assignmentName = assignmentName;
        }
        if (assignmentTime != null) {
            this.assignmentTime = assignmentTime;
        }
        if (message != null) {
            this.message = message;
        }

    }
}
