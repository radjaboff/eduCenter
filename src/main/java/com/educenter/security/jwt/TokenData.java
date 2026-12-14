package com.educenter.security.jwt;

public record TokenData(
        String userId,
        String role
) {
}
