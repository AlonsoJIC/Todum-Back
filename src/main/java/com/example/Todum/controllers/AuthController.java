package com.example.Todum.controllers;

import com.example.Todum.dto.auth.AuthResponseDTO;
import com.example.Todum.dto.auth.LoginRequestDTO;
import com.example.Todum.dto.auth.RegisterRequestDTO;
import com.example.Todum.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Endpoints para registro y login de usuarios")
public class AuthController {

  @Autowired
  private AuthService authService;

  @Operation(summary = "Registrar nuevo usuario", description = "Registra un nuevo usuario en el sistema y devuelve un token JWT")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Usuario registrado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthResponseDTO.class))),
      @ApiResponse(responseCode = "400", description = "Error en la validación o email ya existe", content = @Content)
  })
  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequestDTO request) {
    try {
      AuthResponseDTO response = authService.register(request);
      return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
      // Devolver un mensaje de error útil en lugar de null
      return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
  }

  @Operation(summary = "Iniciar sesión", description = "Autentica un usuario y devuelve un token JWT")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Login exitoso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthResponseDTO.class))),
      @ApiResponse(responseCode = "400", description = "Credenciales inválidas", content = @Content)
  })
  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO request) {
    try {
      AuthResponseDTO response = authService.login(request);
      return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
      return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
  }
}
