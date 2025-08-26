package com.example.restjwt.exception;

public class UnauthorizedException extends RuntimeException {
  public UnauthorizedException(String message) { super(message); }
}
