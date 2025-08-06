package kakaomap.dto.member;

import kakaomap.entity.Member;
import kakaomap.entity.UserRole;

public record RegisterDto(String name, String password, String email, UserRole userRole) {
    public Member dtoToEntity() {
        return new Member(name, password, email,userRole);
    }
}
