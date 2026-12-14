package com.educenter.security.jwt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenHash(String tokenHash);


    @Query("update RefreshToken r set r.revoked = true where r.userId =:userId")
    @Modifying
    void revokeTokenByUserId(Integer userId);



}