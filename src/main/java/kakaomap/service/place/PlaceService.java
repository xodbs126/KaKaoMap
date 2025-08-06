package kakaomap.service.place;

import kakaomap.entity.Address;
import kakaomap.entity.Place;

import java.util.List;

public interface PlaceService {
    Place createPlace(String placeName, Address address);

    List<Place> getAllPlace();

    void deletePlace(Long id);
}
