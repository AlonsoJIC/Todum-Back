package com.example.Todum.services;

import com.example.Todum.dto.BoardDTO;
import com.example.Todum.models.Board;
import com.example.Todum.models.User;
import com.example.Todum.repositories.BoardRepository;
import com.example.Todum.repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BoardService {
  private final BoardRepository boardRepository;
  private final UserRepository userRepository;

  public BoardService(BoardRepository boardRepository, UserRepository userRepository) {
    this.boardRepository = boardRepository;
    this.userRepository = userRepository;
  }

  public List<Board> getAllBoards() {
    return boardRepository.findAll();
  }

  public List<Board> getBoardsByUserId(Long userId) {
    return boardRepository.findByUserId(userId);
  }

  public Optional<Board> getBoardById(Long id) {
    return boardRepository.findById(id);
  }

  public Optional<Board> createBoard(BoardDTO boardDTO) {
    return userRepository.findById(boardDTO.getUserId()).map(user -> {
      Board board = new Board();
      board.setUser(user);
      board.setTitle(boardDTO.getTitle());
      board.setDescription(boardDTO.getDescription());
      return boardRepository.save(board);
    });
  }

  public Optional<Board> updateBoard(Long id, BoardDTO boardDTO) {
    return boardRepository.findById(id)
        .map(board -> {
          board.setTitle(boardDTO.getTitle());
          board.setDescription(boardDTO.getDescription());
          return boardRepository.save(board);
        });
  }

  public void deleteBoard(Long id) {
    boardRepository.deleteById(id);
  }
}
