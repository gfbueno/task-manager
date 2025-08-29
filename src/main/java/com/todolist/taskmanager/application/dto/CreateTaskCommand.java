package com.todolist.taskmanager.application.dto;

import com.todolist.taskmanager.domain.model.TaskPriority;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.Set;

@Value
@Builder
public class CreateTaskCommand {
    String title;
    String description;
    LocalDateTime dueDate;
    TaskPriority priority;
    Long ownerId; // O ID do usuário que está criando a tarefa
    Long categoryId; // O ID da categoria (opcional)
    Set<Long> tagIds; // IDs das tags a serem associadas (opcional)
}
