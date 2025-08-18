package com.example.Todum.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de autenticación con token JWT")
public class AuthResponseDTO {

  @Schema(description = "Token JWT de acceso", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
  private String token;

  @Schema(description = "Tipo de token", example = "Bearer")
  private String type = "Bearer";

  @Schema(description = "ID del usuario", example = "1")
  private Long id;

  @Schema(description = "Nombre del usuario", example = "Juan Pérez")
  private String name;

  @Schema(description = "Email del usuario", example = "juan.perez@email.com")
  private String email;

  public AuthResponseDTO(String token, Long id, String name, String email) {
    this.token = token;
    this.id = id;
    this.name = name;
    this.email = email;
  }

  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
