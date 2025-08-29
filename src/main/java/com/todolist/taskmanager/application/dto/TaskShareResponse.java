package com.todolist.taskmanager.application.dto;

import com.todolist.taskmanager.domain.model.SharePermissionLevel;

import java.time.LocalDateTime;

public class TaskShareResponse {
    Long id;
    Long sharedByUserId;
    String sharedByUserUsername;
    Long sharedWithUserId;
    String sharedWithUserUsername;
    SharePermissionLevel permissionLevel;
    LocalDateTime sharedAt;
}
