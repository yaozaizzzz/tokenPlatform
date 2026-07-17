package com.example.tokenplatform.security;
import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import java.nio.charset.StandardCharsets;import java.time.Instant;import java.util.*;import javax.crypto.SecretKey;import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Service;
@Service public class JwtService {
 private final SecretKey key;private final long accessTtl;private final long refreshTtl;
 public JwtService(@Value("${app.jwt.secret}")String secret,@Value("${app.jwt.access-expire-seconds}")long accessTtl,@Value("${app.jwt.refresh-expire-seconds}")long refreshTtl){if(secret.getBytes(StandardCharsets.UTF_8).length<32)throw new IllegalArgumentException("JWT_SECRET must be at least 32 bytes");this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));this.accessTtl=accessTtl;this.refreshTtl=refreshTtl;}
 public String access(String username,String role){return token(username,role,"access",accessTtl);} public String refresh(String username,String role){return token(username,role,"refresh",refreshTtl);}
 private String token(String subject,String role,String type,long ttl){Instant now=Instant.now();return Jwts.builder().subject(subject).claim("role",role).claim("type",type).issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(ttl))).signWith(key).compact();}
 public Claims parse(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();}
 public long accessTtl(){return accessTtl;}
}

