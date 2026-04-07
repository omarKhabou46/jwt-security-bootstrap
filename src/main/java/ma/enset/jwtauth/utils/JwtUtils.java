package ma.enset.jwtauth.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
    private final String SECRET = "a9f3c2e7d4b8f1a6c9e2b7d5f8a1c3e6b9d2f4a7c1e8b5d3f6a9c2e7b4d1f8a3";
    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
    private final long EXPIRATION_TIME = 1000 * 60 * 60;

    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUserName(String token) {
        Claims claims = extractClaims(token);
        return claims.getSubject();
    }

    public boolean validateToken(UserDetails userDetails, String token) {
        // j'ai ajouter userDetails ici par ce que generalement les gens verifier si le compte et enable
        // dans ce cas j'ai ajouter si le compte est active ou non
        return userDetails.isEnabled() && isTokenExpired(token);
    }

    public boolean isTokenExpired(String token) {
        Date expireDate  = extractClaims(token).getExpiration();
        Date now = new Date();
        return now.before(expireDate);
    }
}
