package kakaomap.exception.member;

import org.springframework.context.ApplicationContextException;

public class PasswordNotCorrectException extends ApplicationContextException {
    public PasswordNotCorrectException() {
        super("비밀번호가 틀렸습니다");

    }
}
