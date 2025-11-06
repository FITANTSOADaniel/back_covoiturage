package com.example.demo.Security;

import com.example.demo.user.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    // 🔒 Clé secrète : à stocker dans application.properties plus tard
    private static final String SECRET_KEY = "Jozo9nko9ufJJE6fJDhFRuuT8r3!JkE9xLmNq2vYbC5pZsA1dH4tRg";

    // Génère la clé de signature JWT
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // ✅ Génération d’un token sans expiration, avec email comme identifiant principal
    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("name", user.getName());// si ton User a un champ role

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getEmail())  // "sub" = email
                .setIssuedAt(new Date())
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Récupère toutes les informations (claims) depuis un token
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ✅ Récupère l’email (subject)
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    // ✅ Vérifie si le token correspond bien à l'utilisateur
    public boolean validateToken(String token, String email) {
        final String tokenEmail = extractEmail(token);
        return tokenEmail.equals(email);
    }
}
