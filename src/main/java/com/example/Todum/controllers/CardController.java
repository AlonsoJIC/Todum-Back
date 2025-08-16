package com.example.Todum.controllers;

import com.example.Todum.dto.CardDTO;
import com.example.Todum.models.Card;
import com.example.Todum.services.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {
  private final CardService cardService;

  public CardController(CardService cardService) {
    this.cardService = cardService;
  }

  @GetMapping
  public ResponseEntity<List<Card>> getAllCards() {
    return ResponseEntity.ok(cardService.getAllCards());
  }

  @GetMapping("/board/{boardId}")
  public ResponseEntity<List<Card>> getCardsByBoardId(@PathVariable Long boardId) {
    return ResponseEntity.ok(cardService.getCardsByBoardId(boardId));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Card> getCardById(@PathVariable Long id) {
    return cardService.getCardById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Card> createCard(@RequestBody CardDTO cardDTO) {
    return cardService.createCard(cardDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.badRequest().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Card> updateCard(@PathVariable Long id, @RequestBody CardDTO cardDTO) {
    return cardService.updateCard(id, cardDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
    cardService.deleteCard(id);
    return ResponseEntity.ok().build();
  }
}
