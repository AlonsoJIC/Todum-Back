package com.example.Todum.repositories;

import com.example.Todum.models.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
  List<Card> findByBoardId(Long boardId);
}
