package com.example.Todum.controllers;

import com.example.Todum.dto.TaskDTO;
import com.example.Todum.models.Task;
import com.example.Todum.services.TaskAdvancedService;
import com.example.Todum.services.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks/advanced")
@Tag(name = "Task Advanced Operations", description = "Advanced task management operations using stored procedures")
public class TaskAdvancedController {

  @Autowired
  private TaskAdvancedService taskAdvancedService;

  @Autowired
  private StatisticsService statisticsService;

  @PostMapping("/move")
  @Operation(summary = "Move a task to new position", description = "Moves a task to a new position within the same card using stored procedure")
  public ResponseEntity<String> moveTask(
      @Parameter(description = "Task ID") @RequestParam Long taskId,
      @Parameter(description = "New position") @RequestParam Integer newPosition) {

    try {
      boolean success = taskAdvancedService.moveTask(taskId, newPosition);
      if (success) {
        return ResponseEntity.ok("Task moved successfully");
      } else {
        return ResponseEntity.badRequest().body("Failed to move task");
      }
    } catch (Exception e) {
      return ResponseEntity.badRequest().body("Error moving task: " + e.getMessage());
    }
  }

  @GetMapping("/next-position/{cardId}")
  @Operation(summary = "Get next available position", description = "Gets the next available position for a new task in the specified card")
  public ResponseEntity<Integer> getNextPosition(
      @Parameter(description = "Card ID") @PathVariable Long cardId) {

    try {
      Integer nextPosition = taskAdvancedService.getNextPosition(cardId);
      return ResponseEntity.ok(nextPosition);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @PostMapping("/create-with-procedure")
  @Operation(summary = "Create task using stored procedure", description = "Creates a new task using Oracle stored procedure")
  public ResponseEntity<Task> createTaskWithStoredProcedure(
      @Parameter(description = "Task data") @RequestBody TaskDTO taskDTO) {

    try {
      Task createdTask = taskAdvancedService.createTaskWithStoredProcedure(taskDTO);
      if (createdTask != null) {
        return ResponseEntity.ok(createdTask);
      } else {
        return ResponseEntity.badRequest().body(null);
      }
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @PutMapping("/update-with-procedure/{taskId}")
  @Operation(summary = "Update task using stored procedure", description = "Updates an existing task using Oracle stored procedure")
  public ResponseEntity<String> updateTaskWithStoredProcedure(
      @Parameter(description = "Task ID") @PathVariable Long taskId,
      @Parameter(description = "Updated task data") @RequestBody TaskDTO taskDTO) {

    try {
      boolean success = taskAdvancedService.updateTaskWithStoredProcedure(taskId, taskDTO);
      if (success) {
        return ResponseEntity.ok("Task updated successfully using stored procedure");
      } else {
        return ResponseEntity.badRequest().body("Failed to update task");
      }
    } catch (Exception e) {
      return ResponseEntity.badRequest().body("Error updating task: " + e.getMessage());
    }
  }

  @DeleteMapping("/delete-with-procedure/{taskId}")
  @Operation(summary = "Delete task using stored procedure", description = "Deletes a task using Oracle stored procedure")
  public ResponseEntity<String> deleteTaskWithStoredProcedure(
      @Parameter(description = "Task ID") @PathVariable Long taskId) {

    try {
      boolean success = taskAdvancedService.deleteTaskWithStoredProcedure(taskId);
      if (success) {
        return ResponseEntity.ok("Task deleted successfully using stored procedure");
      } else {
        return ResponseEntity.badRequest().body("Failed to delete task");
      }
    } catch (Exception e) {
      return ResponseEntity.badRequest().body("Error deleting task: " + e.getMessage());
    }
  }

  @GetMapping("/count/tasks-by-card/{cardId}")
  @Operation(summary = "Count tasks in card", description = "Counts the number of tasks in a specific card using Oracle function")
  public ResponseEntity<Integer> countTasksByCard(
      @Parameter(description = "Card ID") @PathVariable Long cardId) {

    try {
      Integer count = taskAdvancedService.getTaskCount(cardId);
      return ResponseEntity.ok(count);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @GetMapping("/statistics/user-boards/{userId}")
  @Operation(summary = "Get user board count", description = "Gets the number of boards for a user using Oracle function")
  public ResponseEntity<Integer> getUserBoardCount(
      @Parameter(description = "User ID") @PathVariable Long userId) {

    try {
      Integer count = statisticsService.getUserBoardCount(userId);
      return ResponseEntity.ok(count);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @GetMapping("/statistics/board-cards/{boardId}")
  @Operation(summary = "Get board card count", description = "Gets the number of cards for a board using Oracle function")
  public ResponseEntity<Integer> getBoardCardCount(
      @Parameter(description = "Board ID") @PathVariable Long boardId) {

    try {
      Integer count = statisticsService.getBoardCardCount(boardId);
      return ResponseEntity.ok(count);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @GetMapping("/statistics/card-tasks/{cardId}")
  @Operation(summary = "Get card task count", description = "Gets the number of tasks for a card using Oracle function")
  public ResponseEntity<Integer> getCardTaskCount(
      @Parameter(description = "Card ID") @PathVariable Long cardId) {

    try {
      Integer count = statisticsService.getCardTaskCount(cardId);
      return ResponseEntity.ok(count);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }

  @GetMapping("/validate/card-exists/{cardId}")
  @Operation(summary = "Validate card existence", description = "Validates if a card exists before performing operations")
  public ResponseEntity<Boolean> cardExists(
      @Parameter(description = "Card ID") @PathVariable Long cardId) {

    try {
      Boolean exists = taskAdvancedService.cardExists(cardId);
      return ResponseEntity.ok(exists);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(false);
    }
  }

  @GetMapping("/validate/position/{cardId}/{position}")
  @Operation(summary = "Validate position", description = "Validates if a position is valid for a card")
  public ResponseEntity<Boolean> isValidPosition(
      @Parameter(description = "Card ID") @PathVariable Long cardId,
      @Parameter(description = "Position") @PathVariable Integer position) {

    try {
      Boolean valid = taskAdvancedService.isValidPosition(cardId, position);
      return ResponseEntity.ok(valid);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(false);
    }
  }

  @GetMapping("/by-card/{cardId}")
  @Operation(summary = "Get tasks by card ordered", description = "Gets all tasks for a card ordered by position")
  public ResponseEntity<List<Task>> getTasksByCardOrdered(
      @Parameter(description = "Card ID") @PathVariable Long cardId) {

    try {
      List<Task> tasks = taskAdvancedService.getTasksByCardOrdered(cardId);
      return ResponseEntity.ok(tasks);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(null);
    }
  }
}
