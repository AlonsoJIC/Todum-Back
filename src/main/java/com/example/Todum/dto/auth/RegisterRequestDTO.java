package com.example.Todum.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para registrar un nuevo usuario")
public class RegisterRequestDTO {

  @Schema(description = "Nombre completo del usuario", example = "Juan Pérez", required = true)
  @NotBlank(message = "Name is required")
  @Size(min = 2, max = 50, message = "Name should be between 2 and 50 characters")
  private String name;

  @Schema(description = "Email del usuario", example = "juan.perez@email.com", required = true)
  @NotBlank(message = "Email is required")
  @Email(message = "Email should be valid")
  private String email;

  @Schema(description = "Contraseña del usuario", example = "password123", required = true, minLength = 6)
  @NotBlank(message = "Password is required")
  @Size(min = 6, message = "Password should have at least 6 characters")
  private String password;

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

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
