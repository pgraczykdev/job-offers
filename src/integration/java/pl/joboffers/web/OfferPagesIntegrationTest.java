package pl.joboffers.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;
import pl.joboffers.BaseIntegrationTest;
import pl.joboffers.domain.offer.OfferFacade;
import pl.joboffers.domain.offer.OfferRepository;
import pl.joboffers.domain.offer.dto.OfferRequestDto;
import pl.joboffers.domain.offer.dto.OfferResponseDto;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class OfferPagesIntegrationTest extends BaseIntegrationTest {

    @Autowired
    OfferFacade offerFacade;

    @Autowired
    OfferRepository offerRepository;

    @BeforeEach
    public void clearOffers() {
        offerRepository.deleteAll();
    }

    @Test
    public void should_show_offers_without_login() throws Exception {
        //given
        OfferResponseDto offer = saveOffer("Junior Java Developer", "https://example.com/offers/1");

        //when
        ResultActions offersPage = mockMvc.perform(get("/"));

        //then
        offersPage.andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("Junior Java Developer")))
                .andExpect(content().string(containsString("TestCompany")))
                .andExpect(content().string(containsString("5000 - 10000 PLN")))
                .andExpect(content().string(containsString("href=\"/job-offers/" + offer.id() + "\"")));
    }

    @Test
    public void should_show_message_when_there_are_no_offers() throws Exception {
        //given && when
        ResultActions offersPage = mockMvc.perform(get("/"));

        //then
        offersPage.andExpect(status().isOk())
                .andExpect(content().string(containsString("There are no job offers yet.")));
    }

    @Test
    public void should_show_offer_details_without_login() throws Exception {
        //given
        OfferResponseDto offer = saveOffer("Junior Java Developer", "https://example.com/offers/1");

        //when
        ResultActions detailsPage = mockMvc.perform(get("/job-offers/" + offer.id()));

        //then
        detailsPage.andExpect(status().isOk())
                .andExpect(content().string(containsString("Junior Java Developer")))
                .andExpect(content().string(containsString("href=\"https://example.com/offers/1\"")));
    }

    @Test
    public void should_not_link_to_offer_url_with_unsafe_scheme() throws Exception {
        //given
        OfferResponseDto offer = saveOffer("Junior Java Developer", "javascript:alert(1)");

        //when
        ResultActions detailsPage = mockMvc.perform(get("/job-offers/" + offer.id()));

        //then
        detailsPage.andExpect(status().isOk())
                .andExpect(content().string(not(containsString("href=\"javascript:"))));
    }

    @Test
    public void should_escape_html_in_offer() throws Exception {
        //given
        saveOffer("<script>alert(1)</script>", "https://example.com/offers/1");

        //when
        ResultActions offersPage = mockMvc.perform(get("/"));

        //then
        offersPage.andExpect(status().isOk())
                .andExpect(content().string(not(containsString("<script>alert(1)</script>"))));
    }

    @Test
    public void should_show_404_page_when_offer_does_not_exist() throws Exception {
        //given && when
        ResultActions detailsPage = mockMvc.perform(get("/job-offers/9999"));

        //then
        detailsPage.andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("Page not found")));
    }

    private OfferResponseDto saveOffer(String title, String offerUrl) {
        return offerFacade.saveOffer(OfferRequestDto.builder()
                .company("TestCompany")
                .title(title)
                .salary("5000 - 10000 PLN")
                .offerUrl(offerUrl)
                .build());
    }
}
