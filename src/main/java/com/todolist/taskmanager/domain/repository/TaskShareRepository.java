package com.todolist.taskmanager.domain.repository;

import com.todolist.taskmanager.domain.model.TaskShare;

import java.util.List;
import java.util.Optional;

public interface TaskShareRepository {
    TaskShare save(TaskShare taskShare);
    Optional<TaskShare> findById(Long id);
    Optional<TaskShare> findByTaskIdAndSharedWithUserId(Long taskId, Long sharedWithUserId);
    List<TaskShare> findAllByTaskId(Long taskId);
    void delete(TaskShare taskShare);
    void deleteByTaskIdAndSharedWithUserId(Long taskId, Long sharedWithUserId);
}
