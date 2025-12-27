package com.endava.littlehappiness.service.impl;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.endava.littlehappiness.models.ConstantLiterals;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

/**
 * Provides all the service related to generate token, validate token, extract
 * email or phone number from the token
 */
@Service
public class JWTService {

	private String secretKey = "";

	public JWTService() throws NoSuchAlgorithmException {
		KeyGenerator keyGen = KeyGenerator.getInstance(ConstantLiterals.HMACSHA256.getValue());
		SecretKey sKey = keyGen.generateKey();
		secretKey = Base64.getEncoder().encodeToString(sKey.getEncoded());
	}

	public String generateToken(String key) {
		Map<String, Object> claims = new HashMap<>();
		return Jwts.builder().claims(claims).subject(key).issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)).signWith(getKey()).compact();
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
	}

	private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
		final Claims claims = extractAllClaims(token);
		return claimResolver.apply(claims);
	}

	public String extractEmailOrMobileNo(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	private Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	public boolean validateToken(String token, UserDetails userDetails) {
		final String userName = extractEmailOrMobileNo(token);
		return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	private SecretKey getKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}
}
