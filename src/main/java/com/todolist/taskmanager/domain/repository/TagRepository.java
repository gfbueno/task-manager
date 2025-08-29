package com.todolist.taskmanager.domain.repository;

import com.todolist.taskmanager.domain.model.Tag;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface TagRepository {
    Tag save(Tag tag);
    Optional<Tag> findById(Long id);
    Optional<Tag> findByOwnerIdAndName(Long ownerId, String name); // Para unicidade
    List<Tag> findAllByOwnerId(Long ownerId);
    Set<Tag> findAllByIdIn(Set<Long> ids); // Útil para adicionar várias tags a uma tarefa
    void deleteById(Long id);
}
