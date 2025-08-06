package kakaomap.exception.assignment;


public class NotFound extends RuntimeException {
    public NotFound() {
        super("해당 약속을 찾을 수 없습니다.");
    }
}

