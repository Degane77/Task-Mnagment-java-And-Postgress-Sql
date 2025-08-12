package com.tesk_managementfull.tesk_management1.repository;

import com.tesk_managementfull.tesk_management1.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByAssignedUser_Email(String email);
} 