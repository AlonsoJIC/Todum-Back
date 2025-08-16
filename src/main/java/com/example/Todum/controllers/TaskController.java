package com.example.Todum.controllers;

import com.example.Todum.dto.TaskDTO;
import com.example.Todum.dto.MoveTaskDTO;
import com.example.Todum.models.Task;
import com.example.Todum.services.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
  private final TaskService taskService;

  public TaskController(TaskService taskService) {
    this.taskService = taskService;
  }

  @GetMapping
  public ResponseEntity<List<Task>> getAllTasks() {
    return ResponseEntity.ok(taskService.getAllTasks());
  }

  @GetMapping("/card/{cardId}")
  public ResponseEntity<List<Task>> getTasksByCardId(@PathVariable Long cardId) {
    return ResponseEntity.ok(taskService.getTasksByCardId(cardId));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
    return taskService.getTaskById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Task> createTask(@RequestBody TaskDTO taskDTO) {
    return taskService.createTask(taskDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.badRequest().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO) {
    return taskService.updateTask(id, taskDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}/move")
  public ResponseEntity<Task> moveTask(@PathVariable Long id, @RequestBody MoveTaskDTO moveTaskDTO) {
    if (!id.equals(moveTaskDTO.getTaskId())) {
      return ResponseEntity.badRequest().build();
    }
    return taskService.moveTask(moveTaskDTO)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
    taskService.deleteTask(id);
    return ResponseEntity.ok().build();
  }
}
