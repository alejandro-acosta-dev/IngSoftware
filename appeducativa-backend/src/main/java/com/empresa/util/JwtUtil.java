package com.empresa.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import com.empresa.config.Config;
import com.empresa.model.Rol;
import com.empresa.model.Usuario;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class JwtUtil {

    private static final long EXP_MS;
    private static final SecretKey KEY;

    static {
        // cargar expiración desde properties (ms) con fallback a 1h
        long exp = 3600_000L;
        String expProp = Config.get("jwt.expiration");
        if (expProp == null) expProp = Config.get("jwt.expiration.ms");
        if (expProp != null) {
            try {
                exp = Long.parseLong(expProp.trim());
            } catch (NumberFormatException ignored) {}
        }
        EXP_MS = exp;

        // secret desde properties
        String secret = Config.get("hmac.secret");
        if (secret == null) secret = Config.get("jwt.secret");
        if (secret == null) throw new RuntimeException("No se encontró jwt.secret / hmac.secret en config.properties");

        // decodificar Base64 si aplica, o fallback a bytes UTF-8
        byte[] keyBytes;
        try {
            keyBytes = Base64.getDecoder().decode(secret);
        } catch (IllegalArgumentException ex) {
            keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        }

        KEY = Keys.hmacShaKeyFor(keyBytes);
    }

    // Generar token con claims opcionales
    public static String generateToken(String username, Map<String, Object> claims) {
        long now = System.currentTimeMillis();

        return Jwts.builder()
                .subject(username)
                .claims(claims != null ? claims : Map.of())
                .issuedAt(new Date(now))
                .expiration(new Date(now + EXP_MS))
                .signWith(KEY, Jwts.SIG.HS256)
                .compact();
    }

    // Overload sin claims
    public static String generateToken(String username) {
        return generateToken(username, Map.of());
    }

    // Overload desde Usuario (con roles)
    public static String generateToken(Usuario u) {
        List<String> roleNames = u.getRoles() != null 
            ? u.getRoles().stream().map(Rol::getNombre).toList()
            : List.of();
        return generateToken(u.getNombre(), Map.of("roles", roleNames));
    }

    // Valida y retorna Jws<Claims>
    public static Jws<Claims> validateToken(String token) throws JwtException {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token);
    }
    

    // Extrae username
    public static Optional<String> getUsernameFromToken(String token) {
        try {
            Claims c = validateToken(token).getPayload();
            return Optional.ofNullable(c.getSubject());
        } catch (JwtException e) {
            return Optional.empty();
        }
    }

    // Extrae roles desde claim "roles"
    @SuppressWarnings("unchecked")
    public static List<String> getRolesFromToken(String token) {
        try {
            Claims c = validateToken(token).getPayload();
            Object roles = c.get("roles");
            if (roles == null) return Collections.emptyList();

            if (roles instanceof List<?>) {
                return ((List<?>) roles).stream()
                        .map(Object::toString)
                        .collect(Collectors.toList());
            } else if (roles instanceof String) {
                String s = ((String) roles).trim();
                if (s.isEmpty()) return Collections.emptyList();
                return Arrays.stream(s.split(","))
                        .map(String::trim)
                        .collect(Collectors.toList());
            } else {
                return List.of(roles.toString());
            }
        } catch (JwtException e) {
            return Collections.emptyList();
        }
    }
}
