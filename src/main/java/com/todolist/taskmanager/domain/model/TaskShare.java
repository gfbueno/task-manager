package com.todolist.taskmanager.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskShare {
    private Long id;
    private Task task; // A tarefa que está sendo compartilhada
    private User sharedBy; // Quem compartilhou a tarefa
    private User sharedWith; // Com quem a tarefa foi compartilhada
    private SharePermissionLevel permissionLevel;
    private LocalDateTime sharedAt;
}
