package airport.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BaggageLostAndFoundController {

    @GetMapping("baggage-lost-and-found")
    public String getBaggageLostAndFoundPage() {
        return "baggage-lost-and-found";
    }
}
