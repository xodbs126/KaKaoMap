package kakaomap.controller;

import kakaomap.dto.place.CreatePlaceDto;
import kakaomap.entity.Address;
import kakaomap.entity.Place;
import kakaomap.service.place.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/places")
public class PlaceController {

    private final PlaceService placeService;

    @PostMapping
    public Place createPlace(@RequestBody CreatePlaceDto createPlaceDto) {
        String placeName = createPlaceDto.placeName();
        Address address = createPlaceDto.address();
        return placeService.createPlace(placeName, address);
    }

    @GetMapping
    public List<Place> getAllPlace() {
        return placeService.getAllPlace();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlace(@PathVariable Long id) {
        placeService.deletePlace(id);
        return ResponseEntity.ok().build();
    }
}