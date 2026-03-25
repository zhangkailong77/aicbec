package com.srwasu.module.system.util;



import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET_KEY = "aB3$dE5&fG7*hJ9!kL1@mN2#pQ4^rS6*uV8(wX0)zY-"; // 与主系统相同

    /**
     * 验证并解析JWT令牌
     */
    public static Claims validateToken(String token) throws Exception {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}

