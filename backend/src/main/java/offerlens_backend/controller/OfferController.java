
package offerlens_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OfferController {

    @GetMapping("/api/offers")
    public String getOffers() {
        return "Welcome to OfferLens! Backend is working.";
    }
}
