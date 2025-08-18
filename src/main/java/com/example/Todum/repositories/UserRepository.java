package com.example.Todum.repositories;

import com.example.Todum.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  // Consulta JPA tradicional para autenticación
  Optional<User> findByEmail(String email);

  // === NUEVAS FUNCIONALIDADES CON STORED PROCEDURES ===

  /**
   * Cuenta los boards de un usuario usando function de Oracle
   */
  @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_count_user_boards(?1) FROM DUAL", nativeQuery = true)
  Integer countBoardsByUser(Long userId);

  /**
   * Inserta un nuevo usuario usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_INSERT_USER")
  Integer insertUser(@Param("p_name") String name,
      @Param("p_email") String email,
      @Param("p_password_hash") String passwordHash);

  /**
   * Actualiza un usuario usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_UPDATE_USER")
  Integer updateUser(@Param("p_id_user") Long userId,
      @Param("p_name") String name,
      @Param("p_email") String email,
      @Param("p_password_hash") String passwordHash);

  /**
   * Elimina un usuario usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_DELETE_USER")
  Integer deleteUser(@Param("p_id_user") Long userId);
}
