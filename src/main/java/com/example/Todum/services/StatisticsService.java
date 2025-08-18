package com.example.Todum.services;

import com.example.Todum.repositories.UserRepository;
import com.example.Todum.repositories.BoardRepository;
import com.example.Todum.repositories.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio para estadísticas y conteos usando las functions de Oracle
 */
@Service
@Transactional(readOnly = true)
public class StatisticsService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private BoardRepository boardRepository;

  @Autowired
  private CardRepository cardRepository;

  /**
   * Obtiene el número de boards de un usuario
   * 
   * @param userId ID del usuario
   * @return Número de boards del usuario
   */
  public Integer getUserBoardCount(Long userId) {
    try {
      return userRepository.countBoardsByUser(userId);
    } catch (Exception e) {
      return 0;
    }
  }

  /**
   * Obtiene el número de cards de un board
   * 
   * @param boardId ID del board
   * @return Número de cards en el board
   */
  public Integer getBoardCardCount(Long boardId) {
    try {
      return boardRepository.countCardsByBoard(boardId);
    } catch (Exception e) {
      return 0;
    }
  }

  /**
   * Obtiene el número de tasks de una card
   * 
   * @param cardId ID de la card
   * @return Número de tasks en la card
   */
  public Integer getCardTaskCount(Long cardId) {
    try {
      return cardRepository.countTasksByCard(cardId);
    } catch (Exception e) {
      return 0;
    }
  }

  /**
   * Obtiene estadísticas completas de un usuario
   * 
   * @param userId ID del usuario
   * @return Objeto con estadísticas del usuario
   */
  public UserStatistics getUserStatistics(Long userId) {
    return new UserStatistics(
        userId,
        getUserBoardCount(userId));
  }

  /**
   * Obtiene estadísticas completas de un board
   * 
   * @param boardId ID del board
   * @return Objeto con estadísticas del board
   */
  public BoardStatistics getBoardStatistics(Long boardId) {
    return new BoardStatistics(
        boardId,
        getBoardCardCount(boardId));
  }

  /**
   * Obtiene estadísticas completas de una card
   * 
   * @param cardId ID de la card
   * @return Objeto con estadísticas de la card
   */
  public CardStatistics getCardStatistics(Long cardId) {
    return new CardStatistics(
        cardId,
        getCardTaskCount(cardId));
  }

  /**
   * Clase para estadísticas de usuario
   */
  public static class UserStatistics {
    private Long userId;
    private Integer boardCount;

    public UserStatistics(Long userId, Integer boardCount) {
      this.userId = userId;
      this.boardCount = boardCount;
    }

    // Getters y setters
    public Long getUserId() {
      return userId;
    }

    public void setUserId(Long userId) {
      this.userId = userId;
    }

    public Integer getBoardCount() {
      return boardCount;
    }

    public void setBoardCount(Integer boardCount) {
      this.boardCount = boardCount;
    }
  }

  /**
   * Clase para estadísticas de board
   */
  public static class BoardStatistics {
    private Long boardId;
    private Integer cardCount;

    public BoardStatistics(Long boardId, Integer cardCount) {
      this.boardId = boardId;
      this.cardCount = cardCount;
    }

    // Getters y setters
    public Long getBoardId() {
      return boardId;
    }

    public void setBoardId(Long boardId) {
      this.boardId = boardId;
    }

    public Integer getCardCount() {
      return cardCount;
    }

    public void setCardCount(Integer cardCount) {
      this.cardCount = cardCount;
    }
  }

  /**
   * Clase para estadísticas de card
   */
  public static class CardStatistics {
    private Long cardId;
    private Integer taskCount;

    public CardStatistics(Long cardId, Integer taskCount) {
      this.cardId = cardId;
      this.taskCount = taskCount;
    }

    // Getters y setters
    public Long getCardId() {
      return cardId;
    }

    public void setCardId(Long cardId) {
      this.cardId = cardId;
    }

    public Integer getTaskCount() {
      return taskCount;
    }

    public void setTaskCount(Integer taskCount) {
      this.taskCount = taskCount;
    }
  }
}
