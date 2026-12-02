package airport.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TravelGuideController {

    @GetMapping("/travel-guide")
    public String getTravelGuide() {
        return "travel-guide";
    }
}
