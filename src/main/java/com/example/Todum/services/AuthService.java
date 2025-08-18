package com.example.Todum.services;

import com.example.Todum.dto.auth.AuthResponseDTO;
import com.example.Todum.dto.auth.LoginRequestDTO;
import com.example.Todum.dto.auth.RegisterRequestDTO;
import com.example.Todum.models.User;
import com.example.Todum.repositories.UserRepository;
import com.example.Todum.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private JwtService jwtService;

  @Autowired
  private AuthenticationManager authenticationManager;

  public AuthResponseDTO register(RegisterRequestDTO request) {
    // Verificar si el usuario ya existe
    if (userRepository.findByEmail(request.getEmail()).isPresent()) {
      throw new RuntimeException("Email already exists");
    }

    User user = new User();
    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

    User savedUser = userRepository.save(user);
    String jwtToken = jwtService.generateToken(savedUser);

    return new AuthResponseDTO(jwtToken, savedUser.getId(), savedUser.getName(), savedUser.getEmail());
  }

  public AuthResponseDTO login(LoginRequestDTO request) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getEmail(),
            request.getPassword()));

    User user = userRepository.findByEmail(request.getEmail())
        .orElseThrow(() -> new RuntimeException("User not found"));

    String jwtToken = jwtService.generateToken(user);

    return new AuthResponseDTO(jwtToken, user.getId(), user.getName(), user.getEmail());
  }
}
