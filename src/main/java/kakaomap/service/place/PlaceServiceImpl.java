package kakaomap.service.place;

import jakarta.transaction.Transactional;
import kakaomap.entity.Address;
import kakaomap.entity.Place;
import kakaomap.exception.place.NameDuplicatedException;
import kakaomap.exception.place.PlaceNotFound;
import kakaomap.repository.PlaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaceServiceImpl implements PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceServiceImpl(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    @Transactional
    @Override
    public Place createPlace(String placeName, Address address) {
        existByName(placeName);
        Place place = new Place(placeName, address);

        return placeRepository.save(place);
    }

    @Override
    public List<Place> getAllPlace() {
        return placeRepository.findAll();
    }

    @Override
    public void deletePlace(Long id) {
        findById(id);
        placeRepository.deleteById(id);
    }

    private void findById(Long id) {
        placeRepository.findById(id).orElseThrow(PlaceNotFound::new);
    }


    private void existByName(String placeName) {
        Optional<Place> place = Optional.ofNullable(placeRepository.findByPlaceName(placeName));
        if (place.isPresent()) {
            throw new NameDuplicatedException();
        }
    }

}
