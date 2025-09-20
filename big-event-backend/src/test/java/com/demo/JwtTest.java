package com.demo;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author erpi
 * @since 2025/8/31 13:00
 */

public class JwtTest {
    @Test
    public void testGen(){
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",1);
        claims.put("username","张三");
        // 生成jwt的代码
        String token = JWT.create()
                .withClaim("user",claims)
                .withExpiresAt(new Date(System.currentTimeMillis()+1000*60*60*12)) // 添加过期时间
                .sign(Algorithm.HMAC256("jojdfio")); // 指定算法，配置密钥
        System.out.println(token);
    }

    @Test
    public void testParse(){
        // 定义字符串，模拟用户传递过来的token
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9" +
                ".eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IuW8oOS4iSJ9LCJleHAiOjE3NTY2NjAxMjB9" +
                ".ajHXMOIAWxcuP0hGU9Wi_OkLB8ysNRYDbplwu4BTKpI";
        try {
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("jojdfio")).build();
            DecodedJWT decodedJWT = jwtVerifier.verify(token);
            Map<String, Claim> claims = decodedJWT.getClaims();
            System.out.println(claims.get("user"));

            //如果篡改了头部和载荷部分的数据，那么验证失败
            //如果秘钥改了，验证失败
            //token过期
        } catch (TokenExpiredException e) {
            // 处理令牌过期的情况
            System.err.println("令牌已过期，请重新获取：" + e.getMessage());
        } catch (Exception e) {
            System.err.println("解析失败：" + e.getMessage());
        }
    }
}
