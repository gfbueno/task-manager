package com.todolist.taskmanager.domain.model;

import java.time.LocalDateTime;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;
    private TaskStatus status;
    private TaskPriority priority;
    private User owner; // O dono da tarefa
    private Category category; // Categoria (opcional)
    private Set<Tag> tags = new HashSet<>(); // Coleção de tags
    private Set<TaskShare> sharedWith = new HashSet<>(); // Usuários com quem a tarefa foi compartilhada

    // Métodos de negócio da tarefa (ex: marcar como concluída, alterar prioridade)
    public void markAsCompleted() {
        if (this.status != TaskStatus.COMPLETED) {
            this.status = TaskStatus.COMPLETED;
            // Potencialmente atualizar updatedAt ou um campo completionDate
        }
    }

    public void changePriority(TaskPriority newPriority) {
        this.priority = newPriority;
        // Potencialmente atualizar updatedAt
    }

    public void addTag(Tag tag) {
        this.tags.add(tag);
    }

    public void removeTag(Tag tag) {
        this.tags.remove(tag);
    }

    public void addShare(TaskShare share) {
        this.sharedWith.add(share);
    }

    public void removeShare(TaskShare share) {
        this.sharedWith.remove(share);
    }
}
