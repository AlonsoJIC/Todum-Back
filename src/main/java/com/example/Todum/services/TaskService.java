package com.example.Todum.services;

import com.example.Todum.dto.TaskDTO;
import com.example.Todum.dto.MoveTaskDTO;
import com.example.Todum.exceptions.InvalidTaskPositionException;
import com.example.Todum.models.Task;
import com.example.Todum.repositories.CardRepository;
import com.example.Todum.repositories.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
  private final TaskRepository taskRepository;
  private final CardRepository cardRepository;

  public TaskService(TaskRepository taskRepository, CardRepository cardRepository) {
    this.taskRepository = taskRepository;
    this.cardRepository = cardRepository;
  }

  public List<Task> getAllTasks() {
    return taskRepository.findAll();
  }

  public List<Task> getTasksByCardId(Long cardId) {
    return taskRepository.findByCardIdOrderByPosition(cardId);
  }

  public Optional<Task> getTaskById(Long id) {
    return taskRepository.findById(id);
  }

  public Optional<Task> createTask(TaskDTO taskDTO) {
    return cardRepository.findById(taskDTO.getCardId()).map(card -> {
      Task task = new Task();
      task.setCard(card);
      task.setTitle(taskDTO.getTitle());
      task.setDescription(taskDTO.getDescription());
      task.setPosition(taskDTO.getPosition());
      return taskRepository.save(task);
    });
  }

  public Optional<Task> updateTask(Long id, TaskDTO taskDTO) {
    return taskRepository.findById(id)
        .map(task -> {
          task.setTitle(taskDTO.getTitle());
          task.setDescription(taskDTO.getDescription());
          task.setPosition(taskDTO.getPosition());
          return taskRepository.save(task);
        });
  }

  @Transactional
  public Optional<Task> moveTask(MoveTaskDTO moveTaskDTO) {
    return taskRepository.findById(moveTaskDTO.getTaskId())
        .map(task -> {
          Integer oldPosition = task.getPosition();
          Integer newPosition = moveTaskDTO.getNewPosition();
          Long cardId = task.getCard().getId();

          // Validar que la nueva posición no sea igual a la actual
          if (oldPosition.equals(newPosition)) {
            return task;
          }

          // Obtener el número total de tareas en la tarjeta
          long totalTasks = taskRepository.countByCardId(cardId);

          // Validar que la nueva posición sea válida
          if (newPosition < 0 || newPosition >= totalTasks) {
            throw new InvalidTaskPositionException("Invalid position: must be between 0 and " + (totalTasks - 1));
          }

          if (oldPosition < newPosition) {
            taskRepository.updatePositionsForMoveDown(cardId, oldPosition, newPosition);
          } else {
            taskRepository.updatePositionsForMoveUp(cardId, newPosition, oldPosition);
          }

          task.setPosition(newPosition);
          return taskRepository.save(task);
        });
  }

  public void deleteTask(Long id) {
    taskRepository.deleteById(id);
  }
}
