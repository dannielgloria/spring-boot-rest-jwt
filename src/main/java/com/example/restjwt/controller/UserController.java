package com.example.restjwt.controller;

import com.example.restjwt.model.User;
import com.example.restjwt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

  @Autowired
  private UserRepository userRepository;

  @GetMapping("/me")
  public ResponseEntity<User> me(@AuthenticationPrincipal User user) {
    return ResponseEntity.ok(user);
  }
}
