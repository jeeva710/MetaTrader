package com.clone.MetaTrader5.service;

import com.clone.MetaTrader5.model.User;

import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

//import static io.jsonwebtoken.Jwts.*;

@Service
public class JWTService {
    public final SecretKey SECRET_KEY= Keys.secretKeyFor(SignatureAlgorithm.HS256);
    public final long EXP=10*60*1000;
    public String generateToken(User user){
        Map<String,Object> claims=new HashMap<>();
        claims.put("id",user.getId());
        claims.put("email",user.getEmail());
        //claims.put("password",user.getPassword());
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXP))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
    public String extractEmail(String token){
        Claims claims =Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
        //.getSubject();
    }


    public boolean validateJwt(String token){
        try{
            extractEmail(token);
            return true;
        }
        catch(JwtException e){
            return false;
        }
    }



}
