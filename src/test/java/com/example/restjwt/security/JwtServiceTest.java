package com.example.restjwt.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JwtServiceTest {

  @Test
  void generateAndValidateToken() {
    JwtService jwtService = new JwtService("this-is-a-very-long-secret-key-for-tests-1234567890", 60000);
    String token = jwtService.generateToken("user@example.com");
    assertNotNull(token);
    assertTrue(jwtService.validateToken(token));
    assertEquals("user@example.com", jwtService.extractUsername(token));
  }
}
