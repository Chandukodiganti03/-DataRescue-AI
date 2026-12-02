
package com.datarescue.auth;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import com.nimbusds.jose.JWSHeader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.datarescue.entity.User;
import com.datarescue.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    @Value("${app.jwt.expiration-minutes:60}")
    private long expirationMinutes;

    @Value("${app.admin.email}")
    private String adminEmail;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtEncoder jwtEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
    }

    @Transactional
    public Map<String, Object> register(String displayName, String email, String rawPassword) {

        String normalizedEmail = email.trim().toLowerCase();

        if (normalizedEmail.equalsIgnoreCase(adminEmail.trim())) {
    throw new ResponseStatusException(
            HttpStatus.FORBIDDEN,
            "This email is reserved for the administrator."
    );
}

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email is already registered.");
        }

        User user = new User();
        user.setDisplayName(displayName.trim());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(rawPassword));

        user.setRole(User.Role.USER);

        userRepository.save(user);

        return login(normalizedEmail, rawPassword);
    }

    public Map<String, Object> login(String email, String rawPassword) {

        String normalizedEmail = email.trim().toLowerCase();

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password."));

        if (!user.isEnabled() || !passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        Instant now = Instant.now();
        Instant expiresAt = now.plus(expirationMinutes, ChronoUnit.MINUTES);

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("datarescue-ai")
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(user.getEmail())
                .claim("uid", user.getId())
                .claim("roles", user.getRole().name())
                .build();

       JWSHeader header = new JWSHeader(com.nimbusds.jose.JWSAlgorithm.HS256);

        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(
                org.springframework.security.oauth2.jwt.JwsHeader.with(MacAlgorithm.HS256).build(),
                claims
                )).getTokenValue();

        return Map.of(
                "token", token,
                "tokenType", "Bearer",
                "expiresAt", expiresAt.toString(),
                "user", Map.of(
                        "id", user.getId(),
                        "displayName", user.getDisplayName(),
                        "email", user.getEmail(),
                        "role", user.getRole().name()
                )
        );
    }
}
