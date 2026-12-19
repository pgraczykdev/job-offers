package pl.joboffers.infrastructure.security.jwt;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("auth.jwt")
public record JwtConfigurationProperties(@NotBlank String secret, long expirationDays, String issuer) {
}
