//package com.example.kotlin_crud.configure
//
//import com.sun.org.apache.xml.internal.security.algorithms.SignatureAlgorithm
//import io.jsonwebtoken.Jwts
//import io.jsonwebtoken.security.Keys
//import org.springframework.stereotype.Component
//import java.util.Date
//
//@Component
//class JwtUtil {
//
//    private val secret = "THIS_IS_A_VERY_LONG_SECRET_KEY_FOR_HS256_1234567890"
//    private val key = Keys.hmacShaKeyFor(secret.toByteArray())
//    private val expirationMs = 86400000 // 1 day
//
//    fun generateToken(username: String, role: String): String {
//        return Jwts.builder()
//            .subject(username)
//            .claim("role", role)
//            .issuedAt(Date())
//            .expiration(Date(System.currentTimeMillis() + expirationMs))
//            .signWith(key)
//            .compact()
//    }
//
//    fun extractUsername(token: String): String =
//        Jwts.parser()
//            .verifyWith(key)
//            .build()
//            .parseSignedClaims(token)
//            .payload
//            .subject
//
//    fun extractRole(token: String): String =
//        Jwts.parser()
//            .verifyWith(key)
//            .build()
//            .parseSignedClaims(token)
//            .payload["role"].toString()
//}
