//package com.testing.demo.security;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.security.Key;
//import java.time.Instant;
//import java.util.Date;
//import java.util.function.Function;
//
//public class JwtService {
//
//    public String generateToken(UserDetails userDetails) {
//        Instant now = Instant.now();
//        return Jwts.builder()
//                .setSubject(userDetails.getUsername())
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 / 60 * 24))
//                .signWith(getSignKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    private Key getSignKey() {
//        byte[] key = Decoders.BASE64.decode("a2hpbXRyZWFzZWNyZXRrZXlhYmNkMTIzNDU2Nzg5MDEyMzQ1Ng==");
//        return Keys.hmacShaKeyFor(key);
//    }
//
//    public <T> T extractClaim(String token, Function<Claims, T> claimResolve) {
//        final Claims claims=extractAllClaim(token);
//        return claimResolve.apply(claims);
//    }
//
//    public void extractAllClaim(String token) {
//    }
//
//    ;
//}
