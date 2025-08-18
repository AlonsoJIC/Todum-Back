package com.example.Todum.services;

import com.example.Todum.dto.TaskDTO;
import com.example.Todum.dto.MoveTaskDTO;
import com.example.Todum.exceptions.InvalidTaskPositionException;
import com.example.Todum.models.Task;
import com.example.Todum.models.Card;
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
      task.setCompleted(taskDTO.getCompleted());
      return taskRepository.save(task);
    });
  }

  @Transactional
  public Optional<Task> updateTask(Long id, TaskDTO taskDTO) {
    return taskRepository.findById(id)
        .map(task -> {
          System.out.println("DEBUG - TaskService.updateTask:");
          System.out.println("  Task encontrada ID: " + task.getId());
          System.out.println("  Card actual: " + task.getCard().getId());
          System.out.println("  Posición actual: " + task.getPosition());
          System.out.println("  Nuevo CardID del DTO: " + taskDTO.getCardId());
          System.out.println("  Nueva posición del DTO: " + taskDTO.getPosition());

          task.setTitle(taskDTO.getTitle());
          task.setDescription(taskDTO.getDescription());
          task.setPosition(taskDTO.getPosition());
          task.setCompleted(taskDTO.getCompleted());

          // ⭐ IMPORTANTE: Actualizar la Card si el cardId cambió
          if (taskDTO.getCardId() != null && !taskDTO.getCardId().equals(task.getCard().getId())) {
            System.out.println("  🔄 CAMBIANDO CARD de " + task.getCard().getId() + " a " + taskDTO.getCardId());
            Card newCard = cardRepository.findById(taskDTO.getCardId())
                .orElseThrow(() -> new RuntimeException("Card not found with id: " + taskDTO.getCardId()));
            task.setCard(newCard);
          } else {
            System.out.println("  ✅ Card se mantiene igual: " + task.getCard().getId());
          }

          Task saved = taskRepository.save(task);
          System.out
              .println("  💾 Task guardada - Card: " + saved.getCard().getId() + ", Position: " + saved.getPosition());
          return saved;
        });
  }

  @Transactional
  public Optional<Task> moveTask(MoveTaskDTO moveTaskDTO) {
    return taskRepository.findById(moveTaskDTO.getTaskId())
        .map(task -> {
          Integer oldPosition = task.getPosition();
          Integer newPosition = moveTaskDTO.getNewPosition();
          Long currentCardId = task.getCard().getId();
          Long newCardId = moveTaskDTO.getNewCardId() != null ? moveTaskDTO.getNewCardId() : currentCardId;

          // Validar que la nueva posición no sea igual a la actual en la misma tarjeta
          if (oldPosition.equals(newPosition) && currentCardId.equals(newCardId)) {
            return task;
          }

          // Si se está moviendo a una tarjeta diferente
          if (!currentCardId.equals(newCardId)) {
            // Actualizar la Card
            Card newCard = cardRepository.findById(newCardId)
                .orElseThrow(() -> new RuntimeException("Card not found with id: " + newCardId));
            task.setCard(newCard);

            // Obtener el número total de tareas en la nueva tarjeta
            long totalTasksInNewCard = taskRepository.countTasksByCard(newCardId);

            // Validar que la nueva posición sea válida para la nueva tarjeta
            if (newPosition < 0 || newPosition > totalTasksInNewCard) {
              throw new InvalidTaskPositionException("Invalid position: must be between 0 and " + totalTasksInNewCard);
            }

            // Actualizar posiciones en la tarjeta de origen (remover la tarea)
            taskRepository.updatePositionsAfterRemoval(currentCardId, oldPosition);

            // Actualizar posiciones en la tarjeta de destino (insertar la tarea)
            taskRepository.updatePositionsAfterInsertion(newCardId, newPosition);

          } else {
            // Movimiento dentro de la misma tarjeta
            long totalTasks = taskRepository.countTasksByCard(currentCardId);

            // Validar que la nueva posición sea válida
            if (newPosition < 0 || newPosition >= totalTasks) {
              throw new InvalidTaskPositionException("Invalid position: must be between 0 and " + (totalTasks - 1));
            }

            if (oldPosition < newPosition) {
              taskRepository.updatePositionsForMoveDown(currentCardId, oldPosition, newPosition);
            } else {
              taskRepository.updatePositionsForMoveUp(currentCardId, newPosition, oldPosition);
            }
          }

          task.setPosition(newPosition);
          return taskRepository.save(task);
        });
  }

  public void deleteTask(Long id) {
    taskRepository.deleteById(id);
  }
}