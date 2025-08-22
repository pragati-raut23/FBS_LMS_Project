
package com.firstbit.lms.auth;

import com.firstbit.lms.user.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

  private final Key key;
  private final long expirySeconds;

  public JwtService(@Value("${app.jwt.secret}") String secret,
                    @Value("${app.jwt.expirySeconds}") long expirySeconds) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirySeconds = expirySeconds;
  }

  public String createToken(User u){
    Map<String,Object> claims = new HashMap<>();
    claims.put("id", u.getId());
    claims.put("role", u.getRole().name());
    claims.put("name", u.getName());
    claims.put("email", u.getEmail());
    claims.put("mobile", u.getMobile());
    Instant now = Instant.now();
    return Jwts.builder()
      .setClaims(claims)
      .setSubject(String.valueOf(u.getId()))
      .setIssuedAt(Date.from(now))
      .setExpiration(Date.from(now.plusSeconds(expirySeconds)))
      .signWith(key, SignatureAlgorithm.HS256)
      .compact();
  }

  public String extractSubject(String token){
    return Jwts.parserBuilder().setSigningKey(key).build()
      .parseClaimsJws(token).getBody().getSubject();
  }
}
