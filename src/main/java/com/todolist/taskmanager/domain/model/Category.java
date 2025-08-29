package com.todolist.taskmanager.domain.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private Long id;
    private String name;
    private User owner; // Quem é o dono da categoria
}
