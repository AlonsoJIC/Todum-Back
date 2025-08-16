package com.example.Todum.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "TBL_BOARDS")
public class Board {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID_BOARD")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "ID_USER", nullable = false)
  @com.fasterxml.jackson.annotation.JsonBackReference
  private User user;

  @Column(name = "TITLE", nullable = false)
  private String title;

  @Column(name = "DESCRIPTION")
  private String description;

  @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
  @com.fasterxml.jackson.annotation.JsonManagedReference
  private List<Card> cards;

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public List<Card> getCards() {
    return cards;
  }

  public void setCards(List<Card> cards) {
    this.cards = cards;
  }
}
