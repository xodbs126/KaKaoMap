package kakaomap.controller;

import kakaomap.service.place.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
// lombok.RequiredArgsConstructor 등 필요한 import 추가

@Controller
@RequiredArgsConstructor
@RequestMapping("/places")
public class PlaceViewController {

    private final PlaceService placeService;

    @GetMapping
    public String placesPage(Model model) {

        model.addAttribute("placeList", placeService.getAllPlace());
        return "places";
    }

    @GetMapping("/create")
    public String createPlacePage() {
        return "create-place";
    }
}