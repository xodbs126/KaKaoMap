package kakaomap.entity;


import jakarta.persistence.*;
import kakaomap.exception.member.PasswordNotCorrectException;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Entity
@Getter
public class Member extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String password;

    private String email;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    private List<MemberAssignment> memberAssignments = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    protected Member() {
    }

    public Member(String name, String password, String email,UserRole userRole) {
        this.name = name;
        this.password = password;
        this.email = email;
        this.userRole = userRole;
    }

    public void checkPassword(String password) {
        if (!password.equals(this.password)) {
            throw new PasswordNotCorrectException();
        }
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(this.userRole.getKey()));
    }

    public void addMemberAssignment(MemberAssignment memberAssignment) {
        this.memberAssignments.add(memberAssignment);
        if (memberAssignment.getMember() != this) {
            memberAssignment.saveMember(this);
        }
    }

}
