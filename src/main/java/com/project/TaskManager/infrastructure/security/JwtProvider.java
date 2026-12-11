package com.project.TaskManager.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtProvider {  // componenet sayesinde spring bunu bean yapar   !!!!!!!!!!!

    @Value("${jwt.secret:404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970}")
    private String secretKey;   // bu jwt imzalama anahtarıdır

    @Value("${jwt.expiration:86400000}")
    private long jwtExpiration;

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }  // jwt içinden username çıkarır

    // token içinden role alır
    public String extractRole(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) { // bu önemli generic username role expiration gibi herseyi çekebilir
        final Claims claims = extractAllClaims(token);  // jwt decode edilir
        return claimsResolver.apply(claims);  // gnderilen fonksiyon çalıştırılır
    }

    public String generateToken(String username, String role) {  // jwt üretir
        Map<String, Object> claims = new HashMap<>();  // claim map oluşturma, payload içine role ekleniyor
        claims.put("role", role);
        return generateToken(claims, username);  // asıl generate metodu
    }

    public String generateToken(Map<String, Object> extraClaims, String username) {  // jwt burada oluşturuluyor
        return Jwts.builder()  //jwt oluşturucu başlatılır
                .setClaims(extraClaims) // claimms ekleyor, payload içine ek bilgiler eklenir
                .setSubject(username)  // jwt ye username ekleniyor
                .setIssuedAt(new Date(System.currentTimeMillis()))  // token oluşturulma zamanı
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))  // expire zamanı
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)  // imzalama   BURASI OLMAZSA KULLANICI ADMİN ROLUNE BÜRÜRNEBİLİR BURASI ENGELLER !!!!!!
                .compact();  // jwt stringe dönüştürülür
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {  // jwt doğrulama
        final String username = extractUsername(token);  // tokendaki uxername alınır
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);  // kullanıcı doğru mu , token expire olmuş mu
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    } // token süresi geçmiş mi kontrol eder

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder() // jwt parser başlatır
                .setSigningKey(getSignInKey()) // imza doğrulaması için secret key verilir
                .build()
                .parseClaimsJws(token)   // jwt çözülür
                .getBody();
    }

    private Key getSignInKey() {  // jwt için secret key üretilir
        byte[] keyBytes = io.jsonwebtoken.io.Decoders.BASE64.decode(secretKey);  // stringi key byte dizisine çevirir
        return Keys.hmacShaKeyFor(keyBytes);  // uygun key oluşturulur
    }
}

// jwt üretme ve doğrulama işlemlerini yapan merkez sınıf
// token içinden bilgi okumak
// token doğrulamak
// imzayı doğrulamak
// süresi geçmiş mi diye kontrol etmek






/*
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtProvider {

    @Value("${jwt.secret:404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970}")
    private String secretKey;

    @Value("${jwt.expiration:86400000}")
    private long jwtExpiration;

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String extractRole(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String generateToken(String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        return generateToken(claims, username);
    }

    public String generateToken(Map<String, Object> extraClaims, String username) {
        return Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSignInKey() {
        byte[] keyBytes = io.jsonwebtoken.io.Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

 */