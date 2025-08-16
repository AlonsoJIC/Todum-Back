package com.example.Todum.repositories;

import com.example.Todum.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
  List<Task> findByCardId(Long cardId);

  long countByCardId(Long cardId);

  @Query("SELECT t FROM Task t WHERE t.card.id = :cardId ORDER BY t.position")
  List<Task> findByCardIdOrderByPosition(Long cardId);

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
}
