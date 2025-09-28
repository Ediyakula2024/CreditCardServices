package com.example.User_Service_CreditCard.SecurityConfig;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "MySuperSecretKeyThatIsAtLeast32CharsLong!!!";
    private static final SecretKey secret = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

    // Generate JWT token with email and roles
    public String generateToken(String email, String roles) {
        return Jwts.builder()
                .setSubject(email)
                .claim("roles", roles) // add roles in claims
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(secret, SignatureAlgorithm.HS256)
                .compact();
    }

    // Extract email/username from token
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // Extract roles from token
    public String extractRoles(String token) {
        return (String) getClaims(token).get("roles");
    }

    // Validate token with email
    public boolean validateToken(String token, String username) {
        return extractUsername(token).equals(username) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secret)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
