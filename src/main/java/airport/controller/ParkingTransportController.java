package airport.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ParkingTransportController {

    @GetMapping("parking-transport")
    public String getParkingTransportPage() {
        return "parking-transport";
    }
}
