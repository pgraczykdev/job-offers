package pl.joboffers.infrastructure.security.jwt;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class JwtConfigurationPropertiesTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(TestConfiguration.class)
            .withPropertyValues("auth.jwt.expirationDays=30", "auth.jwt.issuer=Job Offers");

    @Test
    public void should_fail_on_startup_when_secret_is_blank() {
        contextRunner.withPropertyValues("auth.jwt.secret=")
                .run(context -> assertThat(context).hasFailed());
    }

    @Test
    public void should_start_when_secret_is_given() {
        contextRunner.withPropertyValues("auth.jwt.secret=secret")
                .run(context -> assertThat(context).hasNotFailed());
    }

    @EnableConfigurationProperties(JwtConfigurationProperties.class)
    static class TestConfiguration {
    }
}
