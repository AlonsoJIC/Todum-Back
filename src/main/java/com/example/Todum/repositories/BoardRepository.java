package com.example.Todum.repositories;

import com.example.Todum.models.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
  List<Board> findByUserId(Long userId);
}
