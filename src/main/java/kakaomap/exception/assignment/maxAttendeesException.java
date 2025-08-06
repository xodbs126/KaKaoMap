package kakaomap.exception.assignment;

import org.springframework.context.ApplicationContextException;

public class maxAttendeesException extends ApplicationContextException {
    public maxAttendeesException() {
        super("인원 초과입니다.");
    }
}
