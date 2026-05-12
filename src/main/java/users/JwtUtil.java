package users;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private static final String SECRET_KEY = "aaaatysecurityuritysecuritysecuritysecurity"; // Base64 인코딩된 256비트 키 43자
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1시간

    // 서명 키 반환
    private static SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    // JWT 생성
    public static String generateToken(String username) {
    	System.out.println(SECRET_KEY.length());
        return Jwts.builder()
                .subject(username) // ✅ setSubject() → subject() 변경
                .issuedAt(new Date()) // ✅ setIssuedAt() → issuedAt() 변경
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // ✅ setExpiration() → expiration() 변경
                .signWith(getSigningKey()) // ✅ SignatureAlgorithm 필요 없음
                .compact();
    }

 // JWT에서 사용자명 추출
    public static String getUsername(String token) {
        return Jwts.parser()  // ✅ 변경된 방식
                .verifyWith(getSigningKey()) // 서명 키 설정
                .build()
                .parseSignedClaims(token) // JWT 파싱
                .getPayload()
                .getSubject();
    }

    // 토큰 유효성 검사
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                .verifyWith(getSigningKey()) // ✅ 새로운 방식
                .build()
                .parseSignedClaims(token); // 토큰 검증
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}