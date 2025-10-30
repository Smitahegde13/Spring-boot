package com.smita.Tasks.repositories;

import com.smita.Tasks.domain.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByTaskListId(UUID taskListId); //finds lists of task using tasklistId
    Optional<Task> findByTaskListIdAndId(UUID taskListId, UUID id); //finds single task wjere tasklistId and task id matches
}
