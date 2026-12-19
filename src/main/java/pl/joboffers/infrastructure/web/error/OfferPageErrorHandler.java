package pl.joboffers.infrastructure.web.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import pl.joboffers.domain.offer.OfferNotFoundException;
import pl.joboffers.infrastructure.web.OfferPageController;

@ControllerAdvice(basePackageClasses = OfferPageController.class)
public class OfferPageErrorHandler {

    @ExceptionHandler(OfferNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleOfferNotFound() {
        return "error/404";
    }
}
