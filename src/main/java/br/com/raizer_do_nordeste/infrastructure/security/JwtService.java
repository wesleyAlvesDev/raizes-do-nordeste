package br.com.raizer_do_nordeste.infrastructure.security;

import br.com.raizer_do_nordeste.application.dto.auth.TokenResult;
import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.domain.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.expiration-seconds}")
    private long expirationSeconds;

    @Value("${jwt.secret-key}")
    private String SECRET_KEY;

    public TokenResult generateToken(User user) {
        Instant now = Instant.now();
        Instant expirationDate = now.plusSeconds(expirationSeconds);


        Map<String, Object> claims = new HashMap<String, Object>();

        for (Role role : user.getRoles()) {
            claims.put(role.getName(), role);
        }

        String token = Jwts.builder()
                .setSubject(user.getEmail())
                .claim("roles", user.getRoles().stream().map(Role::getName).toList())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expirationDate))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                .compact();

        return new TokenResult(token, expirationDate.getEpochSecond());
    }

    public String extractUsername(String token) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public List<String> extractRoles(String token) {

        Claims claims = extractAllClaims(token);

        Object roles = claims.get("roles");

        if (roles instanceof List<?>) {
            return ((List<?>) roles)
                    .stream()
                    .map(Object::toString)
                    .toList();
        }

        return List.of();
    }

    public Claims extractAllClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
