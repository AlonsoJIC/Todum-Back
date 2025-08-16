package com.example.Todum.controllers;

import com.example.Todum.dto.BoardDTO;
import com.example.Todum.models.Board;
import com.example.Todum.services.BoardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardController {
  private final BoardService boardService;

  public BoardController(BoardService boardService) {
    this.boardService = boardService;
  }

  @GetMapping
  public ResponseEntity<List<Board>> getAllBoards() {
    return ResponseEntity.ok(boardService.getAllBoards());
  }

  @GetMapping("/user/{userId}")
  public ResponseEntity<List<Board>> getBoardsByUserId(@PathVariable Long userId) {
    return ResponseEntity.ok(boardService.getBoardsByUserId(userId));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Board> getBoardById(@PathVariable Long id) {
    return boardService.getBoardById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Board> createBoard(@RequestBody BoardDTO boardDTO) {
    return boardService.createBoard(boardDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.badRequest().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Board> updateBoard(@PathVariable Long id, @RequestBody BoardDTO boardDTO) {
    return boardService.updateBoard(id, boardDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteBoard(@PathVariable Long id) {
    boardService.deleteBoard(id);
    return ResponseEntity.ok().build();
  }
}
