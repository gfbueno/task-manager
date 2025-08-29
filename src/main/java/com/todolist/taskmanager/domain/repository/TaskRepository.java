package com.todolist.taskmanager.domain.repository;

import com.todolist.taskmanager.domain.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long id);
    List<Task> findAllByOwnerId(Long ownerId);
    List<Task> findAllSharedWithUserId(Long userId); // Para tarefas compartilhadas
    void deleteById(Long id);
}
