package com.example.Todum.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para iniciar sesión")
public class LoginRequestDTO {

  @Schema(description = "Email del usuario", example = "juan.perez@email.com", required = true)
  @NotBlank(message = "Email is required")
  @Email(message = "Email should be valid")
  private String email;

  @Schema(description = "Contraseña del usuario", example = "password123", required = true)
  @NotBlank(message = "Password is required")
  @Size(min = 6, message = "Password should have at least 6 characters")
  private String password;

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
