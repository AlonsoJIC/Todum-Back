package com.example.Todum.services;

import com.example.Todum.dto.CardDTO;
import com.example.Todum.models.Card;
import com.example.Todum.repositories.BoardRepository;
import com.example.Todum.repositories.CardRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CardService {
  private final CardRepository cardRepository;
  private final BoardRepository boardRepository;

  public CardService(CardRepository cardRepository, BoardRepository boardRepository) {
    this.cardRepository = cardRepository;
    this.boardRepository = boardRepository;
  }

  public List<Card> getAllCards() {
    return cardRepository.findAll();
  }

  public List<Card> getCardsByBoardId(Long boardId) {
    return cardRepository.findByBoardId(boardId);
  }

  public Optional<Card> getCardById(Long id) {
    return cardRepository.findById(id);
  }

  public Optional<Card> createCard(CardDTO cardDTO) {
    return boardRepository.findById(cardDTO.getBoardId()).map(board -> {
      Card card = new Card();
      card.setBoard(board);
      card.setTitle(cardDTO.getTitle());
      card.setPosition(cardDTO.getPosition());
      return cardRepository.save(card);
    });
  }

  public Optional<Card> updateCard(Long id, CardDTO cardDTO) {
    return cardRepository.findById(id)
        .map(card -> {
          card.setTitle(cardDTO.getTitle());
          card.setPosition(cardDTO.getPosition());
          return cardRepository.save(card);
        });
  }

  public void deleteCard(Long id) {
    cardRepository.deleteById(id);
  }
}
