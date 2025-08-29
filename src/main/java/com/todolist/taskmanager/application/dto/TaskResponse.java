package com.todolist.taskmanager.application.dto;

import com.todolist.taskmanager.domain.model.TaskPriority;
import com.todolist.taskmanager.domain.model.TaskStatus;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

    @Value
    @Builder
    public class TaskResponse {
        Long id;
        String title;
        String description;
        LocalDateTime createdAt;
        LocalDateTime dueDate;
        TaskStatus status;
        TaskPriority priority;
        Long ownerId;
        String ownerUsername;
        Long categoryId; // Ou String categoryName; depende de como queremos retornar
        String categoryName;
        Set<Long> tagIds;
        Set<String> tagNames;
        List<TaskShareResponse> sharedWith; // Uma lista dos usuários com quem foi compartilhada
    }

