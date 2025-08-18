package com.example.Todum.services;

import com.example.Todum.dto.TaskDTO;
import com.example.Todum.models.Task;
import com.example.Todum.repositories.TaskRepository;
import com.example.Todum.repositories.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio avanzado para operaciones de Tasks que utiliza stored procedures y
 * functions de Oracle
 */
@Service
@Transactional
public class TaskAdvancedService {

  @Autowired
  private TaskRepository taskRepository;

  @Autowired
  private CardRepository cardRepository;

  /**
   * Mueve una task a una nueva posición usando el stored procedure optimizado
   * 
   * @param taskId      ID de la task a mover
   * @param newPosition Nueva posición (1-based)
   * @return true si el movimiento fue exitoso
   */
  public boolean moveTask(Long taskId, Integer newPosition) {
    try {
      Integer result = taskRepository.moveTask(taskId, newPosition);
      return result != null && result == 1;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Obtiene el conteo de tasks de una card usando la function de Oracle
   * 
   * @param cardId ID de la card
   * @return Número de tasks en la card
   */
  public Integer getTaskCount(Long cardId) {
    try {
      return taskRepository.countTasksByCard(cardId);
    } catch (Exception e) {
      return 0;
    }
  }

  /**
   * Obtiene el conteo de tasks de una card (alias para compatibilidad)
   * 
   * @param cardId ID de la card
   * @return Número de tasks en la card
   */
  public Integer countTasksByCard(Long cardId) {
    return getTaskCount(cardId);
  }

  /**
   * Obtiene la siguiente posición disponible para una nueva task
   * 
   * @param cardId ID de la card
   * @return Siguiente posición disponible
   */
  public Integer getNextPosition(Long cardId) {
    try {
      return taskRepository.getNextPosition(cardId);
    } catch (Exception e) {
      return 1;
    }
  }

  /**
   * Crea una nueva task usando stored procedure con parámetros individuales
   * 
   * @param cardId      ID de la card
   * @param title       Título de la task
   * @param description Descripción de la task
   * @return true si la creación fue exitosa
   */
  public boolean createTaskWithStoredProcedure(Long cardId, String title, String description) {
    try {
      // Obtener la siguiente posición automáticamente
      Integer nextPosition = getNextPosition(cardId);

      // Llamar al stored procedure
      Integer result = taskRepository.insertTask(cardId, title, description, nextPosition);
      return result != null && result == 1;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Crea una nueva task usando stored procedure con DTO
   * 
   * @param taskDTO DTO con datos de la task
   * @return Task creada o null si falló
   */
  public Task createTaskWithStoredProcedure(TaskDTO taskDTO) {
    try {
      // Obtener la siguiente posición automáticamente
      Integer nextPosition = getNextPosition(taskDTO.getCardId());

      // Llamar al stored procedure
      Integer result = taskRepository.insertTask(
          taskDTO.getCardId(),
          taskDTO.getTitle(),
          taskDTO.getDescription(),
          nextPosition);

      if (result != null && result == 1) {
        // Buscar la task recién creada
        List<Task> tasks = taskRepository.findByCardIdOrderByPosition(taskDTO.getCardId());
        return tasks.stream()
            .filter(t -> t.getPosition().equals(nextPosition))
            .findFirst()
            .orElse(null);
      }
      return null;
    } catch (Exception e) {
      return null;
    }
  }

  /**
   * Actualiza una task usando stored procedure con parámetros individuales
   * 
   * @param taskId      ID de la task
   * @param title       Nuevo título
   * @param description Nueva descripción
   * @param completed   Estado de completado
   * @return true si la actualización fue exitosa
   */
  public boolean updateTaskWithStoredProcedure(Long taskId, String title, String description, Boolean completed) {
    try {
      // Obtener la task actual para preservar la posición
      Task currentTask = taskRepository.findById(taskId).orElse(null);
      if (currentTask == null)
        return false;

      Integer result = taskRepository.updateTask(
          taskId,
          title,
          description,
          currentTask.getPosition());
      return result != null && result == 1;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Actualiza una task usando stored procedure con DTO
   * 
   * @param taskId  ID de la task
   * @param taskDTO DTO con nuevos datos
   * @return true si la actualización fue exitosa
   */
  public boolean updateTaskWithStoredProcedure(Long taskId, TaskDTO taskDTO) {
    try {
      Integer result = taskRepository.updateTask(
          taskId,
          taskDTO.getTitle(),
          taskDTO.getDescription(),
          taskDTO.getPosition());
      return result != null && result == 1;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Elimina una task usando stored procedure
   * 
   * @param taskId ID de la task
   * @return true si la eliminación fue exitosa
   */
  public boolean deleteTaskWithStoredProcedure(Long taskId) {
    try {
      Integer result = taskRepository.deleteTask(taskId);
      return result != null && result == 1;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Obtiene todas las tasks de una card ordenadas por posición
   * 
   * @param cardId ID de la card
   * @return Lista de tasks ordenadas
   */
  public List<Task> getTasksByCardOrdered(Long cardId) {
    return taskRepository.findByCardIdOrderByPosition(cardId);
  }

  /**
   * Verifica si una card existe
   * 
   * @param cardId ID de la card
   * @return true si la card existe
   */
  public boolean cardExists(Long cardId) {
    return cardRepository.existsById(cardId);
  }

  /**
   * Valida que la nueva posición esté dentro del rango válido
   * 
   * @param cardId      ID de la card
   * @param newPosition Nueva posición propuesta
   * @return true si la posición es válida
   */
  public boolean isValidPosition(Long cardId, Integer newPosition) {
    if (newPosition <= 0)
      return false;
    Integer taskCount = getTaskCount(cardId);
    return newPosition <= taskCount;
  }
}
