package com.todolist.taskmanager.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String username;
    private String email;
    private String passwordHash; // O hash da senha, nunca a senha em texto puro
    private String fullName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    // Métodos de negócio (ex: mudar senha, atualizar informações básicas) podem ser adicionados aqui.
    public void updatePersonalInfo(String fullName, String email) {
        // Validações podem ser feitas aqui (ex: email válido)
        this.fullName = fullName;
        this.email = email;
        this.updatedAt = LocalDateTime.now();
    }
}