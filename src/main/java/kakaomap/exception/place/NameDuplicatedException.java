package kakaomap.exception.place;

import org.springframework.context.ApplicationContextException;

public class NameDuplicatedException extends ApplicationContextException {
    public NameDuplicatedException() {
        super("동일한 이름의 장소가 등록되어있습니다.");
    }
}
