package com.example.Todum.dto;

public class MoveTaskDTO {
  private Long taskId;
  private Integer newPosition;
  private Long newCardId; // Para mover entre tarjetas

  public Long getTaskId() {
    return taskId;
  }

  public void setTaskId(Long taskId) {
    this.taskId = taskId;
  }

  public Integer getNewPosition() {
    return newPosition;
  }

  public void setNewPosition(Integer newPosition) {
    this.newPosition = newPosition;
  }

  public Long getNewCardId() {
    return newCardId;
  }

  public void setNewCardId(Long newCardId) {
    this.newCardId = newCardId;
  }
}
