package com.example.Todum.models;

import jakarta.persistence.*;

@Entity
@Table(name = "TBL_TASKS")
public class Task {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID_TASK")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "ID_CARD", nullable = false)
  @com.fasterxml.jackson.annotation.JsonBackReference
  private Card card;

  @Column(name = "TITLE", nullable = false)
  private String title;

  @Column(name = "DESCRIPTION")
  private String description;

  @Column(name = "POSITION")
  private Integer position;

  @Column(name = "COMPLETED", nullable = false)
  private Boolean completed = false;

  // Getters
  public Long getId() {
    return id;
  }

  public Card getCard() {
    return card;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public Integer getPosition() {
    return position;
  }

  public Boolean getCompleted() {
    return completed != null ? completed : false;
  }

  // Helper method para el frontend
  public Long getCardId() {
    return card != null ? card.getId() : null;
  }

  // Setters
  public void setId(Long id) {
    this.id = id;
  }

  public void setCard(Card card) {
    this.card = card;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setPosition(Integer position) {
    this.position = position;
  }

  public void setCompleted(Boolean completed) {
    this.completed = completed != null ? completed : false;
  }
}