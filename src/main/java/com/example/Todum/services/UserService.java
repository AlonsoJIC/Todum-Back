package com.example.Todum.services;

import com.example.Todum.dto.UserDTO;
import com.example.Todum.models.User;
import com.example.Todum.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
  private final UserRepository userRepository;

  @Autowired
  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  public Optional<User> getUserById(Long id) {
    return userRepository.findById(id);
  }

  public User createUser(UserDTO userDTO) {
    User user = new User();
    user.setName(userDTO.getName());
    user.setEmail(userDTO.getEmail());
    // En una aplicación real, aquí deberías hashear la contraseña
    user.setPasswordHash(userDTO.getPassword());
    return userRepository.save(user);
  }

  public Optional<User> updateUser(Long id, UserDTO userDTO) {
    return userRepository.findById(id)
        .map(user -> {
          user.setName(userDTO.getName());
          user.setEmail(userDTO.getEmail());
          if (userDTO.getPassword() != null) {
            // En una aplicación real, aquí deberías hashear la contraseña
            user.setPasswordHash(userDTO.getPassword());
          }
          return userRepository.save(user);
        });
  }

  public void deleteUser(Long id) {
    userRepository.deleteById(id);
  }
}
