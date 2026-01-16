package mtriet004.CTS.service;

import mtriet004.CTS.entity.RefreshToken;

import java.util.Optional;

public interface RefreshTokenService {
    Optional<RefreshToken> findByToken(String token);
    RefreshToken createRefreshToken(Long userId);
    RefreshToken verifyExpiration(RefreshToken refreshToken);
    int deleteByUserId(Long userId);
}
