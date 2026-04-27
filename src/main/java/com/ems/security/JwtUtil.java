package com.ems.security;

import java.security.Key;
import java.util.Date;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET ="mysecretkeymysecretkeymysecretkey";
	
	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
	public String generateToken(String username) {
	    return Jwts.builder()
	            .setSubject(username)
	            .setIssuedAt(new Date())
	            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
	            .signWith(key)
	            .compact();
	}
	
	public String extractUsername(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
		
	}
	public boolean validateToken(String token, String username) {
		String extracted = extractUsername(token);
		return extracted.equals(username);
	}

	
}
