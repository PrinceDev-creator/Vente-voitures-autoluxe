package com.formation.projet.vente_voitures.utils;

import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.service.UtilisateurService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Optional;

@Service
public class JwtService {

    private static final Logger logger = LoggerFactory.getLogger(JwtService.class);

    private static final String SECRET = "mysecretkeymysecretkeymysecretkey12345";

    private final UtilisateurService utilisateurService;

    public JwtService(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    private Key getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(String email, UtilisateurRole role) {
        return Jwts.builder()
                .subject(email)
                .claim("role", role.name())  // ← .name() fait la conversion en interne
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(getKey())
                .compact();
    }

    public UtilisateurRole extractRole(String token) {
        String role = Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role", String.class);

        return UtilisateurRole.valueOf(role); // ← "MANAGER" → UtilisateurRole.MANAGER
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUtilisateurId(String token) {
        Claims claims = extractAllClaims(token);
        logger.info("Claims : {}", claims);
        String email = claims.get("sub", String.class);
        logger.info("Email : {}", email);
        Optional<Utilisateur> utilisateur = utilisateurService.getByEmail(email);
        return utilisateur.get().getId().toString();
    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isTokenValid(String token, String email) {
        return extractEmail(token).equals(email);
    }
}