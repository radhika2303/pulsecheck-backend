package com.example.pulsecheck_backend.service.implementation;


import com.example.pulsecheck_backend.dto.RegisterRequest;
import com.example.pulsecheck_backend.dto.RegisterResponse;
import com.example.pulsecheck_backend.entity.Monitor;
import com.example.pulsecheck_backend.repository.UserRepository;
import com.example.pulsecheck_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.pulsecheck_backend.dto.LoginRequest;
import com.example.pulsecheck_backend.dto.LoginResponse;
import com.example.pulsecheck_backend.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthServiceImplementation implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Value("${jwt.secret}") private String jwtSecret;
    @Value("${jwt.expiration-ms}") private long jwtExpirationMs;


    public RegisterResponse register(RegisterRequest request) {
        String email = request.getEmail();
        Optional<User> existingUser = userRepository.findByEmail(email);
        if(existingUser.isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }
        // Create a new user entity and save it to the database
        User newUser = new User();
        newUser.setEmail(email);
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(hashedPassword);
        userRepository.save(newUser);
        return new RegisterResponse("User registered successfully");
    }

    public LoginResponse login(LoginRequest request) {
        String email = request.getEmail();
        String password = request.getPassword();
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isEmpty()) {
            throw new NoSuchElementException("User not found");
        }
        String storedHashedPassword = userOptional.get().getPassword();
        if(!passwordEncoder.matches(password, storedHashedPassword)) {
            throw new IllegalArgumentException("Invalid password"); 
        }
        String jwtToken = generateToken(request.getEmail());
        return new LoginResponse(jwtToken);
    }

    public String generateToken(String email)  {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpirationMs);
        
        // Ensure your key is encoded into bytes safely
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key)
                .compact();
    }

    public String validateToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        
        Claims claims = Jwts.parserBuilder()
                        .setSigningKey(key)  // Pass the SecretKey object instead of string
                        .build()
                        .parseClaimsJws(token)
                        .getBody();
        return claims.getSubject(); 
    }

}