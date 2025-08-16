package com.example.Todum.exceptions;

public class InvalidTaskPositionException extends RuntimeException {
  public InvalidTaskPositionException(String message) {
    super(message);
  }
}
