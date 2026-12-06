package taskmanagement.security;

import org.springframework.boot.context.properties.ConfigurationProperties;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

@ConfigurationProperties(prefix = "app.security.jwt")
public record RsaJwtKeys(
        RSAPublicKey publicKey,
        RSAPrivateKey privateKey
) {
}
