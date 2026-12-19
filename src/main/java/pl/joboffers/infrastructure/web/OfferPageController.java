package pl.joboffers.infrastructure.web;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pl.joboffers.domain.offer.OfferFacade;
import pl.joboffers.domain.offer.dto.FindByIdRequestDto;

@Controller
@AllArgsConstructor
public class OfferPageController {

    private final OfferFacade facade;

    @GetMapping("/")
    public String offers(Model model) {
        model.addAttribute("offers", facade.findAllOffers());
        return "offers";
    }

    @GetMapping("/job-offers/{id}")
    public String offerDetails(@PathVariable Long id, Model model) {
        model.addAttribute("offer", facade.findOfferById(new FindByIdRequestDto(id)));
        return "offer-details";
    }
}
