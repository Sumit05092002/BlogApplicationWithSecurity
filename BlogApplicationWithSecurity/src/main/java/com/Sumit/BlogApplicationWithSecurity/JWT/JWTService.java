package com.Sumit.BlogApplicationWithSecurity.JWT;

import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {

    private final static String SecretKey="alQ4d0xxM2ZWelg5blI2cFllS2IwQ2dVTXNIZDJBaVE=";

    public boolean validateToken(String token,String email, Users user) {
        if(tokenNotExpired(token)){
            if(email.equals(user.getEmail())){
                return true;
            }else{
                return false;
            }
        }else{
            return false;
        }
    }

    private boolean tokenNotExpired(String token) {
        Date expirationTime = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody().getExpiration();
        return expirationTime.after(new Date());
    }

    public String getEmail(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignKey())   // your secret key method
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }



    public String createToken(Users user){
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*10))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public SecretKey getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SecretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
