package com.example.Todum.utils;

import com.example.Todum.models.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthUtils {

  public static User getCurrentUser() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.getPrincipal() instanceof User) {
      return (User) authentication.getPrincipal();
    }
    throw new RuntimeException("User not authenticated");
  }

  public static Long getCurrentUserId() {
    return getCurrentUser().getId();
  }
}
