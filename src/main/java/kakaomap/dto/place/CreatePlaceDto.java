package kakaomap.dto.place;

import kakaomap.entity.Address;

public record CreatePlaceDto(String placeName, Address address) {
}
