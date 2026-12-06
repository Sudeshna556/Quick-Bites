package com.sudeshna.quickbite.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.util.Date;

@Service
public class JwtService {

    private final String secretKey;

    public JwtService(@Value("${jwt.secret}") String secretKey) {
        this.secretKey = secretKey;
    }

    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email) // store the email inside token
                .issuedAt(new Date()) // token created at
                .expiration(
                        new Date(
                                System.currentTimeMillis() + 1000 * 60 * 60 * 24
                        )
                )
                .signWith(
                        SignatureAlgorithm.HS256,
                        secretKey
                )
                .compact();
    }

    //extract email from the token to know who is the user

    public String extractEmail(String token) {

        return Jwts.parser()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    //validate the token to check if the token is valid, expired, or tempered
    public boolean validateToken(String token) {

        try {

            Jwts.parser()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }


}
