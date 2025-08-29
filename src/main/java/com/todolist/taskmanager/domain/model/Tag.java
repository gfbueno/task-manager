package com.todolist.taskmanager.domain.model;

import lombok.*;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public class Tag {
        private Long id;
        private String name;
        private User owner; // Quem é o dono da tag
}
