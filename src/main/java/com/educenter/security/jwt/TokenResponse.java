package com.educenter.security.jwt;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {
}
