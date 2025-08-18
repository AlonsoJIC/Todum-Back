package com.example.Todum.repositories;

import com.example.Todum.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Consultas JPA tradicionales
    @Query("SELECT t FROM Task t WHERE t.card.id = :cardId")
    List<Task> findByCardId(Long cardId);

    @Query("SELECT t FROM Task t WHERE t.card.id = :cardId ORDER BY t.position")
    List<Task> findByCardIdOrderByPosition(Long cardId);

    // === NUEVAS FUNCIONALIDADES CON STORED PROCEDURES ===

    /**
     * Mueve una task a una nueva posición usando el stored procedure optimizado
     */
    @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_MOVE_TASK")
    Integer moveTask(@Param("p_id_task") Long taskId, @Param("p_new_position") Integer newPosition);

    /**
     * Cuenta las tasks de una card usando function de Oracle
     */
    @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_count_card_tasks(?1) FROM DUAL", nativeQuery = true)
    Integer countTasksByCard(Long cardId);

    /**
     * Obtiene la siguiente posición disponible para una nueva task
     */
    @Query(value = "SELECT PROYECTOP4.TODUM_OPERACIONES.fn_get_next_position(?1) FROM DUAL", nativeQuery = true)
    Integer getNextPosition(Long cardId);

    /**
     * Inserta una nueva task usando stored procedure
     */
    @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_INSERT_TASK")
    Integer insertTask(@Param("p_id_card") Long cardId,
            @Param("p_title") String title,
            @Param("p_description") String description,
            @Param("p_position") Integer position);

    /**
     * Actualiza una task usando stored procedure
     */
    @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_UPDATE_TASK")
    Integer updateTask(@Param("p_id_task") Long taskId,
            @Param("p_title") String title,
            @Param("p_description") String description,
            @Param("p_position") Integer position);

    /**
     * Elimina una task usando stored procedure
     */
    @Procedure(procedureName = "PROYECTOP4.TODUM_OPERACIONES.SP_DELETE_TASK")
    Integer deleteTask(@Param("p_id_task") Long taskId);

    // Métodos JPA originales mantenidos para compatibilidad
    @Modifying
    @Query("UPDATE Task t SET t.position = t.position - 1 " +
            "WHERE t.card.id = :cardId " +
            "AND t.position > :oldPosition " +
            "AND t.position <= :newPosition")
    void updatePositionsForMoveDown(Long cardId, Integer oldPosition, Integer newPosition);

    @Modifying
    @Query("UPDATE Task t SET t.position = t.position + 1 " +
            "WHERE t.card.id = :cardId " +
            "AND t.position >= :newPosition " +
            "AND t.position < :oldPosition")
    void updatePositionsForMoveUp(Long cardId, Integer newPosition, Integer oldPosition);

    @Modifying
    @Query("UPDATE Task t SET t.position = t.position - 1 " +
            "WHERE t.card.id = :cardId " +
            "AND t.position > :removedPosition")
    void updatePositionsAfterRemoval(Long cardId, Integer removedPosition);

    @Modifying
    @Query("UPDATE Task t SET t.position = t.position + 1 " +
            "WHERE t.card.id = :cardId " +
            "AND t.position >= :insertPosition")
    void updatePositionsAfterInsertion(Long cardId, Integer insertPosition);
}