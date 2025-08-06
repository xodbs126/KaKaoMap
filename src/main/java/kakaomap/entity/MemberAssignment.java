package kakaomap.entity;

import jakarta.persistence.*;

@Entity
public class MemberAssignment {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    protected MemberAssignment() {
    }

    public MemberAssignment(Member member, Assignment assignment) {
        this.member = member;
        this.assignment = assignment;

        member.addMemberAssignment(this);
        assignment.addMemberAssignment(this);
    }

    public static MemberAssignment save(Member member, Assignment assignment) {

        return new MemberAssignment(member, assignment);
    }

    public void disconnect() {
        this.member.getMemberAssignments().remove(this);
        this.assignment.getMemberAssignments().remove(this);
    }

    public Long getId() {
        return id;
    }

    public Member getMember() {
        return member;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public void saveMember(Member member) {
        this.member = member;
    }

    public void saveAssignment(Assignment assignment) {
        this.assignment = assignment;
    }
}