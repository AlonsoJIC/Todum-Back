package com.example.Todum.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "TBL_CARDS")
public class Card {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID_CARD")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "ID_BOARD", nullable = false)
  @com.fasterxml.jackson.annotation.JsonBackReference
  private Board board;

  @Column(name = "TITLE", nullable = false)
  private String title;

  @Column(name = "POSITION")
  private Integer position;

  @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
  @com.fasterxml.jackson.annotation.JsonManagedReference
  private List<Task> tasks;

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Board getBoard() {
    return board;
  }

  public void setBoard(Board board) {
    this.board = board;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Integer getPosition() {
    return position;
  }

  public void setPosition(Integer position) {
    this.position = position;
  }

  public List<Task> getTasks() {
    return tasks;
  }

  public void setTasks(List<Task> tasks) {
    this.tasks = tasks;
  }
}
