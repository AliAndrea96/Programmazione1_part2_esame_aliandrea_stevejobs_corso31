package com.dsbd.project.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders; // Necessario per decodificare il segreto
import io.jsonwebtoken.security.Keys; // Necessario per creare la chiave Key
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails; // Per la validazione
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtils {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);

    // Usa il segreto definito in application.properties (jwt.secret). Se non è Base64, lo usiamo come UTF-8 bytes.
    @Value("${jwt.secret}")
    private String jwtSecret;

    // Usa il tempo di scadenza definito in application.properties (jwt.expiration)
    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    // Usa il tempo di scadenza del refresh token (jwt.refreshExpiration)
    @Value("${jwt.refreshExpiration}")
    private long jwtRefreshExpirationMs;


    // *************************************************************
    // METODI DI GENERAZIONE TOKEN (Chiamati da ProjectUserService)
    // *************************************************************

    /**
     * Genera l'Access Token (breve scadenza)
     */
    public String generateJwtToken(String username) {
        return generateToken(username, jwtExpirationMs);
    }

    /**
     * Genera il Refresh Token (lunga scadenza)
     */
    public String generateRefreshToken(String username) {
        return generateToken(username, jwtRefreshExpirationMs);
    }

    // Metodo privato comune per la generazione del token
    private String generateToken(String username, long expirationMs) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + expirationMs))
                // Usa la chiave generata dal segreto
                .signWith(key(), SignatureAlgorithm.HS512)
                .compact();
    }

    // *************************************************************
    // METODI UTILITY PER ESTRAZIONE E VALIDAZIONE
    // *************************************************************

    // Genera la chiave Key a partire dalla stringa segreta, come richiesto dalla sintassi moderna
    private Key key() {
        try {
            return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
        } catch (IllegalArgumentException e) {
            // Non Base64: usa i byte diretti (compatibile con segreti semplici)
            return Keys.hmacShaKeyFor(jwtSecret.getBytes());
        }
    }

    public String getUserNameFromJwtToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    // Metodo generico per estrarre il claim
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    private Claims getAllClaimsFromToken(String token) {
        // Sintassi moderna: usa parserBuilder() e la chiave Key()
        return Jwts.parserBuilder()
                .setSigningKey(key()) // Usa Key generata
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Metodo di validazione (semplificato per essere coerente con AuthTokenFilter tipico)
    public boolean validateJwtToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(key()).build().parse(authToken);
            return true;
        } catch (MalformedJwtException e) {
            logger.error("Invalid JWT token: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            logger.error("JWT token is expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            logger.error("JWT token is unsupported: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            logger.error("JWT claims string is empty: {}", e.getMessage());
        }
        return false;
    }
}
