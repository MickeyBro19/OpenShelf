package com.mickey.LibraryManagementApplication.jwt;

import com.mickey.LibraryManagementApplication.entity.User;
import com.mickey.LibraryManagementApplication.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JWTService {
    private final UserRepository userRepository;
    @Value("${app.jwt.secret}")
    private String SecretKey;
    @Value("${app.jwt.expiration}")
    private Long ExpirationTime;

    public JWTService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SecretKey.getBytes());
    }

    public String extractUsername(String jwtToken) {
        return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(jwtToken).getPayload().getSubject();
    }

    public String generateToken(UserDetails user) {
        return Jwts.builder().subject(user.getUsername()).issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis() + ExpirationTime)).signWith(getSecretKey()).compact();
    }

    public boolean isTokenValid(String jwtToken, User user) {
        String username = extractUsername(jwtToken);
        return user.getUsername().equals(username) && ! isTokenExpired(jwtToken);
    }

    private boolean isTokenExpired(String jwtToken) {
        Date expiration = Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(jwtToken).getPayload().getExpiration();
        return expiration.before(new Date());
    }
}
