package com.example.Todum.dto;

public class MoveTaskDTO {
  private Long taskId;
  private Integer newPosition;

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
}
