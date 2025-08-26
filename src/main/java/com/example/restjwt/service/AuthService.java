package com.example.restjwt.service;

import com.example.restjwt.dto.AuthRequest;
import com.example.restjwt.dto.AuthResponse;
import com.example.restjwt.dto.RegisterRequest;
import com.example.restjwt.exception.BadRequestException;
import com.example.restjwt.model.User;
import com.example.restjwt.repository.UserRepository;
import com.example.restjwt.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private AuthenticationManager authenticationManager;

  @Autowired
  private JwtService jwtService;

  public void register(RegisterRequest req) {
    if (userRepository.existsByEmail(req.getEmail())) {
      throw new BadRequestException("Email already registered");
    }
    User user = User.builder()
        .fullName(req.getFullName())
        .email(req.getEmail())
        .password(passwordEncoder.encode(req.getPassword()))
        .role(req.getRole())
        .build();
    userRepository.save(user);
  }

  public AuthResponse login(AuthRequest req) {
    Authentication auth = new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword());
    authenticationManager.authenticate(auth);
    String token = jwtService.generateToken(req.getEmail());
    return new AuthResponse(token, getExpiration());
  }

  private long getExpiration() {
    // The expiration is controlled by app.jwt.expiration-ms; JwtService holds it. We expose a constant value here for docs.
    // For simplicity we return 0 and let clients decode exp if needed.
    return 0L;
  }
}
