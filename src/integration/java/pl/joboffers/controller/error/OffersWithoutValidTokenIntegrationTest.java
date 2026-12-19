package pl.joboffers.controller.error;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.ResultActions;
import pl.joboffers.BaseIntegrationTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class OffersWithoutValidTokenIntegrationTest extends BaseIntegrationTest {

    @Test
    public void should_return_403_when_getting_single_offer_without_token() throws Exception {
        //given && when
        ResultActions performWithoutToken = mockMvc.perform(get("/offers/1"));

        //then
        performWithoutToken.andExpect(status().isForbidden());
    }

    @Test
    public void should_return_403_when_authorization_header_is_not_bearer() throws Exception {
        //given && when
        ResultActions performWithWrongHeader = mockMvc.perform(get("/offers").header("Authorization", "abc"));

        //then
        performWithWrongHeader.andExpect(status().isForbidden());
    }
}
