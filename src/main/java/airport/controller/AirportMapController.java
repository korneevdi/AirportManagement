package airport.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AirportMapController {

    @GetMapping("/airport-map")
    public String getAirportMap() {
        return "airport-map";
    }
}
