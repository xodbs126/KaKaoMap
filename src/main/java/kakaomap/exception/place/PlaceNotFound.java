package kakaomap.exception.place;

import org.springframework.context.ApplicationContextException;

public class PlaceNotFound extends ApplicationContextException {
    public PlaceNotFound() {
        super("해당 장소를 찾을 수 없습니다.");

    }
}
