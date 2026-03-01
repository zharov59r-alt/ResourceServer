package ResourceServer.config;

import ResourceServer.service.JwtAuthenticationConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationConverter converter;

    @Value("${keySetURI}")
    private String keySetUri;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return  http
                .oauth2ResourceServer(
                c -> c.jwt(
                        j -> j
                                .jwkSetUri(keySetUri)
                                .jwtAuthenticationConverter(converter)
                        )
                )
                .authorizeHttpRequests(c -> c.anyRequest().authenticated())
                .build();
    }

}
