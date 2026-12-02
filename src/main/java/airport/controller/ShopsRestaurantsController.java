package airport.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ShopsRestaurantsController {

    @GetMapping("shops-restaurants")
    public String getShopsRestaurantsPage() {
        return "shops-restaurants";
    }
}
