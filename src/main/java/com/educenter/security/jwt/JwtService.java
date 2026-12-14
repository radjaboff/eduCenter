package com.educenter.security.jwt;

import com.educenter.auth.entity.AuthUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {


    private final SecretKey secretKey;
    private final Long accessExpiration;
    private final Long refreshExpiration;

    public JwtService(
            @Value("${jwt.secret}") String key,
            @Value("${jwt.access-expiration}") Long accessExpiration,
            @Value("${jwt.refresh-expiration}") Long refreshExpiration ){

        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(key));
        this.accessExpiration = accessExpiration;
        this.refreshExpiration = refreshExpiration;

    }


    public String generateAccessToken(AuthUser user) {

        Date now =  new Date();

        return Jwts
                .builder()
                .subject(user.getId().toString())
                .claim("type", "access")
                .claim("role", user.getRole())
                .issuedAt(now)
                .expiration( new Date( System.currentTimeMillis() + accessExpiration ))
                .signWith(secretKey)
                .compact();
    }

    public String generateRefreshToken(AuthUser user) {

        Date now =  new Date();

        return Jwts
                .builder()
                .subject(user.getId().toString())
                .claim("type", "refresh")
                .id(UUID.randomUUID().toString())
                .issuedAt(now)
                .expiration( new Date( System.currentTimeMillis() + refreshExpiration ))
                .signWith(secretKey)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isValid(String token) {
        try {
            parseToken(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public TokenData extractData(String token) {
        Claims claims = parseToken(token);

        String id = claims.getSubject();
        String role = claims.get("role", String.class);

        return new TokenData(id, role);
    }






}
