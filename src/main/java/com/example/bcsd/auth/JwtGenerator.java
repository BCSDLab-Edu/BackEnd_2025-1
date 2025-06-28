package com.example.bcsd.auth;

import com.example.bcsd.exception.CustomException;
import com.example.bcsd.exception.ErrorCode;
import com.example.bcsd.member.model.Member;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;

import java.security.Key;
import java.sql.Date;
import java.time.Instant;
import java.time.ZonedDateTime;

@Component
public class JwtGenerator {
    private final Key secretKey;
    private final long accessExpirationTime;
    private final long refreshExpirationTime;

    public JwtGenerator(
            @Value("${jwt.secret}") String secretKey,
            @Value("${jwt.access-token.expiration-time}") Long accessExpirationTime,
            @Value("${jwt.refresh-token.expiration-time}") Long refreshExpirationTime
    ) {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.accessExpirationTime = accessExpirationTime;
        this.refreshExpirationTime = refreshExpirationTime;
    }

    public String createAccessToken(Member member) {
        if (member == null) {
            throw new CustomException(ErrorCode.NOT_FOUND_USER);
        }

        Claims claims = Jwts.claims();
        claims.put("id", member.getId());claims.put("email", member.getEmail());

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(Date.from(ZonedDateTime.now().toInstant()))
                .setExpiration(Date.from(Instant.now().plusMillis(accessExpirationTime)))
                .signWith(secretKey)
                .compact();
    }

    public String createRefreshToken(Member member) {
        if (member == null) {
            throw new CustomException(ErrorCode.NOT_FOUND_USER);
        }

        return Jwts.builder()
                .setIssuedAt(Date.from(ZonedDateTime.now().toInstant()))
                .setExpiration(Date.from(Instant.now().plusMillis(refreshExpirationTime)))
                .signWith(secretKey)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
