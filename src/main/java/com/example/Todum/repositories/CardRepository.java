package com.example.Todum.repositories;

import com.example.Todum.models.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

  // Consulta JPA tradicional
  List<Card> findByBoardId(Long boardId);

  // === NUEVAS FUNCIONALIDADES CON STORED PROCEDURES ===

  /**
   * Cuenta las tasks de una card usando function de Oracle
   */
  @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_count_card_tasks(?1) FROM DUAL", nativeQuery = true)
  Integer countTasksByCard(Long cardId);

  /**
   * Inserta una nueva card usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_INSERT_CARD")
  Integer insertCard(@Param("p_id_board") Long boardId,
      @Param("p_title") String title,
      @Param("p_position") Integer position);

  /**
   * Actualiza una card usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_UPDATE_CARD")
  Integer updateCard(@Param("p_id_card") Long cardId,
      @Param("p_title") String title,
      @Param("p_position") Integer position);

  /**
   * Elimina una card usando stored procedure
   */
  @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_DELETE_CARD")
  Integer deleteCard(@Param("p_id_card") Long cardId);
}
