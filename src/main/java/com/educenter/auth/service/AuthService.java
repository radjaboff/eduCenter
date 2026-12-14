package com.educenter.auth.service;

import com.educenter.auth.dto.LoginRequest;
import com.educenter.auth.entity.AuthUser;
import com.educenter.common.exception.exceptions.InvalidTokenException;
import com.educenter.security.jwt.JwtService;
import com.educenter.security.jwt.RefreshToken;
import com.educenter.security.jwt.RefreshTokenRepository;
import com.educenter.security.jwt.TokenResponse;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import com.educenter.user.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final RefreshTokenRepository refreshTokenRepository;


    @Transactional
    public TokenResponse login(LoginRequest request) {


        var authenticateToken = new UsernamePasswordAuthenticationToken(request.username(), request.password());

        authenticationManager.authenticate(authenticateToken);

        AuthUser userByUsername = userService.getUserByUsername(request.username());

        return issueToken(userByUsername);
    }

    @Transactional(dontRollbackOn = Exception.class)
    public TokenResponse refresh(String refreshToken) {

        Claims claims;

        try {
            claims = jwtService.parseToken(refreshToken);
        } catch (JwtException | IllegalArgumentException e) {
            throw new InvalidTokenException("Invalid token");
        }

        if (!"refresh".equals(claims.get("type", String.class))) {
            throw new InvalidTokenException("Invalid token");
        }

        Optional<RefreshToken> stored = refreshTokenRepository.findByTokenHash(hashToken(refreshToken));

        RefreshToken token = stored.orElseThrow(() -> new InvalidTokenException("Invalid token"));

        if (token.isRevoked()) {
            refreshTokenRepository.revokeTokenByUserId(token.getUserId());
            throw new InvalidTokenException("Invalid token");
        }

        token.setRevoked(true);

        AuthUser userById = userService.getUserById(token.getUserId());

        return issueToken(userById);

    }


    public TokenResponse issueToken(AuthUser user) {

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        RefreshToken entity = RefreshToken.builder()
                .tokenHash(hashToken(refreshToken))
                .userId(user.getId())
                .expiresAt(jwtService.parseToken(refreshToken).getExpiration().toInstant())
                .revoked(false)
                .build();

        refreshTokenRepository.save(entity);

        return new TokenResponse(accessToken, refreshToken);

    }


    private String hashToken(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }








}
