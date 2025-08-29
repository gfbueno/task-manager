package com.todolist.taskmanager.application.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RegisterUserCommand {
    String username;
    String email;
    String password; // Senha em texto puro para o input, será hashada no Use Case
    String fullName;
}
