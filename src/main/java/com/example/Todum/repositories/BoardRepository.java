package com.example.Todum.repositories;

import com.example.Todum.models.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {

  // Consulta JPA tradicional
  List<Board> findByUserId(Long userId);

  // === NUEVAS FUNCIONALIDADES CON STORED PROCEDURES ===

  /**
   * Cuenta los boards de un usuario usando function de Oracle
   */
  @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_count_user_boards(?1) FROM DUAL", nativeQuery = true)
  Integer countBoardsByUser(Long userId);

  /**
   * Cuenta las cards de un board usando function de Oracle
   */
  @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_count_board_cards(?1) FROM DUAL", nativeQuery = true)
  Integer countCardsByBoard(Long boardId);

  /**
   * Inserta un nuevo board usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_INSERT_BOARD")
  Integer insertBoard(@Param("p_id_user") Long userId,
      @Param("p_title") String title,
      @Param("p_description") String description);

  /**
   * Actualiza un board usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_UPDATE_BOARD")
  Integer updateBoard(@Param("p_id_board") Long boardId,
      @Param("p_title") String title,
      @Param("p_description") String description);

  /**
   * Elimina un board usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_DELETE_BOARD")
  Integer deleteBoard(@Param("p_id_board") Long boardId);
}
